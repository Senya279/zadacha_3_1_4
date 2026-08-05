package ru.senya.rest_controllers_zadacha_pp_3_1_4.service;

import org.springframework.stereotype.Service;
import ru.senya.rest_controllers_zadacha_pp_3_1_4.dao.UserDtoRepository;
import ru.senya.rest_controllers_zadacha_pp_3_1_4.dto.UserRequestDTO;
import ru.senya.rest_controllers_zadacha_pp_3_1_4.dto.UserResponseDTO;
import ru.senya.rest_controllers_zadacha_pp_3_1_4.mapper.UserMapper;
import ru.senya.rest_controllers_zadacha_pp_3_1_4.model.User;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class UserDtoService {

    private final UserService userService;
    private final UserMapper userMapper;
    private final UserDtoRepository userDtoRepository;

    public UserDtoService(UserDtoRepository userDtoRepository, UserService userService, UserMapper userMapper) {
        this.userDtoRepository = userDtoRepository;
        this.userService = userService;
        this.userMapper = userMapper;
    }

    public List<UserResponseDTO> getAllUsers() {
        List<UserResponseDTO> users = userDtoRepository.getAllUsers();
        List<Object[]> userRoles = userDtoRepository.getAllUserRoles();

        Map<Long, List<String>> rolesByUserId = new HashMap<>();

        for (Object[] row : userRoles) {
            Long userId = (Long) row[0];
            String roleName = (String) row[1];

            rolesByUserId
                    .computeIfAbsent(userId, key -> new ArrayList<>())
                    .add(roleName);
        }

        for (UserResponseDTO user : users) {
            user.setRoles(
                    rolesByUserId.getOrDefault(user.getId(), List.of())
            );
        }
        return users;
    }

    public UserResponseDTO getUserById(Long id) {
        UserResponseDTO dto = userDtoRepository.getUserById(id);
        List<String> roles = userDtoRepository.getRoleNamesByUserId(id);
        dto.setRoles(roles);
        return dto;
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
