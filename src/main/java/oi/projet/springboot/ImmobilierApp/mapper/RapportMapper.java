package oi.projet.springboot.ImmobilierApp.mapper;

import oi.projet.springboot.ImmobilierApp.dto.input.RapportInputDTO;
import oi.projet.springboot.ImmobilierApp.dto.output.RapportOutputDTO;
import oi.projet.springboot.ImmobilierApp.models.Rapport;
import org.springframework.stereotype.Component;

@Component
public class RapportMapper {

    public Rapport toEntity(RapportInputDTO dto) {
        if (dto == null) return null;

        Rapport rapport = new Rapport();
        rapport.setTypeRapport(dto.getTypeRapport());
        rapport.setTitre(dto.getTitre());
        rapport.setPeriodeDebut(dto.getPeriodeDebut());
        rapport.setPeriodeFin(dto.getPeriodeFin());
        rapport.setFormatFichier(dto.getFormatFichier());

        return rapport;
    }

    public RapportOutputDTO toDTO(Rapport rapport) {
        if (rapport == null) return null;

        RapportOutputDTO dto = new RapportOutputDTO();
        dto.setId(rapport.getId());
        dto.setTypeRapport(rapport.getTypeRapport());
        dto.setTitre(rapport.getTitre());
        dto.setContenu(rapport.getContenu());
        dto.setPeriodeDebut(rapport.getPeriodeDebut());
        dto.setPeriodeFin(rapport.getPeriodeFin());
        dto.setFormatFichier(rapport.getFormatFichier());
        dto.setCheminFichier(rapport.getCheminFichier());
        dto.setDateGeneration(rapport.getDateGeneration());

        // Informations de l'utilisateur
        if (rapport.getUser() != null) {
            dto.setUserId(rapport.getUser().getId());
            dto.setUserNom(rapport.getUser().getNom() + " " + rapport.getUser().getPrenom());
        }

        // Informations de la résidence
        if (rapport.getResidence() != null) {
            dto.setResidenceId(rapport.getResidence().getIdResidence());
            dto.setResidenceNom(rapport.getResidence().getNomResidence());
        }

        return dto;
    }
}
