package oi.projet.springboot.ImmobilierApp.controller;

import oi.projet.springboot.ImmobilierApp.dto.input.EquipementInputDTO;
import oi.projet.springboot.ImmobilierApp.dto.input.EquipementUpdateDTO;
import oi.projet.springboot.ImmobilierApp.dto.output.EquipementOutputDTO;
import oi.projet.springboot.ImmobilierApp.models.Equipement;
import oi.projet.springboot.ImmobilierApp.Services.EquipementService;
import oi.projet.springboot.ImmobilierApp.mapper.EquipementMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/equipements")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", maxAge = 3600)
public class EquipementController {

    private final EquipementService equipementService;
    private final EquipementMapper equipementMapper;

    @GetMapping
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE')")
    public ResponseEntity<List<EquipementOutputDTO>> getAllEquipements() {
        List<EquipementOutputDTO> equipements = equipementService.getAllEquipements().stream()
                .map(equipementMapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(equipements);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE')")
    public ResponseEntity<?> getEquipementById(@PathVariable Long id) {
        return equipementService.getEquipementById(id)
                .map(equipement -> ResponseEntity.ok(equipementMapper.toDTO(equipement)))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/residence/{residenceId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE', 'LOCATAIRE')")
    public ResponseEntity<List<EquipementOutputDTO>> getEquipementsByResidence(
            @PathVariable Long residenceId) {
        List<EquipementOutputDTO> equipements =
                equipementService.getEquipementsByResidence(residenceId).stream()
                        .map(equipementMapper::toDTO)
                        .collect(Collectors.toList());
        return ResponseEntity.ok(equipements);
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE')")
    public ResponseEntity<?> createEquipement(@Valid @RequestBody EquipementInputDTO equipementInputDTO) {
        try {
            Equipement equipement = equipementMapper.toEntity(equipementInputDTO);
            Equipement createdEquipement = equipementService.createEquipement(
                    equipementInputDTO.getResidenceId(),
                    equipement
            );
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(equipementMapper.toDTO(createdEquipement));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE')")
    public ResponseEntity<?> updateEquipement(@PathVariable Long id,
                                              @Valid @RequestBody EquipementUpdateDTO equipementUpdateDTO) {
        try {
            Equipement equipement = equipementService.getEquipementById(id)
                    .orElseThrow(() -> new RuntimeException("Équipement non trouvé"));

            equipementMapper.updateEntityFromDTO(equipementUpdateDTO, equipement);
            Equipement updatedEquipement = equipementService.updateEquipement(id, equipement);

            return ResponseEntity.ok(equipementMapper.toDTO(updatedEquipement));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    public ResponseEntity<?> deleteEquipement(@PathVariable Long id) {
        try {
            equipementService.deleteEquipement(id);
            return ResponseEntity.ok("Équipement supprimé avec succès");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
