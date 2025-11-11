package oi.projet.springboot.ImmobilierApp.dto.input;

import lombok.Data;
import javax.validation.constraints.Min;

@Data
public class EquipementUpdateDTO {
    private String nomEquipement;

    @Min(value = 0)
    private Integer quantite;

    private String etat;
    private String description;
    private String urlImageEquipement;
}
