package oi.projet.springboot.ImmobilierApp.dto.input;

import lombok.Data;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
public class RapportInputDTO {

    @NotNull(message = "L'ID de l'utilisateur est obligatoire")
    private Long userId;

    private Long residenceId; // Optionnel pour les rapports globaux

    @NotBlank(message = "Le type de rapport est obligatoire")
    private String typeRapport; // FINANCIER, OCCUPATION, MAINTENANCE, etc.

    @NotBlank(message = "Le titre est obligatoire")
    private String titre;

    private String periodeDebut;
    private String periodeFin;

    @NotBlank(message = "Le format de fichier est obligatoire")
    private String formatFichier; // PDF, EXCEL, CSV
}
