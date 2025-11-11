package oi.projet.springboot.ImmobilierApp.repository;

import oi.projet.springboot.ImmobilierApp.models.LocataireProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LocataireProfileRepository extends JpaRepository<LocataireProfile, Long> {
    Optional<LocataireProfile> findByUserId(Long userId);

    List<LocataireProfile> findByStatutOccupation(LocataireProfile.StatutOccupation statutOccupation);

    List<LocataireProfile> findByResidenceIdResidence(Long residenceId);
}
