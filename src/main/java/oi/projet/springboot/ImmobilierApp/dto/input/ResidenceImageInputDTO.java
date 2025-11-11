package oi.projet.springboot.ImmobilierApp.dto.input;

import lombok.Data;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
public class ResidenceImageInputDTO {

    @NotNull(message = "L'ID de la résidence est obligatoire")
    private Long residenceId;

    @NotBlank(message = "L'URL de l'image est obligatoire")
    private String imageUrl;

    @NotBlank(message = "Le type d'image est obligatoire")
    private String typeImage;

    private String description;
}
