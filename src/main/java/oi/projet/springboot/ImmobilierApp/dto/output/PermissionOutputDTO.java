package oi.projet.springboot.ImmobilierApp.dto.output;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class PermissionOutputDTO {
    private Long id;
    private String name;
    private String resource;
    private String description;
    private LocalDateTime createdAt;
}
