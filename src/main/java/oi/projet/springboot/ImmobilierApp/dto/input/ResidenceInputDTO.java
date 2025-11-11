package oi.projet.springboot.ImmobilierApp.dto.input;

import lombok.Data;
import oi.projet.springboot.ImmobilierApp.models.Residence;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
public class ResidenceInputDTO {

    @NotBlank(message = "Le nom de la résidence est obligatoire")
    private String nomResidence;

    @NotBlank(message = "L'adresse est obligatoire")
    private String adresse;

    @NotBlank(message = "La ville est obligatoire")
    private String ville;

    @NotBlank(message = "Le pays est obligatoire")
    private String pays;

    private String description;

    @NotNull(message = "Le nombre maximum de locataires est obligatoire")
    @Min(value = 1, message = "Le nombre maximum doit être au moins 1")
    private Long nbMaxLocataire;

    @NotNull(message = "Le type de logement est obligatoire")
    private Residence.Tn typeLogement;
}
