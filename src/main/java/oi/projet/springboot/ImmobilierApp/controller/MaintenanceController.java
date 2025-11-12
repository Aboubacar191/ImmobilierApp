package oi.projet.springboot.ImmobilierApp.controller;

import oi.projet.springboot.ImmobilierApp.dto.input.MaintenanceInputDTO;
import oi.projet.springboot.ImmobilierApp.dto.input.MaintenanceUpdateDTO;
import oi.projet.springboot.ImmobilierApp.dto.input.MaintenancePhotoInputDTO;
import oi.projet.springboot.ImmobilierApp.dto.output.MaintenanceOutputDTO;
import oi.projet.springboot.ImmobilierApp.dto.output.MaintenancePhotoOutputDTO;
import oi.projet.springboot.ImmobilierApp.models.Maintenance;
import oi.projet.springboot.ImmobilierApp.models.MaintenancePhoto;
import oi.projet.springboot.ImmobilierApp.Services.MaintenanceService;
import oi.projet.springboot.ImmobilierApp.mapper.MaintenanceMapper;
import oi.projet.springboot.ImmobilierApp.mapper.MaintenancePhotoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/maintenances")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", maxAge = 3600)
public class MaintenanceController {

    private final MaintenanceService maintenanceService;
    private final MaintenanceMapper maintenanceMapper;
    private final MaintenancePhotoMapper maintenancePhotoMapper;

    @GetMapping
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE', 'TECHNICIEN') AND hasAuthority('READ-MAINTENANCE')")
    public ResponseEntity<List<MaintenanceOutputDTO>> getAllMaintenances() {
        List<MaintenanceOutputDTO> maintenances = maintenanceService.getAllMaintenances().stream()
                .map(maintenanceMapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(maintenances);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE', 'TECHNICIEN', 'LOCATAIRE') AND hasAuthority('READ-MAINTENANCE')")
    public ResponseEntity<?> getMaintenanceById(@PathVariable Long id) {
        return maintenanceService.getMaintenanceById(id)
                .map(maintenance -> ResponseEntity.ok(maintenanceMapper.toDTO(maintenance)))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/residence/{residenceId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE', 'TECHNICIEN') AND hasAuthority('READ-MAINTENANCE')")
    public ResponseEntity<List<MaintenanceOutputDTO>> getMaintenancesByResidence(
            @PathVariable Long residenceId) {
        List<MaintenanceOutputDTO> maintenances =
                maintenanceService.getMaintenancesByResidence(residenceId).stream()
                        .map(maintenanceMapper::toDTO)
                        .collect(Collectors.toList());
        return ResponseEntity.ok(maintenances);
    }

    @GetMapping("/statut/{statut}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE', 'TECHNICIEN') AND hasAuthority('READ-MAINTENANCE')")
    public ResponseEntity<List<MaintenanceOutputDTO>> getMaintenancesByStatut(@PathVariable String statut) {
        try {
            Maintenance.Statut statutEnum = Maintenance.Statut.valueOf(statut);
            List<MaintenanceOutputDTO> maintenances =
                    maintenanceService.getMaintenancesByStatut(statutEnum).stream()
                            .map(maintenanceMapper::toDTO)
                            .collect(Collectors.toList());
            return ResponseEntity.ok(maintenances);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/priorite/{priorite}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE', 'TECHNICIEN') AND hasAuthority('READ-MAINTENANCE')")
    public ResponseEntity<List<MaintenanceOutputDTO>> getMaintenancesByPriorite(
            @PathVariable String priorite) {
        try {
            Maintenance.Priorite prioriteEnum = Maintenance.Priorite.valueOf(priorite);
            List<MaintenanceOutputDTO> maintenances =
                    maintenanceService.getMaintenancesByPriorite(prioriteEnum).stream()
                            .map(maintenanceMapper::toDTO)
                            .collect(Collectors.toList());
            return ResponseEntity.ok(maintenances);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/technicien/{technicienId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE', 'TECHNICIEN') AND hasAuthority('READ-MAINTENANCE')")
    public ResponseEntity<List<MaintenanceOutputDTO>> getMaintenancesByTechnicien(
            @PathVariable Long technicienId) {
        List<MaintenanceOutputDTO> maintenances =
                maintenanceService.getMaintenancesByTechnicien(technicienId).stream()
                        .map(maintenanceMapper::toDTO)
                        .collect(Collectors.toList());
        return ResponseEntity.ok(maintenances);
    }

    @GetMapping("/urgentes")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE', 'TECHNICIEN') AND hasAuthority('READ-MAINTENANCE')")
    public ResponseEntity<List<MaintenanceOutputDTO>> getMaintenancesUrgentes() {
        List<MaintenanceOutputDTO> maintenances =
                maintenanceService.getMaintenancesUrgentes().stream()
                        .map(maintenanceMapper::toDTO)
                        .collect(Collectors.toList());
        return ResponseEntity.ok(maintenances);
    }

    @GetMapping("/en-cours")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE', 'TECHNICIEN') AND hasAuthority('READ-MAINTENANCE')")
    public ResponseEntity<List<MaintenanceOutputDTO>> getMaintenancesEnCours() {
        List<MaintenanceOutputDTO> maintenances =
                maintenanceService.getMaintenancesEnCours().stream()
                        .map(maintenanceMapper::toDTO)
                        .collect(Collectors.toList());
        return ResponseEntity.ok(maintenances);
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE', 'LOCATAIRE') AND hasAuthority('CREATE-MAINTENANCE')")
    public ResponseEntity<?> creerMaintenance(@Valid @RequestBody MaintenanceInputDTO maintenanceInputDTO) {
        try {
            Maintenance maintenance = maintenanceMapper.toEntity(maintenanceInputDTO);
            Maintenance createdMaintenance = maintenanceService.creerMaintenance(
                    maintenanceInputDTO.getResidenceId(),
                    maintenanceInputDTO.getLocataireId(),
                    maintenance
            );
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(maintenanceMapper.toDTO(createdMaintenance));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE') AND hasAuthority('UPDATE-MAINTENANCE')")
    public ResponseEntity<?> updateMaintenance(@PathVariable Long id,
                                               @Valid @RequestBody MaintenanceUpdateDTO maintenanceUpdateDTO) {
        try {
            Maintenance maintenance = maintenanceService.getMaintenanceById(id)
                    .orElseThrow(() -> new RuntimeException("Maintenance non trouvée"));

            maintenanceMapper.updateEntityFromDTO(maintenanceUpdateDTO, maintenance);
            Maintenance updatedMaintenance = maintenanceService.updateMaintenance(id, maintenance);

            return ResponseEntity.ok(maintenanceMapper.toDTO(updatedMaintenance));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PatchMapping("/{id}/assigner-technicien")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE') AND hasAuthority('ASSIGN-MAINTENANCE')")
    public ResponseEntity<?> assignerTechnicien(@PathVariable Long id,
                                                @RequestParam Long technicienId) {
        try {
            Maintenance maintenance = maintenanceService.assignerTechnicien(id, technicienId);
            return ResponseEntity.ok(maintenanceMapper.toDTO(maintenance));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PatchMapping("/{id}/statut")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE', 'TECHNICIEN') AND hasAuthority('UPDATE-MAINTENANCE')")
    public ResponseEntity<?> updateStatut(@PathVariable Long id,
                                          @RequestParam Maintenance.Statut statut) {
        try {
            Maintenance maintenance = maintenanceService.updateStatut(id, statut);
            return ResponseEntity.ok(maintenanceMapper.toDTO(maintenance));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/{id}/photos")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE', 'TECHNICIEN') AND hasAuthority('CREATE-MAINTENANCE')")
    public ResponseEntity<?> ajouterPhoto(@PathVariable Long id,
                                          @Valid @RequestBody MaintenancePhotoInputDTO photoInputDTO) {
        try {
            MaintenancePhoto photo = maintenanceService.ajouterPhoto(
                    id,
                    photoInputDTO.getUrlPhoto(),
                    photoInputDTO.getTypePhoto()
            );
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(maintenancePhotoMapper.toDTO(photo));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/photos/{photoId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE') AND hasAuthority('UPDATE-MAINTENANCE')")
    public ResponseEntity<?> supprimerPhoto(@PathVariable Long photoId) {
        try {
            maintenanceService.supprimerPhoto(photoId);
            return ResponseEntity.ok("Photo supprimée avec succès");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN') AND hasAuthority('DELETE-MAINTENANCE')")
    public ResponseEntity<?> deleteMaintenance(@PathVariable Long id) {
        try {
            maintenanceService.deleteMaintenance(id);
            return ResponseEntity.ok("Maintenance supprimée avec succès");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
