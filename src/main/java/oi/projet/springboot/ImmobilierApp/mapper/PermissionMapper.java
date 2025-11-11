package oi.projet.springboot.ImmobilierApp.mapper;

import oi.projet.springboot.ImmobilierApp.dto.input.PermissionInputDTO;
import oi.projet.springboot.ImmobilierApp.dto.output.PermissionOutputDTO;
import oi.projet.springboot.ImmobilierApp.models.Permission;
import org.springframework.stereotype.Component;

@Component
public class PermissionMapper {

    public Permission toEntity(PermissionInputDTO dto) {
        if (dto == null) return null;

        Permission permission = new Permission();
        permission.setName(dto.getName());
        permission.setResource(dto.getResource());
        permission.setDescription(dto.getDescription());

        return permission;
    }

    public PermissionOutputDTO toDTO(Permission permission) {
        if (permission == null) return null;

        PermissionOutputDTO dto = new PermissionOutputDTO();
        dto.setId(permission.getId());
        dto.setName(permission.getName());
        dto.setResource(permission.getResource());
        dto.setDescription(permission.getDescription());
        dto.setCreatedAt(permission.getCreatedAt());

        return dto;
    }
}
