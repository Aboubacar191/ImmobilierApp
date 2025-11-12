package oi.projet.springboot.ImmobilierApp.Services;

import oi.projet.springboot.ImmobilierApp.models.Permission;
import oi.projet.springboot.ImmobilierApp.models.User;
import oi.projet.springboot.ImmobilierApp.models.Role;
import oi.projet.springboot.ImmobilierApp.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        // 1. Charger l'utilisateur depuis la BD
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Utilisateur non trouvé"));

        // 2. Vérifier si actif
        if (!user.getActive()) {
            throw new RuntimeException("Compte désactivé");
        }

        // 3. Construire les authorities (rôles + permissions)
        Collection<GrantedAuthority> authorities = getAuthorities(user.getRoles());

        // 4. Retourner UserDetails Spring Security
        return new org.springframework.security.core.userdetails.User(
                user.getEmail(),
                user.getPassword(),
                user.getActive(),
                true, // accountNonExpired
                true, // credentialsNonExpired
                true, // accountNonLocked
                authorities
        );
    }

    /**
     * Convertit les Roles et leurs Permissions en GrantedAuthority
     *
     * Exemple pour GESTIONNAIRE:
     * Input: Set<Role> contenant [GESTIONNAIRE]
     * Output: Set<GrantedAuthority> contenant:
     *   - ROLE_GESTIONNAIRE
     *   - READ-RESIDENCE
     *   - UPDATE-RESIDENCE
     *   - CREATE-PAIEMENT
     *   - etc.
     */
    private Collection<GrantedAuthority> getAuthorities(Set<Role> roles) {
        Set<GrantedAuthority> authorities = new HashSet<>();

        for (Role role : roles) {
            // Ajouter le rôle lui-même (préfixé par ROLE_)
            authorities.add(new SimpleGrantedAuthority("ROLE_" + role.getName().name()));

            // Ajouter toutes les permissions du rôle
            for (Permission permission : role.getPermissions()) {
                String authority = permission.getName()+"-"+permission.getResource(); // Ex: "CREATE-RESIDENCE"
                authorities.add(new SimpleGrantedAuthority(authority));
            }
        }

        return authorities;
    }

    public User loadUserEntityByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Utilisateur non trouvé avec l'email : " + email));
    }
}
