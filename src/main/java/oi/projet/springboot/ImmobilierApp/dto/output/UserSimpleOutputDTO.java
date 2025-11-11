package oi.projet.springboot.ImmobilierApp.dto.output;

import lombok.Data;

@Data
public class UserSimpleOutputDTO {
    private Long id;
    private String nom;
    private String prenom;
    private String email;
    private String telephone1;
    private String photoProfile;
}
