package oi.projet.springboot.ImmobilierApp.dto.output;

import lombok.Data;
import oi.projet.springboot.ImmobilierApp.models.LocataireProfile;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class LocataireProfileOutputDTO {
    private Long id;
    private String numeroLit;
    private LocalDate dateEntree;
    private LocalDate dateSortie;
    private BigDecimal loyerMensuel;
    private LocataireProfile.StatutOccupation statutOccupation;
    private String contactUrgence;
    private LocalDateTime createdAt;
    private Long residenceId;
    private String residenceNom;
    private UserSimpleOutputDTO user;
}
