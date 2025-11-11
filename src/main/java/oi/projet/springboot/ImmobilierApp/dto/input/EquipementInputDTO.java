package oi.projet.springboot.ImmobilierApp.dto.input;

import lombok.Data;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
public class EquipementInputDTO {

    @NotNull(message = "L'ID de la résidence est obligatoire")
    private Long residenceId;

    @NotBlank(message = "Le nom de l'équipement est obligatoire")
    private String nomEquipement;

    @NotNull(message = "La quantité est obligatoire")
    @Min(value = 0, message = "La quantité doit être positive")
    private Integer quantite;

    @NotBlank(message = "L'état est obligatoire")
    private String etat; // BON, MOYEN, MAUVAIS, NEUF, A_REMPLACER

    private String description;
    private String urlImageEquipement;
}
