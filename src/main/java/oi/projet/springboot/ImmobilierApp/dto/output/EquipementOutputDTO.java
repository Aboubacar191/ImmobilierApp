package oi.projet.springboot.ImmobilierApp.dto.output;

import lombok.Data;

@Data
public class EquipementOutputDTO {
    private Long idEquipement;
    private String nomEquipement;
    private Integer quantite;
    private String etat;
    private String description;
    private String urlImageEquipement;
    private Long residenceId;
    private String residenceNom;
}
