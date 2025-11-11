package oi.projet.springboot.ImmobilierApp.dto.output;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class StatistiquesGlobalesDTO {
    private Long nombreResidences;
    private Long nombreLocatairesActifs;
    private Long capaciteTotale;
    private Double tauxOccupationMoyen;
    private BigDecimal revenusTotal;
    private Long nombrePaiementsEnAttente;
    private Long nombreMaintenancesEnCours;
    private Long nombreMaintenancesUrgentes;
}
