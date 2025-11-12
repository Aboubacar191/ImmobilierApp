package oi.projet.springboot.ImmobilierApp.models;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@ToString
@AllArgsConstructor
public class Paiement implements Serializable {




    public enum method {
        Physique,
        OrangeMoney,
        MTnMoney,
        MoovMoney,
        Wave

    }

    public enum Statut {
        VALIDE,
        EN_ATTENTE,
        RENBOURSE

    }
    public enum TypePaiement {
        LOYER,
        CAUTION,
        AVANCE,
        ELECTRICITE,
        EAU,
        INTERNET,
        PENALITE,
        AUTRE
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long idPaiement;

    @Temporal(TemporalType.DATE)
    private Date datePaiement;

    private BigDecimal montant;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private method modepaiement;

    @Enumerated(EnumType.STRING)
    private Statut statut;

    private String moisConcerne;

    private LocalDateTime DateEnregistrement;

    private String referenceTranscation;

    @ManyToOne
    @JoinColumn(name = "locataire_profile_id", nullable = false)
    private LocataireProfile locataireProfile; // Le locataire qui paie

    @ManyToOne
    @JoinColumn(name = "residence_id", nullable = false)
    private Residence residence;

    @ManyToOne
    @JoinColumn(name = "gestionnaire_id") // Peut être null si paiement mobile
    private User gestionnaire; // Le gestionnaire qui enregistre (si liquide)

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private TypePaiement typePaiement; // LOYER, CAUTION, EAU, etc.

    public void setGestionnaire(User gestionnaire) {
        this.gestionnaire = gestionnaire;
    }

    public Paiement() {

    }

    public Paiement(Date datePaiement, BigDecimal montant, method modepaiement, Statut statut, String moisConcerne, String referenceTranscation) {
        this.datePaiement = datePaiement;
        this.montant = montant;
        this.modepaiement = modepaiement;
        this.statut = statut;
         this.moisConcerne= moisConcerne;
        DateEnregistrement = LocalDateTime.now();
        this.referenceTranscation = referenceTranscation;
    }

    public long getIdPaiement() {
        return idPaiement;
    }

    public Date getDatePaiement() {
        return datePaiement;
    }

    public BigDecimal getMontant() {
        return montant;
    }

    public method getModepaiement() {
        return modepaiement;
    }

    public Statut getStatut() {
        return statut;
    }

    public String getMoisConcerne() {
        return moisConcerne;
    }

    public LocalDateTime getDateEnregistrement() {
        return DateEnregistrement;
    }

    public String getReferenceTranscation() {
        return referenceTranscation;
    }

    public LocataireProfile getLocataireProfile() {
        return locataireProfile;
    }

    public Residence getResidence() {
        return residence;
    }

    public User getGestionnaire() {
        return gestionnaire;
    }

    public TypePaiement getTypePaiement() {
        return typePaiement;
    }


}
