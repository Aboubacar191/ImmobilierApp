package oi.projet.springboot.ImmobilierApp.dto.output;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.Set;

@Data
@AllArgsConstructor
public class LoginResponseDTO {
    private String token;
    private String type = "Bearer";
    private Long userId;
    private String email;
    private String nom;
    private String prenom;
    private Set<String> roles;

    public LoginResponseDTO(String token, Long userId, String email, String nom, String prenom, Set<String> roles) {
        this.token = token;
        this.userId = userId;
        this.email = email;
        this.nom = nom;
        this.prenom = prenom;
        this.roles = roles;
    }
}
