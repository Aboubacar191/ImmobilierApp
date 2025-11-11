package oi.projet.springboot.ImmobilierApp.dto.input;

import lombok.Data;
import javax.validation.constraints.NotBlank;

@Data
public class PermissionInputDTO {

    @NotBlank(message = "Le nom de la permission est obligatoire")
    private String name;

    @NotBlank(message = "La ressource est obligatoire")
    private String resource;

    private String description;
}
