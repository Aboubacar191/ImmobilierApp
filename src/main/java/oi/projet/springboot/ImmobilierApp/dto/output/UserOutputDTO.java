package oi.projet.springboot.ImmobilierApp.dto.output;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.Set;

@Data
public class UserOutputDTO {
    private Long id;
    private String nom;
    private String prenom;
    private String adresse;
    private String telephone1;
    private String telephone2;
    private String email;
    private String photoProfile;
    private Boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Set<RoleOutputDTO> roles;
    private LocataireProfileOutputDTO locataireProfile;
}
