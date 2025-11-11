package oi.projet.springboot.ImmobilierApp.dto.output;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class NotificationOutputDTO {
    private Long id;
    private String expediteur;
    private String title;
    private String message;
    private String type;
    private Boolean lu;
    private LocalDateTime dateEnvoi;
    private LocalDateTime dateLecture;
    private Long userId;
}
