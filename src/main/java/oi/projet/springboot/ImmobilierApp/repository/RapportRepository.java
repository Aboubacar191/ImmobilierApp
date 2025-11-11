package oi.projet.springboot.ImmobilierApp.repository;

import oi.projet.springboot.ImmobilierApp.models.Rapport;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RapportRepository extends JpaRepository<Rapport, Long> {
    List<Rapport> findByUserId(Long userId);

    List<Rapport> findByResidenceIdResidence(Long residenceId);

    List<Rapport> findByTypeRapport(String typeRapport);

    List<Rapport> findByPeriodeDebutAndPeriodeFin(String periodeDebut, String periodeFin);
}
