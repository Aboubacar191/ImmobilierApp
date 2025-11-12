package oi.projet.springboot.ImmobilierApp.controller;

import oi.projet.springboot.ImmobilierApp.dto.input.PaiementInputDTO;
import oi.projet.springboot.ImmobilierApp.dto.output.PaiementOutputDTO;
import oi.projet.springboot.ImmobilierApp.models.Paiement;
import oi.projet.springboot.ImmobilierApp.Services.PaiementService;
import oi.projet.springboot.ImmobilierApp.mapper.PaiementMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/paiements")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", maxAge = 3600)
public class PaiementController {

    private final PaiementService paiementService;
    private final PaiementMapper paiementMapper;

    @GetMapping
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE', 'COMPTABLE') AND hasAuthority('READ-PAIEMENT')")
    public ResponseEntity<List<PaiementOutputDTO>> getAllPaiements() {
        List<PaiementOutputDTO> paiements = paiementService.getAllPaiements().stream()
                .map(paiementMapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(paiements);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE', 'COMPTABLE', 'LOCATAIRE') AND hasAuthority('READ-PAIEMENT')")
    public ResponseEntity<?> getPaiementById(@PathVariable Long id) {
        return paiementService.getPaiementById(id)
                .map(paiement -> ResponseEntity.ok(paiementMapper.toDTO(paiement)))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/locataire/{locataireId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE', 'COMPTABLE', 'LOCATAIRE') AND hasAuthority('READ-PAIEMENT')")
    public ResponseEntity<List<PaiementOutputDTO>> getPaiementsByLocataire(@PathVariable Long locataireId) {
        List<PaiementOutputDTO> paiements = paiementService.getPaiementsByLocataire(locataireId).stream()
                .map(paiementMapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(paiements);
    }

    @GetMapping("/residence/{residenceId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE', 'COMPTABLE') AND hasAuthority('READ-PAIEMENT')")
    public ResponseEntity<List<PaiementOutputDTO>> getPaiementsByResidence(@PathVariable Long residenceId) {
        List<PaiementOutputDTO> paiements = paiementService.getPaiementsByResidence(residenceId).stream()
                .map(paiementMapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(paiements);
    }

    @GetMapping("/mode/{modePaiement}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE', 'COMPTABLE') AND hasAuthority('READ-PAIEMENT')")
    public ResponseEntity<List<PaiementOutputDTO>> getPaiementsByMode(@PathVariable String modePaiement) {
        try {
            Paiement.method mode = Paiement.method.valueOf(modePaiement);
            List<PaiementOutputDTO> paiements = paiementService.getPaiementsByModePaiement(mode).stream()
                    .map(paiementMapper::toDTO)
                    .collect(Collectors.toList());
            return ResponseEntity.ok(paiements);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/statut/{statut}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE', 'COMPTABLE') AND hasAuthority('READ-PAIEMENT')")
    public ResponseEntity<List<PaiementOutputDTO>> getPaiementsByStatut(@PathVariable String statut) {
        try {
            Paiement.Statut statutEnum = Paiement.Statut.valueOf(statut);
            List<PaiementOutputDTO> paiements = paiementService.getPaiementsByStatut(statutEnum).stream()
                    .map(paiementMapper::toDTO)
                    .collect(Collectors.toList());
            return ResponseEntity.ok(paiements);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }



    @GetMapping("/mois/{mois}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE', 'COMPTABLE') AND hasAuthority('READ-PAIEMENT')")
    public ResponseEntity<List<PaiementOutputDTO>> getPaiementsByMois(@PathVariable String mois) {
        List<PaiementOutputDTO> paiements = paiementService.getPaiementsByMois(mois).stream()
                .map(paiementMapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(paiements);
    }

    @GetMapping("/total/residence/{residenceId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE', 'COMPTABLE') AND hasAuthority('READ-PAIEMENT')")
    public ResponseEntity<BigDecimal> getTotalByResidence(@PathVariable Long residenceId) {
        try {
            BigDecimal total = paiementService.getTotalPaiementsByResidence(residenceId);
            return ResponseEntity.ok(total);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/total/locataire/{locataireId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE', 'COMPTABLE', 'LOCATAIRE') AND hasAuthority('READ-PAIEMENT')")
    public ResponseEntity<BigDecimal> getTotalByLocataire(@PathVariable Long locataireId) {
        try {
            BigDecimal total = paiementService.getTotalPaiementsByLocataire(locataireId);
            return ResponseEntity.ok(total);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE', 'COMPTABLE', 'LOCATAIRE') AND hasAuthority('CREATE-PAIEMENT')")
    public ResponseEntity<?> enregistrerPaiement(@Valid @RequestBody PaiementInputDTO paiementInputDTO) {
        try {
            Paiement paiement = paiementMapper.toEntity(paiementInputDTO);
            Paiement createdPaiement = paiementService.enregistrerPaiement(
                    paiementInputDTO.getLocataireId(),
                    paiementInputDTO.getResidenceId(),
                    paiementInputDTO.getGestionnaireId(),
                    paiement
            );
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(paiementMapper.toDTO(createdPaiement));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PatchMapping("/{id}/valider")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'COMPTABLE') AND hasAuthority('VALIDATE-PAIEMENT')")
    public ResponseEntity<?> validerPaiement(@PathVariable Long id,
                                             @RequestParam Long validateurId) {
        try {
            Paiement paiement = paiementService.validerPaiement(id, validateurId);
            return ResponseEntity.ok(paiementMapper.toDTO(paiement));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PatchMapping("/{id}/rejeter")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'COMPTABLE') AND hasAuthority('UPDATE-PAIEMENT')")
    public ResponseEntity<?> rejeterPaiement(@PathVariable Long id) {
        try {
            Paiement paiement = paiementService.rejeterPaiement(id);
            return ResponseEntity.ok(paiementMapper.toDTO(paiement));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN') AND hasAuthority('DELETE-PAIEMENT')")
    public ResponseEntity<?> deletePaiement(@PathVariable Long id) {
        try {
            paiementService.deletePaiement(id);
            return ResponseEntity.ok("Paiement supprimé avec succès");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
