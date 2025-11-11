package oi.projet.springboot.ImmobilierApp.dto.output;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class RapportOutputDTO {
    private Integer id;
    private String typeRapport;
    private String titre;
    private String contenu;
    private String periodeDebut;
    private String periodeFin;
    private String formatFichier;
    private String cheminFichier;
    private LocalDateTime dateGeneration;

    // Informations de l'utilisateur générateur
    private Long userId;
    private String userNom;

    // Informations de la résidence
    private Long residenceId;
    private String residenceNom;
}
