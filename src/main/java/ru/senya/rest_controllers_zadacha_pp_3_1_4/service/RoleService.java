package ru.senya.rest_controllers_zadacha_pp_3_1_4.service;

import ru.senya.rest_controllers_zadacha_pp_3_1_4.model.Role;

import java.util.List;

public interface RoleService {

    void saveRole(Role role);

    Role findRoleById(Long id);

    List <Role> getAllRoles();

    Role findByNameRole(String name);
}
