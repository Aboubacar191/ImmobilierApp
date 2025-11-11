package oi.projet.springboot.ImmobilierApp.dto.output;

import lombok.Data;
import oi.projet.springboot.ImmobilierApp.models.Paiement;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;

@Data
public class PaiementOutputDTO {
    private Long idPaiement;
    private Date datePaiement;
    private BigDecimal montant;
    private Paiement.method modepaiement;
    private Paiement.Statut statut;
    private String moisConcerne;
    private LocalDateTime dateEnregistrement;
    private String referenceTransaction;

    // Informations du locataire
    private Long locataireId;
    private String locataireNom;
    private String locatairePrenom;

    // Informations de la résidence
    private Long residenceId;
    private String residenceNom;

    // Informations du gestionnaire
    private Long gestionnaireId;
    private String gestionnaireNom;
}
