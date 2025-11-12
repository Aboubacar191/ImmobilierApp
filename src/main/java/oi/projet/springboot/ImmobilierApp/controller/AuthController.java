package oi.projet.springboot.ImmobilierApp.controller;

import oi.projet.springboot.ImmobilierApp.dto.input.LoginRequestDTO;
import oi.projet.springboot.ImmobilierApp.dto.input.UserInputDTO;
import oi.projet.springboot.ImmobilierApp.dto.input.ChangePasswordDTO;
import oi.projet.springboot.ImmobilierApp.dto.output.LoginResponseDTO;
import oi.projet.springboot.ImmobilierApp.dto.output.UserOutputDTO;
import oi.projet.springboot.ImmobilierApp.models.User;
import oi.projet.springboot.ImmobilierApp.models.Role;
import oi.projet.springboot.ImmobilierApp.Services.UserService;
import oi.projet.springboot.ImmobilierApp.Services.UserDetailsServiceImpl;
import oi.projet.springboot.ImmobilierApp.configuration.JwtUtils;
import oi.projet.springboot.ImmobilierApp.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", maxAge = 3600)
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final UserService userService;
    private final UserDetailsServiceImpl userDetailsService;
    private final JwtUtils jwtUtils;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequestDTO loginRequest) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginRequest.getEmail(),
                            loginRequest.getPassword()
                    )
            );

            SecurityContextHolder.getContext().setAuthentication(authentication);

            User user = userDetailsService.loadUserEntityByEmail(loginRequest.getEmail());

            // Récupérer les rôles ET les permissions
            Set<String> rolesAndPermissions = new HashSet<>();

            // Ajouter les rôles avec préfixe ROLE_
            user.getRoles().forEach(role -> {
                rolesAndPermissions.add("ROLE_" + role.getName().name());

                // Ajouter toutes les permissions du rôle
                role.getPermissions().forEach(permission -> {
                    rolesAndPermissions.add(permission.getName()+"-"+permission.getResource());
                });
            });

            // Générer le token avec le premier rôle
            String firstRole = user.getRoles().stream()
                    .findFirst()
                    .map(role -> role.getName().name())
                    .orElse("USER");

            String token = jwtUtils.generateToken(
                    user.getEmail(),
                    user.getId(),
                    firstRole
            );

            LoginResponseDTO response = new LoginResponseDTO(
                    token,
                    user.getId(),
                    user.getEmail(),
                    user.getNom(),
                    user.getPrenom(),
                    rolesAndPermissions
            );

            return ResponseEntity.ok(response);

        } catch (BadCredentialsException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Email ou mot de passe incorrect");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erreur lors de la connexion: " + e.getMessage());
        }
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody UserInputDTO userInputDTO) {
        try {
            // Vérifier si l'email existe déjà
            if (userService.getUserByEmail(userInputDTO.getEmail()).isPresent()) {
                return ResponseEntity.badRequest().body("Cet email est déjà utilisé");
            }

            // Créer l'utilisateur
            User user = userMapper.toEntity(userInputDTO);
            User createdUser = userService.createUser(user);

            UserOutputDTO outputDTO = userMapper.toDTO(createdUser);
            return ResponseEntity.status(HttpStatus.CREATED).body(outputDTO);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erreur lors de l'inscription: " + e.getMessage());
        }
    }

    @PostMapping("/change-password")
    public ResponseEntity<?> changePassword(@Valid @RequestBody ChangePasswordDTO changePasswordDTO) {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String email = authentication.getName();

            User user = userDetailsService.loadUserEntityByEmail(email);

            // Vérifier l'ancien mot de passe
            if (!passwordEncoder.matches(changePasswordDTO.getOldPassword(), user.getPassword())) {
                return ResponseEntity.badRequest().body("Ancien mot de passe incorrect");
            }

            // Mettre à jour le mot de passe
            user.setPassword(passwordEncoder.encode(changePasswordDTO.getNewPassword()));
            userService.updateUser(user.getId(), user);

            return ResponseEntity.ok("Mot de passe changé avec succès");

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erreur lors du changement de mot de passe: " + e.getMessage());
        }
    }

    @GetMapping("/me")
    public ResponseEntity<?> getCurrentUser() {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String email = authentication.getName();

            User user = userDetailsService.loadUserEntityByEmail(email);
            UserOutputDTO outputDTO = userMapper.toDTO(user);

            return ResponseEntity.ok(outputDTO);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Utilisateur non trouvé");
        }
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout() {
        SecurityContextHolder.clearContext();
        return ResponseEntity.ok("Déconnexion réussie");
    }
}
