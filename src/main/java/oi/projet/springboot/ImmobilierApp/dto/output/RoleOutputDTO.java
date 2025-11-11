package oi.projet.springboot.ImmobilierApp.dto.output;

import lombok.Data;
import oi.projet.springboot.ImmobilierApp.models.Role;
import java.time.LocalDateTime;
import java.util.Set;

@Data
public class RoleOutputDTO {
    private Long id;
    private Role.roleName name;
    private Boolean active;
    private LocalDateTime createdAt;
    private Set<PermissionOutputDTO> permissions;
}
