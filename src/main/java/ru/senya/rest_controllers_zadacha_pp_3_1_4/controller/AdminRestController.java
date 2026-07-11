package ru.senya.rest_controllers_zadacha_pp_3_1_4.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.senya.rest_controllers_zadacha_pp_3_1_4.dto.UserRequestDTO;
import ru.senya.rest_controllers_zadacha_pp_3_1_4.dto.UserResponseDTO;
import ru.senya.rest_controllers_zadacha_pp_3_1_4.mapper.UserMapper;
import ru.senya.rest_controllers_zadacha_pp_3_1_4.model.User;
import ru.senya.rest_controllers_zadacha_pp_3_1_4.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/api/admin/users")

public class AdminRestController {

    private final UserService userService;
    private final UserMapper userMapper;

    public AdminRestController(UserService userService, UserMapper userMapper) {
        this.userService = userService;
        this.userMapper = userMapper;
    }

    @GetMapping
    public ResponseEntity<List<UserResponseDTO>> getAllUsers() {
        return ResponseEntity.ok(
                userService.listUsers().stream().map(user -> userMapper.toResponseDTO(user)).toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO> getUserById(@PathVariable Long id) {
        User user = userService.findUserByID(id);
        return ResponseEntity.ok(userMapper.toResponseDTO(user));
    }

    @PostMapping
    public ResponseEntity <UserResponseDTO> createUser(@RequestBody UserRequestDTO requestDTO) {
        User user = userMapper.toEntity(requestDTO);
        userService.saveUser(user, requestDTO.getRolesId());
        return ResponseEntity.status(HttpStatus.CREATED).body(userMapper.toResponseDTO(user));

    }

    @PutMapping("/{id}")
    public ResponseEntity <UserResponseDTO> updateUser(@PathVariable Long id,
                                      @RequestBody UserRequestDTO requestDTO) {
        User user = userMapper.toEntity(requestDTO);
        user.setId(id);
        userService.updateUser(user, requestDTO.getRolesId());
        return ResponseEntity.ok(userMapper.toResponseDTO(user));

    }

    @DeleteMapping("/{id}")
    public ResponseEntity <Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();

    }
}
