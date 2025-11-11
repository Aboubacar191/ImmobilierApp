package oi.projet.springboot.ImmobilierApp.Services;

import oi.projet.springboot.ImmobilierApp.models.Maintenance;
import oi.projet.springboot.ImmobilierApp.models.Rapport;
import oi.projet.springboot.ImmobilierApp.models.User;
import oi.projet.springboot.ImmobilierApp.models.Residence;
import oi.projet.springboot.ImmobilierApp.repository.RapportRepository;
import oi.projet.springboot.ImmobilierApp.repository.UserRepository;
import oi.projet.springboot.ImmobilierApp.repository.ResidenceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class RapportService {
    @Autowired
    private final RapportRepository rapportRepository;
    @Autowired
    private final UserRepository userRepository;
    @Autowired
    private final ResidenceRepository residenceRepository;
    @Autowired
    private final PaiementService paiementService;

    public List<Rapport> getAllRapports() {
        return rapportRepository.findAll();
    }

    public Optional<Rapport> getRapportById(Long id) {
        return rapportRepository.findById(id);
    }

    public List<Rapport> getRapportsByUser(Long userId) {
        return rapportRepository.findByUserId(userId);
    }

    public List<Rapport> getRapportsByResidence(Long residenceId) {
        return rapportRepository.findByResidenceIdResidence(residenceId);
    }

    public List<Rapport> getRapportsByType(String typeRapport) {
        return rapportRepository.findByTypeRapport(typeRapport);
    }

    public List<Rapport> getRapportsByPeriode(String periodeDebut, String periodeFin) {
        return rapportRepository.findByPeriodeDebutAndPeriodeFin(periodeDebut, periodeFin);
    }

    public Rapport genererRapportFinancier(Long residenceId, Long userId, String periodeDebut, String periodeFin) {
        Residence residence = residenceRepository.findById(residenceId)
                .orElseThrow(() -> new RuntimeException("Résidence introuvable"));
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));

        // Calculer les données financières
        var totalPaiements = paiementService.getTotalPaiementsByResidence(residenceId);
        var paiements = paiementService.getPaiementsByResidence(residenceId);

        // Construire le contenu du rapport
        StringBuilder contenu = new StringBuilder();
        contenu.append("=== RAPPORT FINANCIER ===\n");
        contenu.append("Résidence: ").append(residence.getNomResidence()).append("\n");
        contenu.append("Période: ").append(periodeDebut).append(" - ").append(periodeFin).append("\n");
        contenu.append("Total des paiements: ").append(totalPaiements).append(" FCFA\n");
        contenu.append("Nombre de transactions: ").append(paiements.size()).append("\n");

        Rapport rapport = new Rapport();
        rapport.setTypeRapport("FINANCIER");
        rapport.setTitre("Rapport Financier - " + residence.getNomResidence());
        rapport.setContenu(contenu.toString());
        rapport.setPeriodeDebut(periodeDebut);
        rapport.setPeriodeFin(periodeFin);
        rapport.setFormatFichier("PDF");
        rapport.setDateGeneration(LocalDateTime.now());
        rapport.setUser(user);
        rapport.setResidence(residence);

        return rapportRepository.save(rapport);
    }

    public Rapport genererRapportOccupation(Long residenceId, Long userId) {
        Residence residence = residenceRepository.findById(residenceId)
                .orElseThrow(() -> new RuntimeException("Résidence introuvable"));
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));

        // Construire le contenu du rapport
        StringBuilder contenu = new StringBuilder();
        contenu.append("=== RAPPORT D'OCCUPATION ===\n");
        contenu.append("Résidence: ").append(residence.getNomResidence()).append("\n");
        contenu.append("Locataires actuels: ").append(residence.getNbActuelLocataire()).append("\n");
        contenu.append("Capacité maximale: ").append(residence.getNbMaxLocataire()).append("\n");
        contenu.append("Taux d'occupation: ")
                .append(String.format("%.2f", (double) residence.getNbActuelLocataire() / residence.getNbMaxLocataire() * 100))
                .append("%\n");

        Rapport rapport = new Rapport();
        rapport.setTypeRapport("OCCUPATION");
        rapport.setTitre("Rapport d'Occupation - " + residence.getNomResidence());
        rapport.setContenu(contenu.toString());
        rapport.setFormatFichier("PDF");
        rapport.setDateGeneration(LocalDateTime.now());
        rapport.setUser(user);
        rapport.setResidence(residence);

        return rapportRepository.save(rapport);
    }

    public Rapport genererRapportMaintenance(Long residenceId, Long userId, String periodeDebut, String periodeFin) {
        Residence residence = residenceRepository.findById(residenceId)
                .orElseThrow(() -> new RuntimeException("Résidence introuvable"));
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));

        var maintenances = residence.getMaintenanceList();

        // Construire le contenu du rapport
        StringBuilder contenu = new StringBuilder();
        contenu.append("=== RAPPORT DE MAINTENANCE ===\n");
        contenu.append("Résidence: ").append(residence.getNomResidence()).append("\n");
        contenu.append("Période: ").append(periodeDebut).append(" - ").append(periodeFin).append("\n");
        contenu.append("Nombre total de maintenances: ").append(maintenances.size()).append("\n");

        long maintenancesResolues = maintenances.stream()
                .filter(m -> m.getStatut() == Maintenance.Statut.RESOLU)
                .count();
        contenu.append("Maintenances résolues: ").append(maintenancesResolues).append("\n");

        Rapport rapport = new Rapport();
        rapport.setTypeRapport("MAINTENANCE");
        rapport.setTitre("Rapport de Maintenance - " + residence.getNomResidence());
        rapport.setContenu(contenu.toString());
        rapport.setPeriodeDebut(periodeDebut);
        rapport.setPeriodeFin(periodeFin);
        rapport.setFormatFichier("PDF");
        rapport.setDateGeneration(LocalDateTime.now());
        rapport.setUser(user);
        rapport.setResidence(residence);

        return rapportRepository.save(rapport);
    }

    public Rapport createRapport(Long userId, Long residenceId, Rapport rapport) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));

        if (residenceId != null) {
            Residence residence = residenceRepository.findById(residenceId)
                    .orElseThrow(() -> new RuntimeException("Résidence introuvable"));
            rapport.setResidence(residence);
        }

        rapport.setUser(user);
        rapport.setDateGeneration(LocalDateTime.now());

        return rapportRepository.save(rapport);
    }

    public void deleteRapport(Long id) {
        if (!rapportRepository.existsById(id)) {
            throw new RuntimeException("Rapport introuvable avec l'ID : " + id);
        }
        rapportRepository.deleteById(id);
    }
}
