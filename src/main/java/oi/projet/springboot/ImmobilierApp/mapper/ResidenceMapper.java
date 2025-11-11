package oi.projet.springboot.ImmobilierApp.mapper;

import oi.projet.springboot.ImmobilierApp.dto.input.ResidenceInputDTO;
import oi.projet.springboot.ImmobilierApp.dto.input.ResidenceUpdateDTO;
import oi.projet.springboot.ImmobilierApp.dto.output.ResidenceOutputDTO;
import oi.projet.springboot.ImmobilierApp.models.Residence;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class ResidenceMapper {

    private final ResidenceImageMapper residenceImageMapper;
    private final EquipementMapper equipementMapper;

    public ResidenceMapper(ResidenceImageMapper residenceImageMapper,
                           EquipementMapper equipementMapper) {
        this.residenceImageMapper = residenceImageMapper;
        this.equipementMapper = equipementMapper;
    }

    public Residence toEntity(ResidenceInputDTO dto) {
        if (dto == null) return null;

        Residence residence = new Residence();
        residence.setNomResidence(dto.getNomResidence());
        residence.setAdresse(dto.getAdresse());
        residence.setVille(dto.getVille());
        residence.setPays(dto.getPays());
        residence.setDescription(dto.getDescription());
        residence.setNbMaxLocataire(dto.getNbMaxLocataire());
        residence.setTypeLogement(dto.getTypeLogement());
        residence.setNbActuelLocataire(0L);

        return residence;
    }

    public void updateEntityFromDTO(ResidenceUpdateDTO dto, Residence residence) {
        if (dto == null || residence == null) return;

        if (dto.getNomResidence() != null) residence.setNomResidence(dto.getNomResidence());
        if (dto.getAdresse() != null) residence.setAdresse(dto.getAdresse());
        if (dto.getVille() != null) residence.setVille(dto.getVille());
        if (dto.getPays() != null) residence.setPays(dto.getPays());
        if (dto.getDescription() != null) residence.setDescription(dto.getDescription());
        if (dto.getNbMaxLocataire() != null) residence.setNbMaxLocataire(dto.getNbMaxLocataire());
        if (dto.getTypeLogement() != null) residence.setTypeLogement(dto.getTypeLogement());
    }

    public ResidenceOutputDTO toDTO(Residence residence) {
        if (residence == null) return null;

        ResidenceOutputDTO dto = new ResidenceOutputDTO();
        dto.setIdResidence(residence.getIdResidence());
        dto.setNomResidence(residence.getNomResidence());
        dto.setAdresse(residence.getAdresse());
        dto.setVille(residence.getVille());
        dto.setPays(residence.getPays());
        dto.setDescription(residence.getDescription());
        dto.setNbActuelLocataire(residence.getNbActuelLocataire());
        dto.setNbMaxLocataire(residence.getNbMaxLocataire());
        dto.setTypeLogement(residence.getTypeLogement());
        dto.setCreatedAt(residence.getCreatdAt());

        // Calcul du taux d'occupation
        if (residence.getNbMaxLocataire() > 0) {
            dto.setTauxOccupation((double) residence.getNbActuelLocataire() / residence.getNbMaxLocataire() * 100);
        } else {
            dto.setTauxOccupation(0.0);
        }

        if (residence.getResidenceImageList() != null) {
            dto.setImages(residence.getResidenceImageList().stream()
                    .map(residenceImageMapper::toDTO)
                    .collect(Collectors.toList()));
        }

        if (residence.getEquipementList() != null) {
            dto.setEquipements(residence.getEquipementList().stream()
                    .map(equipementMapper::toDTO)
                    .collect(Collectors.toList()));
        }

        return dto;
    }
}
