package oi.projet.springboot.ImmobilierApp.mapper;

import oi.projet.springboot.ImmobilierApp.dto.input.UserInputDTO;
import oi.projet.springboot.ImmobilierApp.dto.input.UserUpdateDTO;
import oi.projet.springboot.ImmobilierApp.dto.output.UserOutputDTO;
import oi.projet.springboot.ImmobilierApp.models.User;
import oi.projet.springboot.ImmobilierApp.models.Role;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class UserMapper {

    private final RoleMapper roleMapper;
    private final LocataireProfileMapper locataireProfileMapper;

    public UserMapper(RoleMapper roleMapper, LocataireProfileMapper locataireProfileMapper) {
        this.roleMapper = roleMapper;
        this.locataireProfileMapper = locataireProfileMapper;
    }

    public User toEntity(UserInputDTO dto) {
        if (dto == null) return null;

        User user = new User();
        user.setNom(dto.getNom());
        user.setPrenom(dto.getPrenom());
        user.setAdresse(dto.getAdresse());
        user.setTelephone1(dto.getTelephone1());
        user.setTelephone2(dto.getTelephone2());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        user.setPhotoProfile(dto.getPhotoProfile());
        user.setActive(true);

        return user;
    }

    public void updateEntityFromDTO(UserUpdateDTO dto, User user) {
        if (dto == null || user == null) return;

        if (dto.getNom() != null) user.setNom(dto.getNom());
        if (dto.getPrenom() != null) user.setPrenom(dto.getPrenom());
        if (dto.getAdresse() != null) user.setAdresse(dto.getAdresse());
        if (dto.getTelephone1() != null) user.setTelephone1(dto.getTelephone1());
        if (dto.getTelephone2() != null) user.setTelephone2(dto.getTelephone2());
        if (dto.getEmail() != null) user.setEmail(dto.getEmail());
        if (dto.getPhotoProfile() != null) user.setPhotoProfile(dto.getPhotoProfile());
    }

    public UserOutputDTO toDTO(User user) {
        if (user == null) return null;

        UserOutputDTO dto = new UserOutputDTO();
        dto.setId(user.getId());
        dto.setNom(user.getNom());
        dto.setPrenom(user.getPrenom());
        dto.setAdresse(user.getAdresse());
        dto.setTelephone1(user.getTelephone1());
        dto.setTelephone2(user.getTelephone2());
        dto.setEmail(user.getEmail());
        dto.setPhotoProfile(user.getPhotoProfile());
        dto.setActive(user.getActive());
        dto.setCreatedAt(user.getCreatdAt());
        dto.setUpdatedAt(user.getUpdatedAt());

        if (user.getRoles() != null) {
            dto.setRoles(user.getRoles().stream()
                    .map(roleMapper::toDTO)
                    .collect(Collectors.toSet()));
        }



        return dto;
    }
}
