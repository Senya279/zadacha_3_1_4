package ru.senya.rest_controllers_zadacha_pp_3_1_4.mapper;

import org.springframework.stereotype.Component;
import ru.senya.rest_controllers_zadacha_pp_3_1_4.dto.UserRequestDTO;
import ru.senya.rest_controllers_zadacha_pp_3_1_4.dto.UserResponseDTO;
import ru.senya.rest_controllers_zadacha_pp_3_1_4.model.User;

@Component
public class UserMapper {

    public UserResponseDTO toResponseDTO(User user) {

        UserResponseDTO dto = new UserResponseDTO();

        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setSurname(user.getSurname());
        dto.setAge(user.getAge());
        dto.setEmail(user.getEmail());
        dto.setRoles(user.getRoles().stream().map(role -> role.getName()).toList());
        return dto;

    }

    public User toEntity(UserRequestDTO requestDTO) {
        User user = new User();
        user.setName(requestDTO.getName());
        user.setSurname(requestDTO.getSurname());
        user.setAge(requestDTO.getAge());
        user.setEmail(requestDTO.getEmail());
        user.setPassword(requestDTO.getPassword());
        return user;
    }

}

