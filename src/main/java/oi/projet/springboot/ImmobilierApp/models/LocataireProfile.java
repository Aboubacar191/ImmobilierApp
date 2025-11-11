package oi.projet.springboot.ImmobilierApp.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.Pattern;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
public class LocataireProfile implements Serializable {

    public enum StatutOccupation {
        ACTIF,
        PREAVIS,
        RESILIE,
        SUSPENDU
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String numeroLit;
    private LocalDate dateEntree;
    private LocalDate dateSortie;
    private BigDecimal LoyerMensuel;
    @Enumerated(EnumType.STRING)
    private StatutOccupation statutOccupation;
    @Pattern(regexp = "\\d{9,}", message = "Numéro de téléphone invalide")
    protected String ContactUrgenge;
    private LocalDateTime CreatdAt;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "residence_id")
    private Residence residence;


    public LocataireProfile() {

    }

    public LocataireProfile(String numeroLit, LocalDate dateEntree, LocalDate dateSortie, BigDecimal loyerMensuel, StatutOccupation statutOccupation, String contactUrgenge) {
        this.numeroLit = numeroLit;
        this.dateEntree = dateEntree;
        this.dateSortie = dateSortie;
        LoyerMensuel = loyerMensuel;
        this.statutOccupation = statutOccupation;
        ContactUrgenge = contactUrgenge;
        CreatdAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumeroLit() {
        return numeroLit;
    }

    public void setNumeroLit(String numeroLit) {
        this.numeroLit = numeroLit;
    }

    public LocalDate getDateEntree() {
        return dateEntree;
    }

    public void setDateEntree(LocalDate dateEntree) {
        this.dateEntree = dateEntree;
    }

    public LocalDate getDateSortie() {
        return dateSortie;
    }

    public void setDateSortie(LocalDate dateSortie) {
        this.dateSortie = dateSortie;
    }

    public BigDecimal getLoyerMensuel() {
        return LoyerMensuel;
    }

    public void setLoyerMensuel(BigDecimal loyerMensuel) {
        LoyerMensuel = loyerMensuel;
    }

    public StatutOccupation getStatutOccupation() {
        return statutOccupation;
    }

    public void setStatutOccupation(StatutOccupation statutOccupation) {
        this.statutOccupation = statutOccupation;
    }

    public String getContactUrgenge() {
        return ContactUrgenge;
    }

    public void setContactUrgenge(String contactUrgenge) {
        ContactUrgenge = contactUrgenge;
    }

    public LocalDateTime getCreatdAt() {
        return CreatdAt;
    }

    public void setCreatdAt(LocalDateTime creatdAt) {
        CreatdAt = creatdAt;
    }

    public Residence getResidence() {
        return residence;
    }

    public void setResidence(Residence residence) {
        this.residence = residence;
    }
}
