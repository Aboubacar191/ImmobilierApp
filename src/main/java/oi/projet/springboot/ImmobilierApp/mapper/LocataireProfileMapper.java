package oi.projet.springboot.ImmobilierApp.mapper;

import oi.projet.springboot.ImmobilierApp.dto.input.LocataireProfileInputDTO;
import oi.projet.springboot.ImmobilierApp.dto.input.LocataireProfileUpdateDTO;
import oi.projet.springboot.ImmobilierApp.dto.output.LocataireProfileOutputDTO;
import oi.projet.springboot.ImmobilierApp.dto.output.UserSimpleOutputDTO;
import oi.projet.springboot.ImmobilierApp.models.LocataireProfile;
import org.springframework.stereotype.Component;

@Component
public class LocataireProfileMapper {

    public LocataireProfile toEntity(LocataireProfileInputDTO dto) {
        if (dto == null) return null;

        LocataireProfile profile = new LocataireProfile();
        profile.setNumeroLit(dto.getNumeroLit());
        profile.setDateEntree(dto.getDateEntree());
        profile.setDateSortie(dto.getDateSortie());
        profile.setLoyerMensuel(dto.getLoyerMensuel());
        profile.setContactUrgenge(dto.getContactUrgence());
        profile.setStatutOccupation(LocataireProfile.StatutOccupation.ACTIF);

        return profile;
    }

    public void updateEntityFromDTO(LocataireProfileUpdateDTO dto, LocataireProfile profile) {
        if (dto == null || profile == null) return;

        if (dto.getNumeroLit() != null) profile.setNumeroLit(dto.getNumeroLit());
        if (dto.getDateSortie() != null) profile.setDateSortie(dto.getDateSortie());
        if (dto.getLoyerMensuel() != null) profile.setLoyerMensuel(dto.getLoyerMensuel());
        if (dto.getContactUrgence() != null) profile.setContactUrgenge(dto.getContactUrgence());
    }

    public LocataireProfileOutputDTO toDTO(LocataireProfile profile) {
        if (profile == null) return null;

        LocataireProfileOutputDTO dto = new LocataireProfileOutputDTO();
        dto.setId(profile.getId());
        dto.setNumeroLit(profile.getNumeroLit());
        dto.setDateEntree(profile.getDateEntree());
        dto.setDateSortie(profile.getDateSortie());
        dto.setLoyerMensuel(profile.getLoyerMensuel());
        dto.setStatutOccupation(profile.getStatutOccupation());
        dto.setContactUrgence(profile.getContactUrgenge());
        dto.setCreatedAt(profile.getCreatdAt());

        if (profile.getResidence() != null) {
            dto.setResidenceId(profile.getResidence().getIdResidence());
            dto.setResidenceNom(profile.getResidence().getNomResidence());
        }

        // Mapper user simple (éviter la récursion infinie)
        // Vous devrez créer cette méthode dans UserMapper

        return dto;
    }
}
