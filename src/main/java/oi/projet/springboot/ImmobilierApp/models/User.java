package oi.projet.springboot.ImmobilierApp.models;

import jakarta.persistence.*;
import lombok.*;


import javax.validation.constraints.Pattern;
import java.time.LocalDateTime;
import java.util.*;

@Entity
@Getter
@Setter
@AllArgsConstructor
public class User {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    protected long id;

    protected String photoProfile;

    @Column(nullable = false)
    protected String nom;

    @Column(nullable = false)
    protected String prenom;

    @Column(nullable = false)
    protected String adresse;

    @Pattern(regexp = "\\d{9,}", message = "Numéro de téléphone invalide")
    @Column(nullable = false, unique = true)
    protected String telephone1;

    @Pattern(regexp = "\\d{9,}", message = "Numéro de téléphone invalide")
    protected String telephone2;

    @Enumerated(EnumType.STRING)
    private Boolean active;

    @Pattern(regexp = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$", message = "Email invalide")
    @Column(nullable = false, unique = true)
    protected String email;

    @Column(nullable = false)
    protected String password;

    private LocalDateTime CreatdAt;

    private LocalDateTime UpdatedAt;


    @OneToMany(mappedBy = "user" , cascade = CascadeType.ALL)
    private List<Notification> notifications = new ArrayList<>();

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private  List<Rapport> rapports = new ArrayList<>();

    @OneToMany(mappedBy = "technicien")
    private List<Maintenance> maintenancesAssignees = new ArrayList<>();

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "user_roles",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private Set<Role> roles = new HashSet<>();



    public User() {

    }

    public User(String photoProfile, String nom, String prenom, String adresse, String telephone1, String telephone2, Boolean active, String email, String password) {
        this.photoProfile = photoProfile;
        this.nom = nom;
        this.prenom = prenom;
        this.adresse = adresse;
        this.telephone1 = telephone1;
        this.telephone2 = telephone2;
        this.active = active;
        this.email = email;
        this.password = password;
        CreatdAt = LocalDateTime.now();

    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getPhotoProfile() {
        return photoProfile;
    }

    public void setPhotoProfile(String photoProfile) {
        this.photoProfile = photoProfile;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getTelephone1() {
        return telephone1;
    }

    public void setTelephone1(String telephone1) {
        this.telephone1 = telephone1;
    }

    public String getTelephone2() {
        return telephone2;
    }

    public void setTelephone2(String telephone2) {
        this.telephone2 = telephone2;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public LocalDateTime getCreatdAt() {
        return CreatdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return UpdatedAt;
    }


    public List<Notification> getNotifications() {
        return notifications;
    }

    public void setNotifications(List<Notification> notifications) {
        this.notifications = notifications;
    }

    public List<Rapport> getRapports() {
        return rapports;
    }

    public void setRapports(List<Rapport> rapports) {
        this.rapports = rapports;
    }



    public Set<Role> getRoles() {
        return roles;
    }

    public void setRoles(Set<Role> roles) {
        this.roles = roles;
    }


    public List<Maintenance> getMaintenancesAssignees() {
        return maintenancesAssignees;
    }


}
