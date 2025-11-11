package oi.projet.springboot.ImmobilierApp.dto.input;

import lombok.Data;
import oi.projet.springboot.ImmobilierApp.models.Paiement;
import javax.validation.constraints.*;
import java.math.BigDecimal;
import java.util.Date;

@Data
public class PaiementInputDTO {

    @NotNull(message = "L'ID du locataire est obligatoire")
    private Long locataireId;

    @NotNull(message = "L'ID de la résidence est obligatoire")
    private Long residenceId;

    private Long gestionnaireId; // Obligatoire seulement si mode = Physique

    @NotNull(message = "La date de paiement est obligatoire")
    private Date datePaiement;

    @NotNull(message = "Le montant est obligatoire")
    @DecimalMin(value = "0.0", inclusive = false, message = "Le montant doit être positif")
    private BigDecimal montant;

    @NotNull(message = "Le mode de paiement est obligatoire")
    private Paiement.method modepaiement;

    @NotBlank(message = "Le mois concerné est obligatoire")
    private String moisConcerne;

    private String referenceTransaction;
}
