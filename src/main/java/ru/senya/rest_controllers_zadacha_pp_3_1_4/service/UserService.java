package ru.senya.rest_controllers_zadacha_pp_3_1_4.service;

import ru.senya.rest_controllers_zadacha_pp_3_1_4.model.User;

import java.util.List;

public interface UserService {
    List<User> listUsers();

    User findUserByID(Long id);

    void saveUser(User user, List<Long> rolesId);

    void updateUser(User user, List<Long> rolesId);

    void deleteUser(Long id);

    User findByEmail(String email);

}
