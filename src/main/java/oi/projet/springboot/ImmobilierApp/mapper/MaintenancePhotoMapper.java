package oi.projet.springboot.ImmobilierApp.mapper;

import oi.projet.springboot.ImmobilierApp.dto.input.MaintenancePhotoInputDTO;
import oi.projet.springboot.ImmobilierApp.dto.output.MaintenancePhotoOutputDTO;
import oi.projet.springboot.ImmobilierApp.models.MaintenancePhoto;
import org.springframework.stereotype.Component;

@Component
public class MaintenancePhotoMapper {

    public MaintenancePhoto toEntity(MaintenancePhotoInputDTO dto) {
        if (dto == null) return null;

        MaintenancePhoto photo = new MaintenancePhoto();
        photo.setUrlPhoto(dto.getUrlPhoto());
        photo.setTypePhoto(dto.getTypePhoto());

        return photo;
    }

    public MaintenancePhotoOutputDTO toDTO(MaintenancePhoto photo) {
        if (photo == null) return null;

        MaintenancePhotoOutputDTO dto = new MaintenancePhotoOutputDTO();
        dto.setId(photo.getId());
        dto.setUrlPhoto(photo.getUrlPhoto());
        dto.setTypePhoto(photo.getTypePhoto());
        dto.setUploadDate(photo.getUploadDate());

        return dto;
    }
}
