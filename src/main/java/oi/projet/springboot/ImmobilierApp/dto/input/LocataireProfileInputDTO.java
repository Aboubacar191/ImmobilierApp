package oi.projet.springboot.ImmobilierApp.dto.input;

import lombok.Data;
import oi.projet.springboot.ImmobilierApp.models.LocataireProfile;
import javax.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class LocataireProfileInputDTO {

    @NotNull(message = "L'ID de l'utilisateur est obligatoire")
    private Long userId;

    @NotNull(message = "L'ID de la résidence est obligatoire")
    private Long residenceId;

    @NotBlank(message = "Le numéro de lit est obligatoire")
    private String numeroLit;

    @NotNull(message = "La date d'entrée est obligatoire")
    private LocalDate dateEntree;

    private LocalDate dateSortie;

    @NotNull(message = "Le loyer mensuel est obligatoire")
    @DecimalMin(value = "0.0", inclusive = false, message = "Le loyer doit être positif")
    private BigDecimal loyerMensuel;

    @Pattern(regexp = "\\d{9,}", message = "Numéro de téléphone d'urgence invalide")
    private String contactUrgence;
}
