package oi.projet.springboot.ImmobilierApp.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDateTime;
@Entity
@Getter
@Setter
@AllArgsConstructor
public class MaintenancePhoto implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String urlPhoto;
    private String typePhoto;
    private LocalDateTime uploadDate;

    @ManyToOne
    private Maintenance maintenance;

    public MaintenancePhoto() {
    }

    public MaintenancePhoto(String urlPhoto, String typePhoto, LocalDateTime uploadDate, Maintenance maintenance) {
        this.urlPhoto = urlPhoto;
        this.typePhoto = typePhoto;
        this.uploadDate = uploadDate;
        this.maintenance = maintenance;
    }
}
