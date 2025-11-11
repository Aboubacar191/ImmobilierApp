package oi.projet.springboot.ImmobilierApp.dto.input;

import lombok.Data;
import oi.projet.springboot.ImmobilierApp.models.Maintenance;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

@Data
public class MaintenanceInputDTO {

    @NotNull(message = "L'ID de la résidence est obligatoire")
    private Long residenceId;

    private Long locataireId; // Peut être null si signalé par un gestionnaire

    @NotBlank(message = "Le titre est obligatoire")
    private String titre;

    @NotBlank(message = "La description est obligatoire")
    private String description;

    @NotBlank(message = "La catégorie est obligatoire")
    private String categorie;

    @NotNull(message = "La priorité est obligatoire")
    private Maintenance.Priorite priorite;

    private BigDecimal coutEstime;
}
