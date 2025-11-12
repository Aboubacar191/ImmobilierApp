package oi.projet.springboot.ImmobilierApp.controller;

import oi.projet.springboot.ImmobilierApp.dto.input.RapportInputDTO;
import oi.projet.springboot.ImmobilierApp.dto.output.RapportOutputDTO;
import oi.projet.springboot.ImmobilierApp.models.Rapport;
import oi.projet.springboot.ImmobilierApp.Services.RapportService;
import oi.projet.springboot.ImmobilierApp.mapper.RapportMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/rapports")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", maxAge = 3600)
public class RapportController {

    private final RapportService rapportService;
    private final RapportMapper rapportMapper;

    @GetMapping
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE', 'COMPTABLE')")
    public ResponseEntity<List<RapportOutputDTO>> getAllRapports() {
        List<RapportOutputDTO> rapports = rapportService.getAllRapports().stream()
                .map(rapportMapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(rapports);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE', 'COMPTABLE')")
    public ResponseEntity<?> getRapportById(@PathVariable Long id) {
        return rapportService.getRapportById(id)
                .map(rapport -> ResponseEntity.ok(rapportMapper.toDTO(rapport)))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/user/{userId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE', 'COMPTABLE')")
    public ResponseEntity<List<RapportOutputDTO>> getRapportsByUser(@PathVariable Long userId) {
        List<RapportOutputDTO> rapports = rapportService.getRapportsByUser(userId).stream()
                .map(rapportMapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(rapports);
    }

    @GetMapping("/residence/{residenceId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE', 'COMPTABLE')")
    public ResponseEntity<List<RapportOutputDTO>> getRapportsByResidence(@PathVariable Long residenceId) {
        List<RapportOutputDTO> rapports = rapportService.getRapportsByResidence(residenceId).stream()
                .map(rapportMapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(rapports);
    }

    @GetMapping("/type/{type}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE', 'COMPTABLE')")
    public ResponseEntity<List<RapportOutputDTO>> getRapportsByType(@PathVariable String type) {
        List<RapportOutputDTO> rapports = rapportService.getRapportsByType(type).stream()
                .map(rapportMapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(rapports);
    }

    @PostMapping("/financier")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'COMPTABLE')")
    public ResponseEntity<?> genererRapportFinancier(
            @RequestParam Long residenceId,
            @RequestParam Long userId,
            @RequestParam String periodeDebut,
            @RequestParam String periodeFin) {
        try {
            Rapport rapport = rapportService.genererRapportFinancier(
                    residenceId, userId, periodeDebut, periodeFin
            );
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(rapportMapper.toDTO(rapport));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/occupation")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE')")
    public ResponseEntity<?> genererRapportOccupation(
            @RequestParam Long residenceId,
            @RequestParam Long userId) {
        try {
            Rapport rapport = rapportService.genererRapportOccupation(residenceId, userId);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(rapportMapper.toDTO(rapport));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/maintenance")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE')")
    public ResponseEntity<?> genererRapportMaintenance(
            @RequestParam Long residenceId,
            @RequestParam Long userId,
            @RequestParam String periodeDebut,
            @RequestParam String periodeFin) {
        try {
            Rapport rapport = rapportService.genererRapportMaintenance(
                    residenceId, userId, periodeDebut, periodeFin
            );
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(rapportMapper.toDTO(rapport));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE', 'COMPTABLE')")
    public ResponseEntity<?> createRapport(@Valid @RequestBody RapportInputDTO rapportInputDTO) {
        try {
            Rapport rapport = rapportMapper.toEntity(rapportInputDTO);
            Rapport createdRapport = rapportService.createRapport(
                    rapportInputDTO.getUserId(),
                    rapportInputDTO.getResidenceId(),
                    rapport
            );
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(rapportMapper.toDTO(createdRapport));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    public ResponseEntity<?> deleteRapport(@PathVariable Long id) {
        try {
            rapportService.deleteRapport(id);
            return ResponseEntity.ok("Rapport supprimé avec succès");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
