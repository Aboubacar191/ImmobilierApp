package oi.projet.springboot.ImmobilierApp.controller;

import oi.projet.springboot.ImmobilierApp.dto.input.PermissionInputDTO;
import oi.projet.springboot.ImmobilierApp.dto.output.PermissionOutputDTO;
import oi.projet.springboot.ImmobilierApp.models.Permission;
import oi.projet.springboot.ImmobilierApp.Services.PermissionService;
import oi.projet.springboot.ImmobilierApp.mapper.PermissionMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/permissions")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", maxAge = 3600)
public class PermissionController {

    private final PermissionService permissionService;
    private final PermissionMapper permissionMapper;

    @GetMapping
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public ResponseEntity<List<PermissionOutputDTO>> getAllPermissions() {
        List<PermissionOutputDTO> permissions = permissionService.getAllPermissions().stream()
                .map(permissionMapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(permissions);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public ResponseEntity<?> getPermissionById(@PathVariable Long id) {
        return permissionService.getPermissionById(id)
                .map(permission -> ResponseEntity.ok(permissionMapper.toDTO(permission)))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/resource/{resource}")
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public ResponseEntity<List<PermissionOutputDTO>> getPermissionsByResource(@PathVariable String resource) {
        List<PermissionOutputDTO> permissions =
                permissionService.getPermissionsByResource(resource).stream()
                        .map(permissionMapper::toDTO)
                        .collect(Collectors.toList());
        return ResponseEntity.ok(permissions);
    }

    @PostMapping
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public ResponseEntity<?> createPermission(@Valid @RequestBody PermissionInputDTO permissionInputDTO) {
        try {
            Permission permission = permissionMapper.toEntity(permissionInputDTO);
            Permission createdPermission = permissionService.createPermission(permission);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(permissionMapper.toDTO(createdPermission));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public ResponseEntity<?> updatePermission(@PathVariable Long id,
                                              @Valid @RequestBody PermissionInputDTO permissionInputDTO) {
        try {
            Permission permissionDetails = permissionMapper.toEntity(permissionInputDTO);
            Permission updatedPermission = permissionService.updatePermission(id, permissionDetails);
            return ResponseEntity.ok(permissionMapper.toDTO(updatedPermission));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public ResponseEntity<?> deletePermission(@PathVariable Long id) {
        try {
            permissionService.deletePermission(id);
            return ResponseEntity.ok("Permission supprimée avec succès");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
