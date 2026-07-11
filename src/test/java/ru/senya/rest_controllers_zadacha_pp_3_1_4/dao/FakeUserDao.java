package ru.senya.rest_controllers_zadacha_pp_3_1_4.dao;

import ru.senya.rest_controllers_zadacha_pp_3_1_4.model.User;

import java.util.ArrayList;
import java.util.List;

public class FakeUserDao implements UserDao {

    private final List<User> users = new ArrayList<>();

    @Override
    public List<User> listUsers() {
        return users;
    }

    @Override
    public User findUserByID(Long id) {
        return users.stream()
                .filter(user -> user.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public void saveUser(User user) {
        users.add(user);
    }

    @Override
    public void updateUser(User user) {
        deleteUser(user.getId());
        users.add(user);

    }

    @Override
    public void deleteUser(Long id) {
        users.removeIf(user -> user.getId().equals(id));

    }

    @Override
    public User findByEmail(String username) {
        return users.stream()
                .filter(user -> user.getEmail().equals(username))
                .findFirst()
                .orElse(null);
    }
}
