package oi.projet.springboot.ImmobilierApp.mapper;

import oi.projet.springboot.ImmobilierApp.dto.input.ResidenceImageInputDTO;
import oi.projet.springboot.ImmobilierApp.dto.output.ResidenceImageOutputDTO;
import oi.projet.springboot.ImmobilierApp.models.ResidenceImage;
import org.springframework.stereotype.Component;

@Component
public class ResidenceImageMapper {

    public ResidenceImage toEntity(ResidenceImageInputDTO dto) {
        if (dto == null) return null;

        ResidenceImage image = new ResidenceImage();
        image.setImageUrl(dto.getImageUrl());
        image.setTypeImage(dto.getTypeImage());
        image.setDescription(dto.getDescription());

        return image;
    }

    public ResidenceImageOutputDTO toDTO(ResidenceImage image) {
        if (image == null) return null;

        ResidenceImageOutputDTO dto = new ResidenceImageOutputDTO();
        dto.setId(image.getId());
        dto.setImageUrl(image.getImageUrl());
        dto.setTypeImage(image.getTypeImage());
        dto.setDescription(image.getDescription());
        dto.setUploadDate(image.getUploadDate());

        return dto;
    }
}
