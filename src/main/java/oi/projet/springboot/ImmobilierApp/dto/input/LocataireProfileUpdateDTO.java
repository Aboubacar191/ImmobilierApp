package oi.projet.springboot.ImmobilierApp.dto.input;

import lombok.Data;
import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.Pattern;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class LocataireProfileUpdateDTO {
    private String numeroLit;
    private LocalDate dateSortie;

    @DecimalMin(value = "0.0", inclusive = false)
    private BigDecimal loyerMensuel;

    @Pattern(regexp = "\\d{9,}", message = "Numéro de téléphone d'urgence invalide")
    private String contactUrgence;
}
