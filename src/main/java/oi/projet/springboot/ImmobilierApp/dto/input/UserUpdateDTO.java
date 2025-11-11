package oi.projet.springboot.ImmobilierApp.dto.input;

import lombok.Data;
import javax.validation.constraints.Email;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

@Data
public class UserUpdateDTO {

    @Size(max = 100)
    private String nom;

    @Size(max = 100)
    private String prenom;

    private String adresse;

    @Pattern(regexp = "\\d{9,}", message = "Numéro de téléphone invalide")
    private String telephone1;

    @Pattern(regexp = "\\d{9,}", message = "Numéro de téléphone invalide")
    private String telephone2;

    @Email(message = "Email invalide")
    private String email;

    private String photoProfile;
}
