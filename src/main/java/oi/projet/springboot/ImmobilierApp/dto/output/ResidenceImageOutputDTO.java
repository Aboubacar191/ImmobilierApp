package oi.projet.springboot.ImmobilierApp.dto.output;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ResidenceImageOutputDTO {
    private Integer id;
    private String imageUrl;
    private String typeImage;
    private String description;
    private LocalDateTime uploadDate;
}
