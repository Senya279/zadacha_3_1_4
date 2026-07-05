package ru.senya.rest_controllers_zadacha_pp_3_1_4.dao;

import ru.senya.rest_controllers_zadacha_pp_3_1_4.model.Role;

import java.util.List;

public interface RoleDao {

    void saveRole(Role role);

    Role findRoleById(Long id);

    List<Role> getAllRoles();

    Role findByNameRole(String name);
}
