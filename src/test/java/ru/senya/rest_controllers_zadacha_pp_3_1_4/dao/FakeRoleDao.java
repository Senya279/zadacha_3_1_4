package ru.senya.rest_controllers_zadacha_pp_3_1_4.dao;

import ru.senya.rest_controllers_zadacha_pp_3_1_4.model.Role;

import java.util.ArrayList;
import java.util.List;

public class FakeRoleDao implements RoleDao {

    private final List<Role> roles = new ArrayList<>();

    @Override
    public void saveRole(Role role) {
        roles.add(role);
    }
    @Override
    public Role findRoleById(Long id) {
        return roles.stream()
                .filter(role -> role.getId().equals(id))
                .findFirst().orElse(null);
    }
    @Override
    public List<Role> getAllRoles() {
        return roles;

    }
    @Override
    public Role findByNameRole(String name) {
        return roles.stream()
                .filter(role -> role.getName().equals(name))
                .findFirst()
                .orElse(null);

    }


}
