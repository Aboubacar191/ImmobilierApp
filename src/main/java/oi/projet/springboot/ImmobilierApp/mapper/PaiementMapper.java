package oi.projet.springboot.ImmobilierApp.mapper;

import oi.projet.springboot.ImmobilierApp.dto.input.PaiementInputDTO;
import oi.projet.springboot.ImmobilierApp.dto.output.PaiementOutputDTO;
import oi.projet.springboot.ImmobilierApp.models.Paiement;
import org.springframework.stereotype.Component;

@Component
public class PaiementMapper {

    public Paiement toEntity(PaiementInputDTO dto) {
        if (dto == null) return null;

        Paiement paiement = new Paiement();
        paiement.setDatePaiement(dto.getDatePaiement());
        paiement.setMontant(paiement.setMontant(dto.getMontant());
        paiement.setModepaiement(dto.getModepaiement());
        paiement.setMoisConcerne(dto.getMoisConcerne());
        paiement.setReferenceTranscation(dto.getReferenceTransaction());
        paiement.setStatut(Paiement.Statut.EN_ATTENTE);

        return paiement;
    }

    public PaiementOutputDTO toDTO(Paiement paiement) {
        if (paiement == null) return null;

        PaiementOutputDTO dto = new PaiementOutputDTO();
        dto.setIdPaiement(paiement.getIdPaiement());
        dto.setDatePaiement(paiement.getDatePaiement());
        dto.setMontant(paiement.getMontant());
        dto.setModepaiement(paiement.getModepaiement());
        dto.setStatut(paiement.getStatut());
        dto.setMoisConcerne(paiement.getMoisConcerne());
        dto.setDateEnregistrement(paiement.getDateEnregistrement());
        dto.setReferenceTransaction(paiement.getReferenceTranscation());

        // Informations de la résidence
        if (paiement.getResidence() != null) {
            dto.setResidenceId(paiement.getResidence().getIdResidence());
            dto.setResidenceNom(paiement.getResidence().getNomResidence());
        }

        // Informations du gestionnaire
        if (paiement.getGestionnaire() != null) {
            dto.setGestionnaireId(paiement.getGestionnaire().getId());
            dto.setGestionnaireNom(paiement.getGestionnaire().getNom() + " " + paiement.getGestionnaire().getPrenom());
        }

        return dto;
    }
}
