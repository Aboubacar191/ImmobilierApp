package oi.projet.springboot.ImmobilierApp.dto.output;

import lombok.Data;
import oi.projet.springboot.ImmobilierApp.models.Maintenance;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class MaintenanceOutputDTO {
    private Long idMaintenance;
    private String titre;
    private String description;
    private LocalDateTime dateSignalement;
    private LocalDate dateIntervention;
    private String categorie;
    private Maintenance.Priorite priorite;
    private Maintenance.Statut statut;
    private BigDecimal coutEstime;
    private BigDecimal coutReel;

    // Informations de la résidence
    private Long residenceId;
    private String residenceNom;

    // Informations du locataire signaleur
    private Long locataireId;
    private String locataireNom;

    // Informations du technicien
    private Long technicienId;
    private String technicienNom;

    // Photos
    private List<MaintenancePhotoOutputDTO> photos;
}
