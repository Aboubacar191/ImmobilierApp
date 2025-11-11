package oi.projet.springboot.ImmobilierApp.repository;


import oi.projet.springboot.ImmobilierApp.models.Paiement;
import oi.projet.springboot.ImmobilierApp.models.Role;
import oi.projet.springboot.ImmobilierApp.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    List<User> findByRoles_Name(Role.roleName roleName);

    boolean existsByEmail(String email);

    boolean existsByTelephone1(String telephone1);
}

