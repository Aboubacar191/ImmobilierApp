package oi.projet.springboot.ImmobilierApp.dto.output;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class MaintenancePhotoOutputDTO {
    private Integer id;
    private String urlPhoto;
    private String typePhoto;
    private LocalDateTime uploadDate;
}
