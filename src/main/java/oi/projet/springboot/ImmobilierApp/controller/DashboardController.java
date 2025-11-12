package oi.projet.springboot.ImmobilierApp.controller;

import oi.projet.springboot.ImmobilierApp.dto.output.StatistiquesResidenceDTO;
import oi.projet.springboot.ImmobilierApp.dto.output.StatistiquesGlobalesDTO;
import oi.projet.springboot.ImmobilierApp.Services.*;
import lombok.RequiredArgsConstructor;
import oi.projet.springboot.ImmobilierApp.models.Maintenance;
import oi.projet.springboot.ImmobilierApp.models.Paiement;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", maxAge = 3600)
public class DashboardController {

    private final ResidenceService residenceService;
    private final LocataireProfileService locataireProfileService;
    private final PaiementService paiementService;
    private final MaintenanceService maintenanceService;

    @GetMapping("/statistiques-globales")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE', 'COMPTABLE')")
    public ResponseEntity<StatistiquesGlobalesDTO> getStatistiquesGlobales() {
        StatistiquesGlobalesDTO stats = new StatistiquesGlobalesDTO();

        // Nombre de résidences
        stats.setNombreResidences((long) residenceService.getAllResidences().size());

        // Nombre de locataires actifs
        stats.setNombreLocatairesActifs((long) locataireProfileService.getLocatairesActifs().size());

        // Capacité totale et taux d'occupation moyen
        var residences = residenceService.getAllResidences();
        long capaciteTotale = residences.stream()
                .mapToLong(r -> r.getNbMaxLocataire())
                .sum();
        long locatairesActuels = residences.stream()
                .mapToLong(r -> r.getNbActuelLocataire())
                .sum();

        stats.setCapaciteTotale(capaciteTotale);
        stats.setTauxOccupationMoyen(capaciteTotale > 0 ?
                (double) locatairesActuels / capaciteTotale * 100 : 0.0);

        // Revenus total (paiements validés)
        BigDecimal revenusTotal = paiementService.getAllPaiements().stream()
                .filter(p -> p.getStatut() == Paiement.Statut.VALIDE)
                .map(p -> p.getMontant())
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        stats.setRevenusTotal(revenusTotal);

        // Paiements en attente
        stats.setNombrePaiementsEnAttente(
                (long) paiementService.getPaiementsByStatut(Paiement.Statut.EN_ATTENTE).size());

        // Maintenances en cours
        stats.setNombreMaintenancesEnCours(
                (long) maintenanceService.getMaintenancesEnCours().size());

        // Maintenances urgentes
        stats.setNombreMaintenancesUrgentes(
                (long) maintenanceService.getMaintenancesUrgentes().size());

        return ResponseEntity.ok(stats);
    }

    @GetMapping("/statistiques-residence/{residenceId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE', 'COMPTABLE')")
    public ResponseEntity<StatistiquesResidenceDTO> getStatistiquesResidence(
            @PathVariable Long residenceId) {

        var residence = residenceService.getResidenceById(residenceId)
                .orElseThrow(() -> new RuntimeException("Résidence non trouvée"));

        StatistiquesResidenceDTO stats = new StatistiquesResidenceDTO();
        stats.setResidenceId(residence.getIdResidence());
        stats.setResidenceNom(residence.getNomResidence());
        stats.setNombreLocataires(residence.getNbActuelLocataire());
        stats.setCapaciteMax(residence.getNbMaxLocataire());
        stats.setTauxOccupation(residenceService.getTauxOccupation(residenceId));

        // Paiements
        BigDecimal totalValidés = paiementService.getTotalPaiementsByResidence(residenceId);
        stats.setTotalPaiementsValidés(totalValidés);

        BigDecimal totalEnAttente = paiementService.getPaiementsByResidence(residenceId).stream()
                .filter(p -> p.getStatut() == Paiement.Statut.EN_ATTENTE)
                .map(p -> p.getMontant())
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        stats.setTotalPaiementsEnAttente(totalEnAttente);

        // Maintenances
        var maintenances = maintenanceService.getMaintenancesByResidence(residenceId);
        long enCours = maintenances.stream()
                .filter(m -> m.getStatut() == Maintenance.Statut.EN_COURS)
                .count();
        long resolues = maintenances.stream()
                .filter(m -> m.getStatut() == Maintenance.Statut.RESOLU)
                .count();

        stats.setNombreMaintenancesEnCours(enCours);
        stats.setNombreMaintenancesResolues(resolues);

        return ResponseEntity.ok(stats);
    }

    @GetMapping("/statistiques-toutes-residences")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE', 'COMPTABLE')")
    public ResponseEntity<List<StatistiquesResidenceDTO>> getStatistiquesToutesResidences() {
        var residences = residenceService.getAllResidences();
        List<StatistiquesResidenceDTO> statsList = new ArrayList<>();

        for (var residence : residences) {
            StatistiquesResidenceDTO stats = new StatistiquesResidenceDTO();
            stats.setResidenceId(residence.getIdResidence());
            stats.setResidenceNom(residence.getNomResidence());
            stats.setNombreLocataires(residence.getNbActuelLocataire());
            stats.setCapaciteMax(residence.getNbMaxLocataire());
            stats.setTauxOccupation(
                    residenceService.getTauxOccupation(residence.getIdResidence()));

            BigDecimal total = paiementService.getTotalPaiementsByResidence(residence.getIdResidence());
            stats.setTotalPaiementsValidés(total);

            statsList.add(stats);
        }

        return ResponseEntity.ok(statsList);
    }
}
