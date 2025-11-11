package oi.projet.springboot.ImmobilierApp.repository;

import org.springframework.data.jpa.repository.JpaRepository;


import oi.projet.springboot.ImmobilierApp.models.Residence;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ResidenceRepository  extends JpaRepository<Residence, Long>{


    List<Residence> findByVille(String ville);

    List<Residence> findByNbActuelLocataireLessThanNbMaxLocataire();
}
