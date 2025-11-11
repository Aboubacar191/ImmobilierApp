package oi.projet.springboot.ImmobilierApp.models;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;



@Entity
@ToString
@Data
@Getter
@Setter
@AllArgsConstructor
public class Residence implements Serializable {



    public enum Tn {
        T1,
        T2,
        T3,
        T4,
        T5
   }
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private long idResidence;

    @Column(length = 60 , nullable = false)
    private String nomResidence;

    @Column(nullable = false)
    private String adresse;

    @Column(nullable = false)
    private String ville;

    private String description;

    @Column(nullable = false)
    private  String pays;

    @Column(nullable = false)
    private long nbActuelLocataire;

    @Column(nullable = false)
    private long nbMaxLocataire;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Tn TypeLogement;

    private LocalDateTime CreatdAt;




    @OneToMany(mappedBy = "residence",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    private List<Maintenance> maintenanceList;



    @OneToMany(mappedBy = "residence", cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    private List<Rapport> rapportsList = new ArrayList<>();

    @OneToMany(mappedBy = "residence",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    private List<LocataireProfile> locataireProfileList = new ArrayList<>();

    @OneToMany(mappedBy = "residence",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    private List<Paiement> paiementList = new ArrayList<>();

    @OneToMany(mappedBy = "residence_id",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
    private List<Equipement> equipementList = new ArrayList<>();

    @OneToMany(mappedBy = "residence",
            cascade = {CascadeType.PERSIST, CascadeType.MERGE},
            orphanRemoval = true)
    private List<ResidenceImage> residenceImageList;



    public Residence() {

    }

 public Residence(String nomResidence, String adresse, String ville, String description, String pays, long nbActuelLocataire, long nbMaxLocataire, Tn typeLogement) {
  this.nomResidence = nomResidence;
  this.adresse = adresse;
  this.ville = ville;
  this.description = description;
  this.pays = pays;
  this.nbActuelLocataire = nbActuelLocataire;
  this.nbMaxLocataire = nbMaxLocataire;
  TypeLogement = typeLogement;
  CreatdAt = LocalDateTime.now();

 }

 public long getIdResidence() {
  return idResidence;
 }

 public void setIdResidence(long idResidence) {
  this.idResidence = idResidence;
 }

 public String getNomResidence() {
  return nomResidence;
 }

 public void setNomResidence(String nomResidence) {
  this.nomResidence = nomResidence;
 }

 public String getAdresse() {
  return adresse;
 }

 public void setAdresse(String adresse) {
  this.adresse = adresse;
 }

 public String getVille() {
  return ville;
 }

 public void setVille(String ville) {
  this.ville = ville;
 }

 public String getDescription() {
  return description;
 }

 public void setDescription(String description) {
  this.description = description;
 }

 public String getPays() {
  return pays;
 }

 public void setPays(String pays) {
  this.pays = pays;
 }

 public long getNbActuelLocataire() {
  return nbActuelLocataire;
 }

 public void setNbActuelLocataire(long nbActuelLocataire) {
  this.nbActuelLocataire = nbActuelLocataire;
 }

 public long getNbMaxLocataire() {
  return nbMaxLocataire;
 }

 public void setNbMaxLocataire(long nbMaxLocataire) {
  this.nbMaxLocataire = nbMaxLocataire;
 }

 public Tn getTypeLogement() {
  return TypeLogement;
 }

 public void setTypeLogement(Tn typeLogement) {
  TypeLogement = typeLogement;
 }

 public LocalDateTime getCreatdAt() {
  return CreatdAt;
 }



 public List<Maintenance> getMaintenanceList() {
  return maintenanceList;
 }

 public void setMaintenanceList(List<Maintenance> maintenanceList) {
  this.maintenanceList = maintenanceList;
 }



 public List<Rapport> getRapportsList() {
  return rapportsList;
 }

 public void setRapportsList(List<Rapport> rapportsList) {
  this.rapportsList = rapportsList;
 }

 public List<LocataireProfile> getLocataireProfileList() {
  return locataireProfileList;
 }

 public void setLocataireProfileList(List<LocataireProfile> locataireProfileList) {
  this.locataireProfileList = locataireProfileList;
 }

 public List<Paiement> getPaiementList() {
  return paiementList;
 }


 public List<Equipement> getEquipementList() {
  return equipementList;
 }

 public List<ResidenceImage> getResidenceImageList() {
  return residenceImageList;
 }

 public void setResidenceImageList(List<ResidenceImage> residenceImageList) {
  this.residenceImageList = residenceImageList;
 }
}
