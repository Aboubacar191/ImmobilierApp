package oi.projet.springboot.ImmobilierApp.mapper;

import oi.projet.springboot.ImmobilierApp.dto.input.EquipementInputDTO;
import oi.projet.springboot.ImmobilierApp.dto.input.EquipementUpdateDTO;
import oi.projet.springboot.ImmobilierApp.dto.output.EquipementOutputDTO;
import oi.projet.springboot.ImmobilierApp.models.Equipement;
import org.springframework.stereotype.Component;

@Component
public class EquipementMapper {

    public Equipement toEntity(EquipementInputDTO dto) {
        if (dto == null) return null;

        Equipement equipement = new Equipement();
        equipement.setNomEquipement(dto.getNomEquipement());
        equipement.setDescription(dto.getDescription());
        equipement.setUrlImageEquipement(dto.getUrlImageEquipement());

        return equipement;
    }

    public void updateEntityFromDTO(EquipementUpdateDTO dto, Equipement equipement) {
        if (dto == null || equipement == null) return;

        if (dto.getNomEquipement() != null) equipement.setNomEquipement(dto.getNomEquipement());
        if (dto.getDescription() != null) equipement.setDescription(dto.getDescription());
        if (dto.getUrlImageEquipement() != null) equipement.setUrlImageEquipement(dto.getUrlImageEquipement());
    }

    public EquipementOutputDTO toDTO(Equipement equipement) {
        if (equipement == null) return null;

        EquipementOutputDTO dto = new EquipementOutputDTO();
        dto.setIdEquipement(equipement.getIdEquipement());
        dto.setNomEquipement(equipement.getNomEquipement());
        dto.setDescription(equipement.getDescription());
        dto.setUrlImageEquipement(equipement.getUrlImageEquipement());

        return dto;
    }
}
