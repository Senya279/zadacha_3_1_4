package ru.senya.rest_controllers_zadacha_pp_3_1_4.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.senya.rest_controllers_zadacha_pp_3_1_4.dao.RoleDao;
import ru.senya.rest_controllers_zadacha_pp_3_1_4.model.Role;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class RoleServiceImp implements RoleService {

    private final RoleDao roleDao;

    public RoleServiceImp(RoleDao roleDao) {
        this.roleDao = roleDao;
    }

    @Transactional
    @Override
    public void saveRole(Role role) {
        roleDao.saveRole(role);
    }

    @Transactional(readOnly = true)
    @Override
    public List<Role> getAllRoles() {
        return roleDao.getAllRoles();
    }

    @Transactional(readOnly = true)
    @Override
    public Role findRoleById(Long id) {
        return roleDao.findRoleById(id);
    }

    @Transactional(readOnly = true)
    @Override
    public Role findByNameRole(String name) {
        return roleDao.findByNameRole(name);
    }

    @Transactional(readOnly = true)
    @Override
    public Set<Role> getRolesByIds(List<Long> rolesId) {
        Set<Role> roles = new HashSet<>();
        for (Long id : rolesId) {
            roles.add(roleDao.findRoleById(id));
        }
        return roles;
    }
}

