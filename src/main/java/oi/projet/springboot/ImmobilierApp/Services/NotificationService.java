package oi.projet.springboot.ImmobilierApp.Services;

import oi.projet.springboot.ImmobilierApp.models.Notification;
import oi.projet.springboot.ImmobilierApp.models.User;
import oi.projet.springboot.ImmobilierApp.repository.NotificationRepository;
import oi.projet.springboot.ImmobilierApp.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class NotificationService {
    @Autowired
    private final NotificationRepository notificationRepository;
    @Autowired
    private final UserRepository userRepository;

    public List<Notification> getAllNotifications() {
        return notificationRepository.findAll();
    }

    public Optional<Notification> getNotificationById(Long id) {
        return notificationRepository.findById(id);
    }

    public List<Notification> getNotificationsByUser(Long userId) {
        return notificationRepository.findByUserId(userId);
    }

    public List<Notification> getNotificationsNonLues(Long userId) {
        return notificationRepository.findByUserIdAndLuFalse(userId);
    }

    public List<Notification> getNotificationsByType(String type) {
        return notificationRepository.findByType(type);
    }

    public Notification envoyerNotification(Long userId, String expediteur, String titre, String message, String type) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));

        Notification notification = new Notification();
        notification.setExpediteur(expediteur);
        notification.setTitle(titre);
        notification.setMessage(message);
        notification.setType(type);
        notification.setLu(false);
        notification.setDateEnvoi(LocalDateTime.now());
        notification.setUser(user);

        return notificationRepository.save(notification);
    }

    public void envoyerNotificationGroupe(List<Long> userIds, String expediteur, String titre, String message, String type) {
        userIds.forEach(userId -> envoyerNotification(userId, expediteur, titre, message, type));
    }

    public Notification marquerCommeLu(Long notificationId) {
        Notification notification = notificationRepository.findById(notificationId)
                .orElseThrow(() -> new RuntimeException("Notification introuvable"));

        notification.setLu(true);
        notification.setDateLecture(LocalDateTime.now());

        return notificationRepository.save(notification);
    }

    public void marquerToutCommeLu(Long userId) {
        List<Notification> notifications = notificationRepository.findByUserIdAndLuFalse(userId);
        notifications.forEach(notif -> {
            notif.setLu(true);
            notif.setDateLecture(LocalDateTime.now());
        });
        notificationRepository.saveAll(notifications);
    }

    public long countNotificationsNonLues(Long userId) {
        return notificationRepository.countByUserIdAndLuFalse(userId);
    }

    public void deleteNotification(Long id) {
        if (!notificationRepository.existsById(id)) {
            throw new RuntimeException("Notification introuvable avec l'ID : " + id);
        }
        notificationRepository.deleteById(id);
    }

    public void deleteNotificationsByUser(Long userId) {
        List<Notification> notifications = notificationRepository.findByUserId(userId);
        notificationRepository.deleteAll(notifications);
    }

    // Notifications automatiques

    public void notifierNouveauPaiement(Long locataireId, String montant, String mois) {
        envoyerNotification(
                locataireId,
                "Système",
                "Paiement enregistré",
                "Votre paiement de " + montant + " FCFA pour le mois de " + mois + " a été enregistré.",
                "PAIEMENT"
        );
    }

    public void notifierValidationPaiement(Long locataireId, String montant, String mois) {
        envoyerNotification(
                locataireId,
                "Comptabilité",
                "Paiement validé",
                "Votre paiement de " + montant + " FCFA pour le mois de " + mois + " a été validé.",
                "VALIDATION"
        );
    }

    public void notifierNouvelleMaintenance(Long technicienId, String titre, String residence) {
        envoyerNotification(
                technicienId,
                "Service Maintenance",
                "Nouvelle maintenance assignée",
                "Une maintenance '" + titre + "' vous a été assignée pour la résidence " + residence,
                "MAINTENANCE"
        );
    }

    public void notifierMaintenanceTerminee(Long locataireId, String titre) {
        envoyerNotification(
                locataireId,
                "Service Maintenance",
                "Maintenance terminée",
                "La maintenance '" + titre + "' a été résolue.",
                "MAINTENANCE"
        );
    }

    public void notifierRappelLoyer(Long locataireId, String mois, String montant) {
        envoyerNotification(
                locataireId,
                "Système",
                "Rappel de paiement",
                "Rappel : Le loyer de " + montant + " FCFA pour le mois de " + mois + " est dû.",
                "RAPPEL"
        );
    }
}
