package oi.projet.springboot.ImmobilierApp.mapper;

import oi.projet.springboot.ImmobilierApp.dto.input.RoleInputDTO;
import oi.projet.springboot.ImmobilierApp.dto.output.RoleOutputDTO;
import oi.projet.springboot.ImmobilierApp.models.Role;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class RoleMapper {

    private final PermissionMapper permissionMapper;

    public RoleMapper(PermissionMapper permissionMapper) {
        this.permissionMapper = permissionMapper;
    }

    public Role toEntity(RoleInputDTO dto) {
        if (dto == null) return null;

        Role role = new Role();
        role.setName(dto.getName());
        role.setActive(dto.getActive() != null ? dto.getActive() : true);

        return role;
    }

    public RoleOutputDTO toDTO(Role role) {
        if (role == null) return null;

        RoleOutputDTO dto = new RoleOutputDTO();
        dto.setId(role.getId());
        dto.setName(role.getName());
        dto.setActive(role.getActive());
        dto.setCreatedAt(role.getCreatedAt());

        if (role.getPermissions() != null) {
            dto.setPermissions(role.getPermissions().stream()
                    .map(permissionMapper::toDTO)
                    .collect(Collectors.toSet()));
        }

        return dto;
    }
}
