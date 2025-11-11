package oi.projet.springboot.ImmobilierApp.Services;

import oi.projet.springboot.ImmobilierApp.models.Role;
import oi.projet.springboot.ImmobilierApp.models.Permission;
import oi.projet.springboot.ImmobilierApp.repository.RoleRepository;
import oi.projet.springboot.ImmobilierApp.repository.PermissionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
@RequiredArgsConstructor
@Transactional
public class RoleService {
    @Autowired
    private final RoleRepository roleRepository;
    @Autowired
    private final PermissionRepository permissionRepository;

    public List<Role> getAllRoles() {
        return roleRepository.findAll();
    }

    public Optional<Role> getRoleById(Long id) {
        return roleRepository.findById(id);
    }

    public Optional<Role> getRoleByName(Role.roleName name) {
        return roleRepository.findByName(name);
    }

    public List<Role> getActiveRoles() {
        return roleRepository.findByActiveTrue();
    }

    public Role createRole(Role role) {
        if (roleRepository.existsByName(role.getName())) {
            throw new RuntimeException("Le rôle existe déjà : " + role.getName());
        }
        role.setCreatedAt(LocalDateTime.now());
        role.setActive(true);
        return roleRepository.save(role);
    }

    public void assignPermissionToRole(Long roleId, Long permissionId) {
        Role role = roleRepository.findById(roleId)
                .orElseThrow(() -> new RuntimeException("Rôle introuvable"));
        Permission permission = permissionRepository.findById(permissionId)
                .orElseThrow(() -> new RuntimeException("Permission introuvable"));

        role.getPermissions().add(permission);
        roleRepository.save(role);
    }

    public void removePermissionFromRole(Long roleId, Long permissionId) {
        Role role = roleRepository.findById(roleId)
                .orElseThrow(() -> new RuntimeException("Rôle introuvable"));
        Permission permission = permissionRepository.findById(permissionId)
                .orElseThrow(() -> new RuntimeException("Permission introuvable"));

        role.getPermissions().remove(permission);
        roleRepository.save(role);
    }

    public Set<Permission> getRolePermissions(Long roleId) {
        Role role = roleRepository.findById(roleId)
                .orElseThrow(() -> new RuntimeException("Rôle introuvable"));
        return role.getPermissions();
    }

    public void activateRole(Long id) {
        Role role = roleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Rôle introuvable"));
        role.setActive(true);
        roleRepository.save(role);
    }

    public void deactivateRole(Long id) {
        Role role = roleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Rôle introuvable"));
        role.setActive(false);
        roleRepository.save(role);
    }

    public void deleteRole(Long id) {
        if (!roleRepository.existsById(id)) {
            throw new RuntimeException("Rôle introuvable avec l'ID : " + id);
        }
        roleRepository.deleteById(id);
    }
}
