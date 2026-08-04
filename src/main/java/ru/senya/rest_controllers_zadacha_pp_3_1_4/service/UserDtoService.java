package ru.senya.rest_controllers_zadacha_pp_3_1_4.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import ru.senya.rest_controllers_zadacha_pp_3_1_4.dto.UserRequestDTO;
import ru.senya.rest_controllers_zadacha_pp_3_1_4.dto.UserResponseDTO;
import ru.senya.rest_controllers_zadacha_pp_3_1_4.mapper.UserMapper;
import ru.senya.rest_controllers_zadacha_pp_3_1_4.model.User;

import java.util.List;

@Service
public class UserDtoService {

    private final UserService userService;
    private final UserMapper userMapper;

    public UserDtoService(UserMapper userMapper, UserService userService) {
        this.userMapper = userMapper;
        this.userService = userService;
    }

    public List<UserResponseDTO> getAllUsers() {
        return userService.listUsers().stream().map(user -> userMapper.toResponseDTO(user)).toList();
    }

    public UserResponseDTO getUserById(Long id) {
        return userMapper.toResponseDTO(userService.findUserByID(id));
    }

    public UserResponseDTO createUser(UserRequestDTO requestDTO) {
        User user = userMapper.toEntity(requestDTO);
        userService.saveUser(user, requestDTO.getRolesId());
        return userMapper.toResponseDTO(user);
    }

    public UserResponseDTO updateUser(Long id, UserRequestDTO userRequestDTO) {
        User user = userMapper.toEntity(userRequestDTO);
        user.setId(id);
        userService.updateUser(user, userRequestDTO.getRolesId());
        return userMapper.toResponseDTO(user);

    }

    public void deleteUser(Long id) {
        userService.deleteUser(id);
    }


}
