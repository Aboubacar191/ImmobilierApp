package oi.projet.springboot.ImmobilierApp.controller;

import oi.projet.springboot.ImmobilierApp.dto.input.ResidenceInputDTO;
import oi.projet.springboot.ImmobilierApp.dto.input.ResidenceUpdateDTO;
import oi.projet.springboot.ImmobilierApp.dto.input.ResidenceImageInputDTO;
import oi.projet.springboot.ImmobilierApp.dto.output.ResidenceOutputDTO;
import oi.projet.springboot.ImmobilierApp.dto.output.ResidenceImageOutputDTO;
import oi.projet.springboot.ImmobilierApp.models.Residence;
import oi.projet.springboot.ImmobilierApp.models.ResidenceImage;
import oi.projet.springboot.ImmobilierApp.Services.ResidenceService;
import oi.projet.springboot.ImmobilierApp.mapper.ResidenceMapper;
import oi.projet.springboot.ImmobilierApp.mapper.ResidenceImageMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/residences")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", maxAge = 3600)
public class ResidenceController {

    private final ResidenceService residenceService;
    private final ResidenceMapper residenceMapper;
    private final ResidenceImageMapper residenceImageMapper;

    @GetMapping
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE', 'COMPTABLE') AND hasAuthority('READ-RESIDENCE')")
    public ResponseEntity<List<ResidenceOutputDTO>> getAllResidences() {
        List<ResidenceOutputDTO> residences = residenceService.getAllResidences().stream()
                .map(residenceMapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(residences);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE', 'COMPTABLE', 'LOCATAIRE') AND hasAuthority('READ-RESIDENCE')")
    public ResponseEntity<?> getResidenceById(@PathVariable Long id) {
        return residenceService.getResidenceById(id)
                .map(residence -> ResponseEntity.ok(residenceMapper.toDTO(residence)))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/ville/{ville}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE') AND hasAuthority('READ-RESIDENCE')")
    public ResponseEntity<List<ResidenceOutputDTO>> getResidencesByVille(@PathVariable String ville) {
        List<ResidenceOutputDTO> residences = residenceService.getResidencesByVille(ville).stream()
                .map(residenceMapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(residences);
    }

    @GetMapping("/disponibles")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE') AND hasAuthority('READ-RESIDENCE')")
    public ResponseEntity<List<ResidenceOutputDTO>> getResidencesDisponibles() {
        List<ResidenceOutputDTO> residences = residenceService.getResidencesNonCompletes().stream()
                .map(residenceMapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(residences);
    }

    @GetMapping("/{id}/taux-occupation")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE', 'COMPTABLE') AND hasAuthority('READ-RESIDENCE')")
    public ResponseEntity<Double> getTauxOccupation(@PathVariable Long id) {
        try {
            double taux = residenceService.getTauxOccupation(id);
            return ResponseEntity.ok(taux);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN') AND hasAuthority('CREATE-RESIDENCE')")
    public ResponseEntity<?> createResidence(@Valid @RequestBody ResidenceInputDTO residenceInputDTO) {
        try {
            Residence residence = residenceMapper.toEntity(residenceInputDTO);
            Residence createdResidence = residenceService.createResidence(residence);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(residenceMapper.toDTO(createdResidence));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE') AND hasAuthority('UPDATE-RESIDENCE')")
    public ResponseEntity<?> updateResidence(@PathVariable Long id,
                                             @Valid @RequestBody ResidenceUpdateDTO residenceUpdateDTO) {
        try {
            Residence residence = residenceService.getResidenceById(id)
                    .orElseThrow(() -> new RuntimeException("Résidence non trouvée"));

            residenceMapper.updateEntityFromDTO(residenceUpdateDTO, residence);
            Residence updatedResidence = residenceService.updateResidence(id, residence);

            return ResponseEntity.ok(residenceMapper.toDTO(updatedResidence));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/{id}/images")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE') AND hasAuthority('UPDATE-RESIDENCE')")
    public ResponseEntity<?> addImage(@PathVariable Long id,
                                      @Valid @RequestBody ResidenceImageInputDTO imageInputDTO) {
        try {
            ResidenceImage image = residenceService.addImageToResidence(
                    id,
                    imageInputDTO.getImageUrl(),
                    imageInputDTO.getTypeImage(),
                    imageInputDTO.getDescription()
            );
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(residenceImageMapper.toDTO(image));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/images/{imageId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE') AND hasAuthority('UPDATE-RESIDENCE')")
    public ResponseEntity<?> deleteImage(@PathVariable Long imageId) {
        try {
            residenceService.deleteImageFromResidence(imageId);
            return ResponseEntity.ok("Image supprimée avec succès");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('SUPER_ADMIN' AND hasAuthority('DELETE-RESIDENCE'))")
    public ResponseEntity<?> deleteResidence(@PathVariable Long id) {
        try {
            residenceService.deleteResidence(id);
            return ResponseEntity.ok("Résidence supprimée avec succès");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
