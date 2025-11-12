package oi.projet.springboot.ImmobilierApp.models;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;
import lombok.*;

@Entity
@ToString
@Data
@Getter
@Setter
@AllArgsConstructor
public class Maintenance implements Serializable {

    public enum Priorite{
        URGENT,
        HAUTE,
        MOYENNE,
        BASSE
    }

    public enum Statut{
        SIGNALER,
        EN_COURS,
        RESOLU,
        ANNULER,
        REPPORTE
    }
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long idMaintenance;

    @Column(nullable = false)
    private String titre;

    private String Description;

    @Column(nullable = false)
    private LocalDateTime dateSignalement;

    private LocalDate dateIntervention;

    private  String categorie;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Priorite priorite;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Statut statut;

    private BigDecimal coutReel;


    @OneToMany(mappedBy = "maintenance", cascade = CascadeType.ALL)
    private List<MaintenancePhoto> maintenancePhotos = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "residence_id", nullable = false)
    private Residence residence;

    @ManyToOne
    @JoinColumn(name = "locataire_profile_id") // Peut être null
    private LocataireProfile locataireSignaleur;

    @ManyToOne
    @JoinColumn(name = "technicien_id") // Peut être null si pas encore assigné
    private User technicien;

    public Maintenance() {

    }

    public Maintenance(String titre, String description, String categorie, Maintenance.Priorite priorite, Maintenance.Statut statut, BigDecimal coutReel) {
        this.titre = titre;
        this.Description = description;
        this.dateSignalement = LocalDateTime.now();
        this.categorie = categorie;
        this.priorite = priorite;
        this.statut = statut;
        this.coutReel = coutReel;
    }

    public long getIdMaintenance() {
        return idMaintenance;
    }

    public String getTitre() {
        return titre;
    }

    public String getDescription() {
        return Description;
    }

    public LocalDateTime getDateSignalement() {
        return dateSignalement;
    }

    public LocalDate getDateIntervention() {
        return dateIntervention;
    }

    public String getCategorie() {
        return categorie;
    }

    public Maintenance.Priorite getPriorite() {
        return priorite;
    }

    public Maintenance.Statut getStatut() {
        return statut;
    }

    public BigDecimal getCoutReel() {
        return coutReel;
    }

    public Residence getResidence() {
        return residence;
    }

    public List<MaintenancePhoto> getMaintenancePhotos() {
        return maintenancePhotos;
    }

    public void setDateIntervention(LocalDate dateIntervention) {
        this.dateIntervention = dateIntervention;
    }

    public void setCoutReel(BigDecimal coutReel) {
        this.coutReel = coutReel;
    }
}
