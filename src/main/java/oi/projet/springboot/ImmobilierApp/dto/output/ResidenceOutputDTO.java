package oi.projet.springboot.ImmobilierApp.dto.output;

import lombok.Data;
import oi.projet.springboot.ImmobilierApp.models.Residence;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class ResidenceOutputDTO {
    private Long idResidence;
    private String nomResidence;
    private String adresse;
    private String ville;
    private String pays;
    private String description;
    private Long nbActuelLocataire;
    private Long nbMaxLocataire;
    private Residence.Tn typeLogement;
    private Double tauxOccupation;
    private LocalDateTime createdAt;
    private List<ResidenceImageOutputDTO> images;
    private List<EquipementOutputDTO> equipements;
}
