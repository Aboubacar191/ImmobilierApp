package oi.projet.springboot.ImmobilierApp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import oi.projet.springboot.ImmobilierApp.models.Maintenance;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MaintenanceRepository extends JpaRepository<Maintenance, Long>{

    List<Maintenance> findByTechnicienId(Long technicienId);

    List<Maintenance> findByPriorite(Maintenance.Priorite priorite);

    List<Maintenance> findByStatut(Maintenance.Statut statut);

    List<Maintenance> findByResidenceIdResidence(Long residenceId);
}
