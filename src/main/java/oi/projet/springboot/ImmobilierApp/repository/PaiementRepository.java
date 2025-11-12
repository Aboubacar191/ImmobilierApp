package oi.projet.springboot.ImmobilierApp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import oi.projet.springboot.ImmobilierApp.models.Paiement;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PaiementRepository extends JpaRepository<Paiement, Long> {
    List<Paiement> findByLocataireProfileId(Long locataireId);
    List<Paiement> findByResidenceIdResidence(Long residenceId);
    List<Paiement> findByModepaiement(Paiement.method modepaiement);
    List<Paiement> findByStatut(Paiement.Statut statut);
    List<Paiement> findByMoisConcerne(String moisConcerne);
}
