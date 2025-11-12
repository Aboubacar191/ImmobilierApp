package oi.projet.springboot.ImmobilierApp.controller;

import oi.projet.springboot.ImmobilierApp.dto.input.LocataireProfileInputDTO;
import oi.projet.springboot.ImmobilierApp.dto.input.LocataireProfileUpdateDTO;
import oi.projet.springboot.ImmobilierApp.dto.output.LocataireProfileOutputDTO;
import oi.projet.springboot.ImmobilierApp.models.LocataireProfile;
import oi.projet.springboot.ImmobilierApp.Services.LocataireProfileService;
import oi.projet.springboot.ImmobilierApp.mapper.LocataireProfileMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/locataires")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", maxAge = 3600)
public class LocataireProfileController {

    private final LocataireProfileService locataireProfileService;
    private final LocataireProfileMapper locataireProfileMapper;

    @GetMapping
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE', 'COMPTABLE') AND hasAuthority('READ-LOCATAIRE')")
    public ResponseEntity<List<LocataireProfileOutputDTO>> getAllLocataires() {
        List<LocataireProfileOutputDTO> locataires = locataireProfileService.getAllLocataires().stream()
                .map(locataireProfileMapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(locataires);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE', 'COMPTABLE', 'LOCATAIRE') AND hasAuthority('READ-LOCATAIRE')")
    public ResponseEntity<?> getLocataireById(@PathVariable Long id) {
        return locataireProfileService.getLocataireById(id)
                .map(locataire -> ResponseEntity.ok(locataireProfileMapper.toDTO(locataire)))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/user/{userId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE', 'LOCATAIRE') AND hasAuthority('READ-LOCATAIRE')")
    public ResponseEntity<?> getLocataireByUserId(@PathVariable Long userId) {
        return locataireProfileService.getLocataireByUserId(userId)
                .map(locataire -> ResponseEntity.ok(locataireProfileMapper.toDTO(locataire)))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/residence/{residenceId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE', 'COMPTABLE') AND hasAuthority('READ-LOCATAIRE')")
    public ResponseEntity<List<LocataireProfileOutputDTO>> getLocatairesByResidence(
            @PathVariable Long residenceId) {
        List<LocataireProfileOutputDTO> locataires =
                locataireProfileService.getLocatairesByResidence(residenceId).stream()
                        .map(locataireProfileMapper::toDTO)
                        .collect(Collectors.toList());
        return ResponseEntity.ok(locataires);
    }

    @GetMapping("/actifs")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE', 'COMPTABLE') AND hasAuthority('READ-LOCATAIRE')")
    public ResponseEntity<List<LocataireProfileOutputDTO>> getLocatairesActifs() {
        List<LocataireProfileOutputDTO> locataires =
                locataireProfileService.getLocatairesActifs().stream()
                        .map(locataireProfileMapper::toDTO)
                        .collect(Collectors.toList());
        return ResponseEntity.ok(locataires);
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE') AND hasAuthority('CREATE-LOCATAIRE')")
    public ResponseEntity<?> createLocataireProfile(
            @Valid @RequestBody LocataireProfileInputDTO profileInputDTO) {
        try {
            LocataireProfile profile = locataireProfileMapper.toEntity(profileInputDTO);
            LocataireProfile createdProfile = locataireProfileService.createLocataireProfile(
                    profileInputDTO.getUserId(),
                    profileInputDTO.getResidenceId(),
                    profile
            );
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(locataireProfileMapper.toDTO(createdProfile));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE') AND hasAuthority('UPDATE-LOCATAIRE')")
    public ResponseEntity<?> updateLocataireProfile(@PathVariable Long id,
                                                    @Valid @RequestBody LocataireProfileUpdateDTO profileUpdateDTO) {
        try {
            LocataireProfile profile = locataireProfileService.getLocataireById(id)
                    .orElseThrow(() -> new RuntimeException("Profil locataire non trouvé"));

            locataireProfileMapper.updateEntityFromDTO(profileUpdateDTO, profile);
            LocataireProfile updatedProfile = locataireProfileService.updateLocataireProfile(id, profile);

            return ResponseEntity.ok(locataireProfileMapper.toDTO(updatedProfile));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PatchMapping("/{id}/statut/{statut}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE') AND hasAuthority('UPDATE-LOCATAIRE')")
    public ResponseEntity<?> changerStatut(@PathVariable Long id,
                                           @PathVariable String statut) {
        try {
            LocataireProfile.StatutOccupation nouveauStatut =
                    LocataireProfile.StatutOccupation.valueOf(statut);
            locataireProfileService.changerStatut(id, nouveauStatut);
            return ResponseEntity.ok("Statut modifié avec succès");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body("Statut invalide");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PatchMapping("/{id}/resilier")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE') AND hasAuthority('UPDATE-LOCATAIRE')")
    public ResponseEntity<?> resilierContrat(@PathVariable Long id) {
        try {
            locataireProfileService.resilierContrat(id);
            return ResponseEntity.ok("Contrat résilié avec succès");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PatchMapping("/{id}/suspendre")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE') AND hasAuthority('UPDATE-LOCATAIRE')")
    public ResponseEntity<?> suspendreLocataire(@PathVariable Long id) {
        try {
            locataireProfileService.suspendreLocataire(id);
            return ResponseEntity.ok("Locataire suspendu avec succès");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('SUPER_ADMIN') AND hasAuthority('DELETE-LOCATAIRE')")
    public ResponseEntity<?> deleteLocataireProfile(@PathVariable Long id) {
        try {
            locataireProfileService.deleteLocataireProfile(id);
            return ResponseEntity.ok("Profil locataire supprimé avec succès");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
