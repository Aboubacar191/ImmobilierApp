package oi.projet.springboot.ImmobilierApp.Services;

import oi.projet.springboot.ImmobilierApp.models.*;
import oi.projet.springboot.ImmobilierApp.repository.MaintenanceRepository;
import oi.projet.springboot.ImmobilierApp.repository.MaintenancePhotoRepository;
import oi.projet.springboot.ImmobilierApp.repository.ResidenceRepository;
import oi.projet.springboot.ImmobilierApp.repository.LocataireProfileRepository;
import oi.projet.springboot.ImmobilierApp.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class MaintenanceService {
    @Autowired
    private final MaintenanceRepository maintenanceRepository;
    @Autowired
    private final MaintenancePhotoRepository maintenancePhotoRepository;
    @Autowired
    private final ResidenceRepository residenceRepository;
    @Autowired
    private final LocataireProfileRepository locataireProfileRepository;
    @Autowired
    private final UserRepository userRepository;

    public List<Maintenance> getAllMaintenances() {
        return maintenanceRepository.findAll();
    }

    public Optional<Maintenance> getMaintenanceById(Long id) {
        return maintenanceRepository.findById(id);
    }

    public List<Maintenance> getMaintenancesByResidence(Long residenceId) {
        return maintenanceRepository.findByResidenceIdResidence(residenceId);
    }

    public List<Maintenance> getMaintenancesByStatut(Maintenance.Statut statut) {
        return maintenanceRepository.findByStatut(statut);
    }

    public List<Maintenance> getMaintenancesByPriorite(Maintenance.Priorite priorite) {
        return maintenanceRepository.findByPriorite(priorite);
    }

    public List<Maintenance> getMaintenancesByTechnicien(Long technicienId) {
        return maintenanceRepository.findByTechnicienId(technicienId);
    }

    public Maintenance creerMaintenance(Long residenceId, Long locataireId, Maintenance maintenance) {Residence residence = residenceRepository.findById(residenceId)
            .orElseThrow(() -> new RuntimeException("Résidence introuvable"));

        maintenance.setResidence(residence);
        maintenance.setDateSignalement(LocalDateTime.now());
        maintenance.setStatut(Maintenance.Statut.SIGNALER);

        // Si un locataire signale la maintenance
        if (locataireId != null) {
            LocataireProfile locataire = locataireProfileRepository.findById(locataireId)
                    .orElseThrow(() -> new RuntimeException("Locataire introuvable"));
            // Note: Vous devrez ajouter cette relation dans votre entité Maintenance
        }

        return maintenanceRepository.save(maintenance);
    }

    public Maintenance assignerTechnicien(Long maintenanceId, Long technicienId) {
        Maintenance maintenance = maintenanceRepository.findById(maintenanceId)
                .orElseThrow(() -> new RuntimeException("Maintenance introuvable"));
        User technicien = userRepository.findById(technicienId)
                .orElseThrow(() -> new RuntimeException("Technicien introuvable"));

        // Vérifier que l'utilisateur a bien le rôle TECHNICIEN
        boolean isTechnicien = technicien.getRoles().stream()
                .anyMatch(role -> role.getName() == Role.roleName.TECHNICIEN);

        if (!isTechnicien) {
            throw new RuntimeException("L'utilisateur n'est pas un technicien");
        }

        // Ajouter la maintenance à la liste des maintenances du technicien
        technicien.getMaintenancesAssignees().add(maintenance);
        userRepository.save(technicien);

        maintenance.setStatut(Maintenance.Statut.EN_COURS);

        return maintenanceRepository.save(maintenance);
    }

    public Maintenance updateStatut(Long maintenanceId, Maintenance.Statut nouveauStatut) {
        Maintenance maintenance = maintenanceRepository.findById(maintenanceId)
                .orElseThrow(() -> new RuntimeException("Maintenance introuvable"));

        maintenance.setStatut(nouveauStatut);

        if (nouveauStatut == Maintenance.Statut.RESOLU) {
            maintenance.setDateIntervention(LocalDate.now());
        }

        return maintenanceRepository.save(maintenance);
    }

    public Maintenance updateMaintenance(Long id, Maintenance maintenanceDetails) {
        Maintenance maintenance = maintenanceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Maintenance introuvable"));

        maintenance.setTitre(maintenanceDetails.getTitre());
        maintenance.setDescription(maintenanceDetails.getDescription());
        maintenance.setCategorie(maintenanceDetails.getCategorie());
        maintenance.setPriorite(maintenanceDetails.getPriorite());
        maintenance.setCoutReel(maintenanceDetails.getCoutReel());

        return maintenanceRepository.save(maintenance);
    }

    public MaintenancePhoto ajouterPhoto(Long maintenanceId, String photoUrl, String typePhoto) {
        Maintenance maintenance = maintenanceRepository.findById(maintenanceId)
                .orElseThrow(() -> new RuntimeException("Maintenance introuvable"));

        MaintenancePhoto photo = new MaintenancePhoto();
        photo.setUrlPhoto(photoUrl);
        photo.setTypePhoto(typePhoto);
        photo.setUploadDate(LocalDateTime.now());
        photo.setMaintenance(maintenance);

        return maintenancePhotoRepository.save(photo);
    }

    public void supprimerPhoto(Long photoId) {
        if (!maintenancePhotoRepository.existsById(photoId)) {
            throw new RuntimeException("Photo introuvable avec l'ID : " + photoId);
        }
        maintenancePhotoRepository.deleteById(photoId);
    }

    public List<Maintenance> getMaintenancesUrgentes() {
        return maintenanceRepository.findByPriorite(Maintenance.Priorite.URGENT);
    }

    public List<Maintenance> getMaintenancesEnCours() {
        return maintenanceRepository.findByStatut(Maintenance.Statut.EN_COURS);
    }

    public void deleteMaintenance(Long id) {
        if (!maintenanceRepository.existsById(id)) {
            throw new RuntimeException("Maintenance introuvable avec l'ID : " + id);
        }
        maintenanceRepository.deleteById(id);
    }
}
