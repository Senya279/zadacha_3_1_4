package ru.senya.rest_controllers_zadacha_pp_3_1_4.dao;

import ru.senya.rest_controllers_zadacha_pp_3_1_4.model.User;

import java.util.List;

public interface UserDao {
    List<User> listUsers();

    User findUserByID(Long id);

    void saveUser(User user);

    void updateUser(User user);

    void deleteUser(Long id);

    User findByEmail (String username);
}
