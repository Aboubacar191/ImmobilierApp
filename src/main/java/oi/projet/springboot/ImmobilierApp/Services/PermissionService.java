package oi.projet.springboot.ImmobilierApp.Services;

import oi.projet.springboot.ImmobilierApp.models.Permission;
import oi.projet.springboot.ImmobilierApp.repository.PermissionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class PermissionService {
    @Autowired
    private final PermissionRepository permissionRepository;

    public List<Permission> getAllPermissions() {
        return permissionRepository.findAll();
    }

    public Optional<Permission> getPermissionById(Long id) {
        return permissionRepository.findById(id);
    }

    public Optional<Permission> getPermissionByName(String name) {
        return permissionRepository.findByName(name);
    }

    public List<Permission> getPermissionsByResource(String resource) {
        return permissionRepository.findByResource(resource);
    }

    public Permission createPermission(Permission permission) {
        if (permissionRepository.existsByNameAndResource(permission.getName(), permission.getResource())) {
            throw new RuntimeException("Permission déjà existante : " + permission.getName() + " sur " + permission.getResource());
        }
        permission.setCreatedAt(LocalDateTime.now());
        return permissionRepository.save(permission);
    }

    public Permission updatePermission(Long id, Permission permissionDetails) {
        Permission permission = permissionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Permission introuvable"));

        permission.setName(permissionDetails.getName());
        permission.setResource(permissionDetails.getResource());
        permission.setDescription(permissionDetails.getDescription());

        return permissionRepository.save(permission);
    }

    public void deletePermission(Long id) {
        if (!permissionRepository.existsById(id)) {
            throw new RuntimeException("Permission introuvable avec l'ID : " + id);
        }
        permissionRepository.deleteById(id);
    }
}
