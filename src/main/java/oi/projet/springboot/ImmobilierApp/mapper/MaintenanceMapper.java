package oi.projet.springboot.ImmobilierApp.mapper;

import oi.projet.springboot.ImmobilierApp.dto.input.MaintenanceInputDTO;
import oi.projet.springboot.ImmobilierApp.dto.input.MaintenanceUpdateDTO;
import oi.projet.springboot.ImmobilierApp.dto.output.MaintenanceOutputDTO;
import oi.projet.springboot.ImmobilierApp.models.Maintenance;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class MaintenanceMapper {

    private final MaintenancePhotoMapper maintenancePhotoMapper;

    public MaintenanceMapper(MaintenancePhotoMapper maintenancePhotoMapper) {
        this.maintenancePhotoMapper = maintenancePhotoMapper;
    }

    public Maintenance toEntity(MaintenanceInputDTO dto) {
        if (dto == null) return null;

        Maintenance maintenance = new Maintenance();
        maintenance.setTitre(dto.getTitre());
        maintenance.setDescription(dto.getDescription());
        maintenance.setCategorie(dto.getCategorie());
        maintenance.setPriorite(dto.getPriorite());
        maintenance.setStatut(Maintenance.Statut.SIGNALER);

        return maintenance;
    }

    public void updateEntityFromDTO(MaintenanceUpdateDTO dto, Maintenance maintenance) {
        if (dto == null || maintenance == null) return;

        if (dto.getTitre() != null) maintenance.setTitre(dto.getTitre());
        if (dto.getDescription() != null) maintenance.setDescription(dto.getDescription());
        if (dto.getCategorie() != null) maintenance.setCategorie(dto.getCategorie());
        if (dto.getPriorite() != null) maintenance.setPriorite(dto.getPriorite());
        if (dto.getStatut() != null) maintenance.setStatut(dto.getStatut());
        if (dto.getCoutReel() != null) maintenance.setCoutReel(dto.getCoutReel());
        if (dto.getDateIntervention() != null) maintenance.setDateIntervention(dto.getDateIntervention());
    }

    public MaintenanceOutputDTO toDTO(Maintenance maintenance) {
        if (maintenance == null) return null;

        MaintenanceOutputDTO dto = new MaintenanceOutputDTO();
        dto.setIdMaintenance(maintenance.getIdMaintenance());
        dto.setTitre(maintenance.getTitre());
        dto.setDescription(maintenance.getDescription());
        dto.setDateSignalement(maintenance.getDateSignalement());
        dto.setDateIntervention(maintenance.getDateIntervention());
        dto.setCategorie(maintenance.getCategorie());
        dto.setPriorite(maintenance.getPriorite());
        dto.setStatut(maintenance.getStatut());
        dto.setCoutReel(maintenance.getCoutReel());

        // Informations de la résidence
        if (maintenance.getResidence() != null) {
            dto.setResidenceId(maintenance.getResidence().getIdResidence());
            dto.setResidenceNom(maintenance.getResidence().getNomResidence());
        }

        // Photos
        if (maintenance.getMaintenancePhotos() != null) {
            dto.setPhotos(maintenance.getMaintenancePhotos().stream()
                    .map(maintenancePhotoMapper::toDTO)
                    .collect(Collectors.toList()));
        }

        return dto;
    }
}
