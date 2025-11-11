package oi.projet.springboot.ImmobilierApp.dto.input;

import lombok.Data;
import oi.projet.springboot.ImmobilierApp.models.Role;
import javax.validation.constraints.NotNull;
import java.util.Set;

@Data
public class RoleInputDTO {

    @NotNull(message = "Le nom du rôle est obligatoire")
    private Role.roleName name;

    private Boolean active;

    private Set<Long> permissionIds;
}
