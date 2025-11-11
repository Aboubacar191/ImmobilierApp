package oi.projet.springboot.ImmobilierApp.dto.input;

import lombok.Data;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
public class NotificationInputDTO {

    @NotNull(message = "L'ID de l'utilisateur est obligatoire")
    private Long userId;

    @NotBlank(message = "L'expéditeur est obligatoire")
    private String expediteur;

    @NotBlank(message = "Le titre est obligatoire")
    private String title;

    @NotBlank(message = "Le message est obligatoire")
    private String message;

    @NotBlank(message = "Le type est obligatoire")
    private String type; // PAIEMENT, MAINTENANCE, RAPPEL, INFO, etc.
}
