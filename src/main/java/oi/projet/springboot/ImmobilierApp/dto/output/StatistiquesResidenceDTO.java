package oi.projet.springboot.ImmobilierApp.dto.output;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class StatistiquesResidenceDTO {
    private Long residenceId;
    private String residenceNom;
    private Long nombreLocataires;
    private Long capaciteMax;
    private Double tauxOccupation;
    private BigDecimal totalPaiementsValidés;
    private BigDecimal totalPaiementsEnAttente;
    private Long nombreMaintenancesEnCours;
    private Long nombreMaintenancesResolues;
}
