package oi.projet.springboot.ImmobilierApp.controller;

import oi.projet.springboot.ImmobilierApp.dto.input.RoleInputDTO;
import oi.projet.springboot.ImmobilierApp.dto.output.RoleOutputDTO;
import oi.projet.springboot.ImmobilierApp.models.Role;
import oi.projet.springboot.ImmobilierApp.Services.RoleService;
import oi.projet.springboot.ImmobilierApp.mapper.RoleMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/roles")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", maxAge = 3600)
public class RoleController {

    private final RoleService roleService;
    private final RoleMapper roleMapper;

    @GetMapping
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN') AND hasAuthority('READ-ROLE')")
    public ResponseEntity<List<RoleOutputDTO>> getAllRoles() {
        List<RoleOutputDTO> roles = roleService.getAllRoles().stream()
                .map(roleMapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(roles);
    }

    @GetMapping("/active")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN') AND hasAuthority('READ-ROLE')")
    public ResponseEntity<List<RoleOutputDTO>> getActiveRoles() {
        List<RoleOutputDTO> roles = roleService.getActiveRoles().stream()
                .map(roleMapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(roles);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN') AND hasAuthority('READ-ROLE')")
    public ResponseEntity<?> getRoleById(@PathVariable Long id) {
        return roleService.getRoleById(id)
                .map(role -> ResponseEntity.ok(roleMapper.toDTO(role)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @PreAuthorize("hasRole('SUPER_ADMIN') AND hasAuthority('CREATE-ROLE')")
    public ResponseEntity<?> createRole(@Valid @RequestBody RoleInputDTO roleInputDTO) {
        try {
            Role role = roleMapper.toEntity(roleInputDTO);
            Role createdRole = roleService.createRole(role);

            // Assigner les permissions si fournies
            if (roleInputDTO.getPermissionIds() != null) {
                for (Long permissionId : roleInputDTO.getPermissionIds()) {
                    roleService.assignPermissionToRole(createdRole.getId(), permissionId);
                }
            }

            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(roleMapper.toDTO(createdRole));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/{roleId}/permissions/{permissionId}")
    @PreAuthorize("hasRole('SUPER_ADMIN') AND hasAuthority('ASSIGN-ROLE')")
    public ResponseEntity<?> assignPermission(@PathVariable Long roleId,
                                              @PathVariable Long permissionId) {
        try {
            roleService.assignPermissionToRole(roleId, permissionId);
            return ResponseEntity.ok("Permission assignée avec succès");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{roleId}/permissions/{permissionId}")
    @PreAuthorize("hasRole('SUPER_ADMIN') AND hasAuthority('UPDATE-ROLE')")
    public ResponseEntity<?> removePermission(@PathVariable Long roleId,
                                              @PathVariable Long permissionId) {
        try {
            roleService.removePermissionFromRole(roleId, permissionId);
            return ResponseEntity.ok("Permission retirée avec succès");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PatchMapping("/{id}/activate")
    @PreAuthorize("hasRole('SUPER_ADMIN') AND hasAuthority('UPDATE-ROLE')")
    public ResponseEntity<?> activateRole(@PathVariable Long id) {
        try {
            roleService.activateRole(id);
            return ResponseEntity.ok("Rôle activé avec succès");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PatchMapping("/{id}/deactivate")
    @PreAuthorize("hasRole('SUPER_ADMIN') AND hasAuthority('UPDATE-ROLE')")
    public ResponseEntity<?> deactivateRole(@PathVariable Long id) {
        try {
            roleService.deactivateRole(id);
            return ResponseEntity.ok("Rôle désactivé avec succès");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('SUPER_ADMIN') AND hasAuthority('DELETE-ROLE')")
    public ResponseEntity<?> deleteRole(@PathVariable Long id) {
        try {
            roleService.deleteRole(id);
            return ResponseEntity.ok("Rôle supprimé avec succès");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
