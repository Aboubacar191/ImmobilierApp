package oi.projet.springboot.ImmobilierApp.controller;

import oi.projet.springboot.ImmobilierApp.dto.input.NotificationInputDTO;
import oi.projet.springboot.ImmobilierApp.dto.output.NotificationOutputDTO;
import oi.projet.springboot.ImmobilierApp.models.Notification;
import oi.projet.springboot.ImmobilierApp.Services.NotificationService;
import oi.projet.springboot.ImmobilierApp.mapper.NotificationMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", maxAge = 3600)
public class NotificationController {

    private final NotificationService notificationService;
    private final NotificationMapper notificationMapper;

    @GetMapping
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE')")
    public ResponseEntity<List<NotificationOutputDTO>> getAllNotifications() {
        List<NotificationOutputDTO> notifications = notificationService.getAllNotifications().stream()
                .map(notificationMapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(notifications);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE', 'COMPTABLE', 'TECHNICIEN', 'LOCATAIRE')")
    public ResponseEntity<?> getNotificationById(@PathVariable Long id) {
        return notificationService.getNotificationById(id)
                .map(notification -> ResponseEntity.ok(notificationMapper.toDTO(notification)))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/user/{userId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE', 'COMPTABLE', 'TECHNICIEN', 'LOCATAIRE')")
    public ResponseEntity<List<NotificationOutputDTO>> getNotificationsByUser(@PathVariable Long userId) {
        List<NotificationOutputDTO> notifications =
                notificationService.getNotificationsByUser(userId).stream()
                        .map(notificationMapper::toDTO)
                        .collect(Collectors.toList());
        return ResponseEntity.ok(notifications);
    }

    @GetMapping("/user/{userId}/non-lues")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE', 'COMPTABLE', 'TECHNICIEN', 'LOCATAIRE')")
    public ResponseEntity<List<NotificationOutputDTO>> getNotificationsNonLues(@PathVariable Long userId) {
        List<NotificationOutputDTO> notifications =
                notificationService.getNotificationsNonLues(userId).stream()
                        .map(notificationMapper::toDTO)
                        .collect(Collectors.toList());
        return ResponseEntity.ok(notifications);
    }

    @GetMapping("/user/{userId}/count-non-lues")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE', 'COMPTABLE', 'TECHNICIEN', 'LOCATAIRE')")
    public ResponseEntity<Long> countNotificationsNonLues(@PathVariable Long userId) {
        long count = notificationService.countNotificationsNonLues(userId);
        return ResponseEntity.ok(count);
    }

    @GetMapping("/type/{type}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE')")
    public ResponseEntity<List<NotificationOutputDTO>> getNotificationsByType(@PathVariable String type) {
        List<NotificationOutputDTO> notifications =
                notificationService.getNotificationsByType(type).stream()
                        .map(notificationMapper::toDTO)
                        .collect(Collectors.toList());
        return ResponseEntity.ok(notifications);
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE')")
    public ResponseEntity<?> envoyerNotification(@Valid @RequestBody NotificationInputDTO notificationInputDTO) {
        try {
            Notification notification = notificationService.envoyerNotification(
                    notificationInputDTO.getUserId(),
                    notificationInputDTO.getExpediteur(),
                    notificationInputDTO.getTitle(),
                    notificationInputDTO.getMessage(),
                    notificationInputDTO.getType()
            );
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(notificationMapper.toDTO(notification));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/groupe")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE')")
    public ResponseEntity<?> envoyerNotificationGroupe(
            @RequestParam List<Long> userIds,
            @RequestParam String expediteur,
            @RequestParam String titre,
            @RequestParam String message,
            @RequestParam String type) {
        try {
            notificationService.envoyerNotificationGroupe(userIds, expediteur, titre, message, type);
            return ResponseEntity.ok("Notifications envoyées avec succès");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PatchMapping("/{id}/marquer-lu")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE', 'COMPTABLE', 'TECHNICIEN', 'LOCATAIRE')")
    public ResponseEntity<?> marquerCommeLu(@PathVariable Long id) {
        try {
            Notification notification = notificationService.marquerCommeLu(id);
            return ResponseEntity.ok(notificationMapper.toDTO(notification));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PatchMapping("/user/{userId}/marquer-tout-lu")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE', 'COMPTABLE', 'TECHNICIEN', 'LOCATAIRE')")
    public ResponseEntity<?> marquerToutCommeLu(@PathVariable Long userId) {
        try {
            notificationService.marquerToutCommeLu(userId);
            return ResponseEntity.ok("Toutes les notifications ont été marquées comme lues");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN', 'GESTIONNAIRE', 'COMPTABLE', 'TECHNICIEN', 'LOCATAIRE')")
    public ResponseEntity<?> deleteNotification(@PathVariable Long id) {
        try {
            notificationService.deleteNotification(id);
            return ResponseEntity.ok("Notification supprimée avec succès");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/user/{userId}")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
    public ResponseEntity<?> deleteNotificationsByUser(@PathVariable Long userId) {
        try {
            notificationService.deleteNotificationsByUser(userId);
            return ResponseEntity.ok("Toutes les notifications de l'utilisateur ont été supprimées");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
