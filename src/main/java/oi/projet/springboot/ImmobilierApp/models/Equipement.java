package oi.projet.springboot.ImmobilierApp.models;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;
import lombok.*;

@Entity
@ToString
@Data
@Getter
@Setter
@AllArgsConstructor
public class Equipement implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long idEquipement;

    @Column(nullable = false)
    private String nomEquipement;

    private String urlImageEquipement;

    @Column(nullable = true)
    private String description;

    private Long Quantite;

    private LocalDateTime createdAt;

    private boolean active;

    @ManyToOne
    @JoinColumn(name = "residence_id", nullable = false)
    private Residence residence;

    public Equipement() {

    }

    public Equipement(String nomEquipement, String urlImageEquipement, String description, Boolean active) {
        this.nomEquipement = nomEquipement;
        this.urlImageEquipement = urlImageEquipement;
        this.description = description;
        this.active = active;
    }

    public long getIdEquipement() {
        return idEquipement;
    }

    public void setIdEquipement(long idEquipement) {
        this.idEquipement = idEquipement;
    }

    public String getNomEquipement() {
        return nomEquipement;
    }

    public void setNomEquipement(String nomEquipement) {
        this.nomEquipement = nomEquipement;
    }

    public String getUrlImageEquipement() {
        return urlImageEquipement;
    }

    public void setUrlImageEquipement(String urlImageEquipement) {
        this.urlImageEquipement = urlImageEquipement;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }



}
