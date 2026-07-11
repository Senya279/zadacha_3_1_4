package ru.senya.rest_controllers_zadacha_pp_3_1_4.mapper;

import org.junit.jupiter.api.Test;
import ru.senya.rest_controllers_zadacha_pp_3_1_4.dto.UserResponseDTO;
import ru.senya.rest_controllers_zadacha_pp_3_1_4.model.Role;
import ru.senya.rest_controllers_zadacha_pp_3_1_4.model.User;

import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

class UserMapperTest {

    private final UserMapper userMapper = new UserMapper();

    @Test
    void toResponseDTO_shouldMapUserToDto() {
        Role role = new Role();
        role.setName("ROLE_ADMIN");

        User user = new User();
        user.setId(1L);
        user.setName("Bob");
        user.setSurname("Bobi");
        user.setAge(34);
        user.setEmail("@mail");
        user.setRoles(Set.of(role));

        UserResponseDTO responseDTO = userMapper.toResponseDTO(user);

        assertThat(responseDTO.getId()).isEqualTo(1L);
        assertThat(responseDTO.getName()).isEqualTo("Bob");
        assertThat(responseDTO.getSurname()).isEqualTo("Bobi");
        assertThat(responseDTO.getAge()).isEqualTo(34);
        assertThat(responseDTO.getEmail()).isEqualTo("@mail");
        assertThat(responseDTO.getRoles()).containsExactly("ROLE_ADMIN");
    }
}