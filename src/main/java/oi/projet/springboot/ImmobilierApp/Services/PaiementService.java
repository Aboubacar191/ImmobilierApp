package oi.projet.springboot.ImmobilierApp.Services;

import oi.projet.springboot.ImmobilierApp.models.Paiement;
import oi.projet.springboot.ImmobilierApp.models.LocataireProfile;
import oi.projet.springboot.ImmobilierApp.models.Residence;
import oi.projet.springboot.ImmobilierApp.models.User;
import oi.projet.springboot.ImmobilierApp.repository.PaiementRepository;
import oi.projet.springboot.ImmobilierApp.repository.LocataireProfileRepository;
import oi.projet.springboot.ImmobilierApp.repository.ResidenceRepository;
import oi.projet.springboot.ImmobilierApp.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class PaiementService {
    @Autowired
    private final PaiementRepository paiementRepository;
    @Autowired
    private final LocataireProfileRepository locataireProfileRepository;
    @Autowired
    private final ResidenceRepository residenceRepository;
    @Autowired
    private final UserRepository userRepository;

    public List<Paiement> getAllPaiements() {
        return paiementRepository.findAll();
    }

    public Optional<Paiement> getPaiementById(Long id) {
        return paiementRepository.findById(id);
    }

    public List<Paiement> getPaiementsByLocataire(Long locataireId) {
        return paiementRepository.findByLocataireProfileId(locataireId);
    }

    public List<Paiement> getPaiementsByResidence(Long residenceId) {
        return paiementRepository.findByResidenceIdResidence(residenceId);
    }

    public List<Paiement> getPaiementsByModePaiement(Paiement.method modePaiement) {
        return paiementRepository.findByModepaiement(modePaiement);
    }

    public List<Paiement> getPaiementsByStatut(Paiement.Statut statut) {
        return paiementRepository.findByStatut(statut);
    }



    public List<Paiement> getPaiementsByMois(String mois) {
        return paiementRepository.findByMoisConcerne(mois);
    }

    public Paiement enregistrerPaiement(Long locataireId, Long residenceId, Long gestionnaireId, Paiement paiement) {
        LocataireProfile locataire = locataireProfileRepository.findById(locataireId)
                .orElseThrow(() -> new RuntimeException("Locataire introuvable"));
        Residence residence = residenceRepository.findById(residenceId)
                .orElseThrow(() -> new RuntimeException("Résidence introuvable"));

        paiement.setDateEnregistrement(LocalDateTime.now());
        paiement.setStatut(Paiement.Statut.EN_ATTENTE);
        paiement.setResidence(residence);

        // Si paiement liquide, enregistrer le gestionnaire
        if (paiement.getModepaiement() == Paiement.method.Physique && gestionnaireId != null) {
            User gestionnaire = userRepository.findById(gestionnaireId)
                    .orElseThrow(() -> new RuntimeException("Gestionnaire introuvable"));
            paiement.setGestionnaire(gestionnaire);
        }

        return paiementRepository.save(paiement);
    }

    public Paiement validerPaiement(Long paiementId, Long validateurId) {
        Paiement paiement = paiementRepository.findById(paiementId)
                .orElseThrow(() -> new RuntimeException("Paiement introuvable"));

        paiement.setStatut(Paiement.Statut.VALIDE);

        return paiementRepository.save(paiement);
    }

    public Paiement rejeterPaiement(Long paiementId) {
        Paiement paiement = paiementRepository.findById(paiementId)
                .orElseThrow(() -> new RuntimeException("Paiement introuvable"));

        // On ne peut pas supprimer un paiement VALIDE, on change juste le statut
        paiement.setStatut(Paiement.Statut.RENBOURSE);

        return paiementRepository.save(paiement);
    }

    public BigDecimal getTotalPaiementsByResidence(Long residenceId) {
        List<Paiement> paiements = paiementRepository.findByResidenceIdResidence(residenceId);
        return paiements.stream()
                .filter(p -> p.getStatut() == Paiement.Statut.VALIDE)
                .map(Paiement::getMontant)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public BigDecimal getTotalPaiementsByLocataire(Long locataireId) {
        List<Paiement> paiements = paiementRepository.findByLocataireProfileId(locataireId);
        return paiements.stream()
                .filter(p -> p.getStatut() == Paiement.Statut.VALIDE)
                .map(Paiement::getMontant)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public void deletePaiement(Long id) {
        Paiement paiement = paiementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Paiement introuvable"));

        // Ne pas supprimer un paiement validé
        if (paiement.getStatut() == Paiement.Statut.VALIDE) {
            throw new RuntimeException("Impossible de supprimer un paiement validé");
        }

        paiementRepository.deleteById(id);
    }
}
