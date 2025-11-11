package oi.projet.springboot.ImmobilierApp.Services;

import oi.projet.springboot.ImmobilierApp.models.Equipement;
import oi.projet.springboot.ImmobilierApp.models.Residence;
import oi.projet.springboot.ImmobilierApp.repository.EquipementRepository;
import oi.projet.springboot.ImmobilierApp.repository.ResidenceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class EquipementService {
    @Autowired
    private final EquipementRepository equipementRepository;
    @Autowired
    private final ResidenceRepository residenceRepository;

    public List<Equipement> getAllEquipements() {
        return equipementRepository.findAll();
    }

    public Optional<Equipement> getEquipementById(Long id) {
        return equipementRepository.findById(id);
    }

    public List<Equipement> getEquipementsByResidence(Long residenceId) {
        return equipementRepository.findByResidenceIdResidence(residenceId);
    }

    public Equipement createEquipement(Long residenceId, Equipement equipement) {
        Residence residence = residenceRepository.findById(residenceId)
                .orElseThrow(() -> new RuntimeException("Résidence introuvable"));

        // L'équipement doit maintenant être lié directement à la résidence
        // Vous devrez modifier votre modèle Equipement pour inclure :
        // @ManyToOne
        // @JoinColumn(name = "residence_id")
        // private Residence residence;

        return equipementRepository.save(equipement);
    }

    public Equipement updateEquipement(Long id, Equipement equipementDetails) {
        Equipement equipement = equipementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Équipement introuvable"));

        equipement.setNomEquipement(equipementDetails.getNomEquipement());
        equipement.setDescription(equipementDetails.getDescription());
        equipement.setUrlImageEquipement(equipementDetails.getUrlImageEquipement());

        return equipementRepository.save(equipement);
    }

    public void deleteEquipement(Long id) {
        if (!equipementRepository.existsById(id)) {
            throw new RuntimeException("Équipement introuvable avec l'ID : " + id);
        }
        equipementRepository.deleteById(id);
    }
}
