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
public class Notification implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String Expediteur;
    private String title;
    private String message;
    private String type;
    private Boolean lu;
    private LocalDateTime dateEnvoi;
    private LocalDateTime dateLecture;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    public Notification() {
    }

    public Notification(String expediteur, String title, String message, String type, Boolean lu) {
        Expediteur = expediteur;
        this.title = title;
        this.message = message;
        this.type = type;
        this.lu = lu;
        this.dateEnvoi = LocalDateTime.now();
    }

    public void setDateLecture(LocalDateTime dateLecture) {
        this.dateLecture = dateLecture;
    }

    public void setLu(Boolean lu) {
        this.lu = lu;
    }
}
