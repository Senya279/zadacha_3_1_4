package ru.senya.rest_controllers_zadacha_pp_3_1_4.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ru.senya.rest_controllers_zadacha_pp_3_1_4.dto.UserResponseDTO;
import ru.senya.rest_controllers_zadacha_pp_3_1_4.model.User;

import java.util.List;

public interface UserDtoRepository extends JpaRepository<User,Long> {

    @Query("""
            SELECT new ru.senya.rest_controllers_zadacha_pp_3_1_4.dto.UserResponseDTO(u.id,
                                                                                      u.name,
                                                                                      u.surname,
                                                                                      u.age,
                                                                                      u.email)
            FROM User u
            WHERE u.id = :id
                                                                                                                                                                             
            """)
    UserResponseDTO getUserById(@Param("id") Long id);

    @Query("""
       SELECT r.name
       FROM User u
       JOIN u.roles r
       WHERE u.id = :id
       """)
    List<String> getRoleNamesByUserId(@Param("id") Long id);

    @Query("""
       SELECT new ru.senya.rest_controllers_zadacha_pp_3_1_4.dto.UserResponseDTO(
           u.id,
           u.name,
           u.surname,
           u.age,
           u.email
       )
       FROM User u
       """)
    List<UserResponseDTO> getAllUsers();

    @Query("""
       SELECT u.id, r.name
       FROM User u
       JOIN u.roles r
       """)
    List<Object[]> getAllUserRoles();
}
