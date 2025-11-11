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
public class ResidenceImage implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String ImageUrl;
    private String typeImage;
    private String description;
    private LocalDateTime uploadDate;

    @ManyToOne
    private Residence residence;

    public ResidenceImage() {
    }

    public ResidenceImage(String imageUrl, String typeImage, String description) {
        ImageUrl = imageUrl;
        this.typeImage = typeImage;
        this.description = description;
        this.uploadDate = LocalDateTime.now();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getImageUrl() {
        return ImageUrl;
    }

    public void setImageUrl(String imageUrl) {
        ImageUrl = imageUrl;
    }

    public String getTypeImage() {
        return typeImage;
    }

    public void setTypeImage(String typeImage) {
        this.typeImage = typeImage;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getUploadDate() {
        return uploadDate;
    }


    public Residence getResidence() {
        return residence;
    }

    public void setResidence(Residence residence) {
        this.residence = residence;
    }
}
