package oi.projet.springboot.ImmobilierApp.dto.input;

import lombok.Data;
import oi.projet.springboot.ImmobilierApp.models.Residence;
import javax.validation.constraints.Min;

@Data
public class ResidenceUpdateDTO {
    private String nomResidence;
    private String adresse;
    private String ville;
    private String pays;
    private String description;

    @Min(value = 1)
    private Long nbMaxLocataire;

    private Residence.Tn typeLogement;
}
