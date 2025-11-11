package oi.projet.springboot.ImmobilierApp.Services;

import oi.projet.springboot.ImmobilierApp.models.LocataireProfile;
import oi.projet.springboot.ImmobilierApp.models.User;
import oi.projet.springboot.ImmobilierApp.models.Residence;
import oi.projet.springboot.ImmobilierApp.repository.LocataireProfileRepository;
import oi.projet.springboot.ImmobilierApp.repository.UserRepository;
import oi.projet.springboot.ImmobilierApp.repository.ResidenceRepository;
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
public class LocataireProfileService {
    @Autowired
    private final LocataireProfileRepository locataireProfileRepository;
    @Autowired
    private final UserRepository userRepository;
    @Autowired
    private final ResidenceRepository residenceRepository;

    private final ResidenceService residenceService;

    public List<LocataireProfile> getAllLocataires() {
        return locataireProfileRepository.findAll();
    }

    public Optional<LocataireProfile> getLocataireById(Long id) {
        return locataireProfileRepository.findById(id);
    }

    public Optional<LocataireProfile> getLocataireByUserId(Long userId) {
        return locataireProfileRepository.findByUserId(userId);
    }

    public List<LocataireProfile> getLocatairesByResidence(Long residenceId) {
        return locataireProfileRepository.findByResidenceIdResidence(residenceId);
    }

    public List<LocataireProfile> getLocatairesActifs() {
        return locataireProfileRepository.findByStatutOccupation(LocataireProfile.StatutOccupation.ACTIF);
    }

    public LocataireProfile createLocataireProfile(Long userId, Long residenceId, LocataireProfile profile) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));
        Residence residence = residenceRepository.findById(residenceId)
                .orElseThrow(() -> new RuntimeException("Résidence introuvable"));

        // Vérifier si la résidence est complète
        if (residenceService.isResidenceComplete(residenceId)) {
            throw new RuntimeException("La résidence est complète");
        }

        // Vérifier si l'utilisateur n'a pas déjà un profil locataire actif
        Optional<LocataireProfile> existingProfile = locataireProfileRepository.findByUserId(userId);
        if (existingProfile.isPresent() && existingProfile.get().getStatutOccupation() == LocataireProfile.StatutOccupation.ACTIF) {
            throw new RuntimeException("L'utilisateur a déjà un profil locataire actif");
        }

        profile.setResidence(residence);
        profile.setCreatdAt(LocalDateTime.now());
        profile.setStatutOccupation(LocataireProfile.StatutOccupation.ACTIF);

        // Lier au user
        user.setLocataireProfile(profile);

        // Incrémenter le nombre de locataires
        residenceService.incrementerNombreLocataires(residenceId);

        return locataireProfileRepository.save(profile);
    }

    public LocataireProfile updateLocataireProfile(Long id, LocataireProfile profileDetails) {
        LocataireProfile profile = locataireProfileRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Profil locataire introuvable"));

        profile.setNumeroLit(profileDetails.getNumeroLit());
        profile.setLoyerMensuel(profileDetails.getLoyerMensuel());
        profile.setContactUrgenge(profileDetails.getContactUrgenge());
        profile.setDateSortie(profileDetails.getDateSortie());

        return locataireProfileRepository.save(profile);
    }

    public void changerStatut(Long id, LocataireProfile.StatutOccupation nouveauStatut) {
        LocataireProfile profile = locataireProfileRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Profil locataire introuvable"));

        LocataireProfile.StatutOccupation ancienStatut = profile.getStatutOccupation();
        profile.setStatutOccupation(nouveauStatut);

        // Si passage de ACTIF à autre chose, décrémenter le compteur
        if (ancienStatut == LocataireProfile.StatutOccupation.ACTIF &&
                nouveauStatut != LocataireProfile.StatutOccupation.ACTIF) {
            residenceService.decrementerNombreLocataires(profile.getResidence().getIdResidence());
        }

        locataireProfileRepository.save(profile);
    }

    public void resilierContrat(Long id) {
        changerStatut(id, LocataireProfile.StatutOccupation.RESILIE);
    }

    public void suspendreLocataire(Long id) {
        changerStatut(id, LocataireProfile.StatutOccupation.SUSPENDU);
    }

    public void deleteLocataireProfile(Long id) {
        LocataireProfile profile = locataireProfileRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Profil locataire introuvable"));

        // Décrémenter si actif
        if (profile.getStatutOccupation() == LocataireProfile.StatutOccupation.ACTIF) {
            residenceService.decrementerNombreLocataires(profile.getResidence().getIdResidence());
        }

        locataireProfileRepository.deleteById(id);
    }
}
