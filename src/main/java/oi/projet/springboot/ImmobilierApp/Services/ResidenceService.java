package oi.projet.springboot.ImmobilierApp.Services;

import oi.projet.springboot.ImmobilierApp.models.Residence;
import oi.projet.springboot.ImmobilierApp.models.ResidenceImage;
import oi.projet.springboot.ImmobilierApp.repository.ResidenceRepository;
import oi.projet.springboot.ImmobilierApp.repository.ResidenceImageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class ResidenceService {
    @Autowired
    private final ResidenceRepository residenceRepository;
    @Autowired
    private final ResidenceImageRepository residenceImageRepository;

    public List<Residence> getAllResidences() {
        return residenceRepository.findAll();
    }

    public Optional<Residence> getResidenceById(Long id) {
        return residenceRepository.findById(id);
    }

    public List<Residence> getResidencesByVille(String ville) {
        return residenceRepository.findByVille(ville);
    }

    public List<Residence> getResidencesNonCompletes() {
        return residenceRepository.findByNbActuelLocataireLessThanNbMaxLocataire();
    }

    public Residence createResidence(Residence residence) {
        residence.setCreatdAt(LocalDateTime.now());
        residence.setNbActuelLocataire(0);
        return residenceRepository.save(residence);
    }

    public Residence updateResidence(Long id, Residence residenceDetails) {
        Residence residence = residenceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Résidence introuvable avec l'ID : " + id));

        residence.setNomResidence(residenceDetails.getNomResidence());
        residence.setAdresse(residenceDetails.getAdresse());
        residence.setVille(residenceDetails.getVille());
        residence.setPays(residenceDetails.getPays());
        residence.setDescription(residenceDetails.getDescription());
        residence.setNbMaxLocataire(residenceDetails.getNbMaxLocataire());
        residence.setTypeLogement(residenceDetails.getTypeLogement());

        return residenceRepository.save(residence);
    }

    public ResidenceImage addImageToResidence(Long residenceId, String imageUrl, String typeImage, String description) {
        Residence residence = residenceRepository.findById(residenceId)
                .orElseThrow(() -> new RuntimeException("Résidence introuvable"));

        ResidenceImage image = new ResidenceImage(imageUrl, typeImage, description);
        image.setResidence(residence);

        return residenceImageRepository.save(image);
    }

    public void deleteImageFromResidence(Long imageId) {
        if (!residenceImageRepository.existsById(imageId)) {
            throw new RuntimeException("Image introuvable avec l'ID : " + imageId);
        }
        residenceImageRepository.deleteById(imageId);
    }

    public void incrementerNombreLocataires(Long residenceId) {
        Residence residence = residenceRepository.findById(residenceId)
                .orElseThrow(() -> new RuntimeException("Résidence introuvable"));

        if (residence.getNbActuelLocataire() >= residence.getNbMaxLocataire()) {
            throw new RuntimeException("La résidence est complète");
        }

        residence.setNbActuelLocataire(residence.getNbActuelLocataire() + 1);
        residenceRepository.save(residence);
    }

    public void decrementerNombreLocataires(Long residenceId) {
        Residence residence = residenceRepository.findById(residenceId)
                .orElseThrow(() -> new RuntimeException("Résidence introuvable"));

        if (residence.getNbActuelLocataire() <= 0) {
            throw new RuntimeException("Aucun locataire à retirer");
        }

        residence.setNbActuelLocataire(residence.getNbActuelLocataire() - 1);
        residenceRepository.save(residence);
    }

    public double getTauxOccupation(Long residenceId) {
        Residence residence = residenceRepository.findById(residenceId)
                .orElseThrow(() -> new RuntimeException("Résidence introuvable"));

        if (residence.getNbMaxLocataire() == 0) {
            return 0.0;
        }

        return (double) residence.getNbActuelLocataire() / residence.getNbMaxLocataire() * 100;
    }

    public boolean isResidenceComplete(Long residenceId) {
        Residence residence = residenceRepository.findById(residenceId)
                .orElseThrow(() -> new RuntimeException("Résidence introuvable"));

        return residence.getNbActuelLocataire() >= residence.getNbMaxLocataire();
    }

    public void deleteResidence(Long id) {
        if (!residenceRepository.existsById(id)) {
            throw new RuntimeException("Résidence introuvable avec l'ID : " + id);
        }
        residenceRepository.deleteById(id);
    }
}
