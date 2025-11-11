package oi.projet.springboot.ImmobilierApp.dto.input;

import lombok.Data;
import oi.projet.springboot.ImmobilierApp.models.Maintenance;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class MaintenanceUpdateDTO {
    private String titre;
    private String description;
    private String categorie;
    private Maintenance.Priorite priorite;
    private Maintenance.Statut statut;
    private BigDecimal coutEstime;
    private BigDecimal coutReel;
    private LocalDate dateIntervention;
}
