package oi.projet.springboot.ImmobilierApp.mapper;

import oi.projet.springboot.ImmobilierApp.dto.input.NotificationInputDTO;
import oi.projet.springboot.ImmobilierApp.dto.output.NotificationOutputDTO;
import oi.projet.springboot.ImmobilierApp.models.Notification;
import org.springframework.stereotype.Component;

@Component
public class NotificationMapper {

    public Notification toEntity(NotificationInputDTO dto) {
        if (dto == null) return null;

        Notification notification = new Notification();
        notification.setExpediteur(dto.getExpediteur());
        notification.setTitle(dto.getTitle());
        notification.setMessage(dto.getMessage());
        notification.setType(dto.getType());
        notification.setLu(false);

        return notification;
    }

    public NotificationOutputDTO toDTO(Notification notification) {
        if (notification == null) return null;

        NotificationOutputDTO dto = new NotificationOutputDTO();
        dto.setId(notification.getId());
        dto.setExpediteur(notification.getExpediteur());
        dto.setTitle(notification.getTitle());
        dto.setMessage(notification.getMessage());
        dto.setType(notification.getType());
        dto.setLu(notification.getLu());
        dto.setDateEnvoi(notification.getDateEnvoi());
        dto.setDateLecture(notification.getDateLecture());

        if (notification.getUser() != null) {
            dto.setUserId(notification.getUser().getId());
        }

        return dto;
    }
}
