package oi.projet.springboot.ImmobilierApp.dto.input;

import lombok.Data;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
public class MaintenancePhotoInputDTO {

    @NotNull(message = "L'ID de la maintenance est obligatoire")
    private Long maintenanceId;

    @NotBlank(message = "L'URL de la photo est obligatoire")
    private String urlPhoto;

    @NotBlank(message = "Le type de photo est obligatoire")
    private String typePhoto; // AVANT, APRES, PROBLEME, etc.
}
