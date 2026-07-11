package ru.senya.rest_controllers_zadacha_pp_3_1_4.service;

import org.junit.jupiter.api.Test;
import ru.senya.rest_controllers_zadacha_pp_3_1_4.dao.FakeRoleDao;
import ru.senya.rest_controllers_zadacha_pp_3_1_4.model.Role;

import java.util.List;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;


class RoleServiceImpTest {


    @Test
    public void getAllRoles_shouldReturnRoles() {
        FakeRoleDao fakeRoleDao = new FakeRoleDao();
        RoleServiceImp roleServiceImp = new RoleServiceImp(fakeRoleDao);

        Role role = new Role();
        role.setId(1L);
        role.setName("ROLE ADMIN");
        fakeRoleDao.saveRole(role);

        List<Role> result = roleServiceImp.getAllRoles();

        assertThat(result).hasSize(1);
        assertThat(result).contains(role);


    }

    @Test
    public void saveRole_shouldSaveRole() {
        FakeRoleDao fakeRoleDao = new FakeRoleDao();
        RoleServiceImp roleServiceImp = new RoleServiceImp(fakeRoleDao);

        Role role = new Role();
        role.setId(1L);
        role.setName("ROLE ADMIN");

        roleServiceImp.saveRole(role);

        assertThat(fakeRoleDao.getAllRoles()).contains(role);

    }

    @Test
    public void findRoleById_shouldReturnRole() {
        FakeRoleDao fakeRoleDao = new FakeRoleDao();
        RoleServiceImp roleServiceImp = new RoleServiceImp(fakeRoleDao);

        Role role = new Role();
        role.setId(1L);
        role.setName("ROLE ADMIN");
        fakeRoleDao.saveRole(role);

        Role result = roleServiceImp.findRoleById(1L);

        assertThat(result).isEqualTo(role);

    }

    @Test
    public void findByNameRole_shouldReturnNameRole() {
        FakeRoleDao fakeRoleDao = new FakeRoleDao();
        RoleServiceImp roleServiceImp = new RoleServiceImp(fakeRoleDao);

        Role role = new Role();
        role.setId(1L);
        role.setName("ROLE ADMIN");
        fakeRoleDao.saveRole(role);

        Role result = roleServiceImp.findByNameRole("ROLE ADMIN");

        assertThat(result).isEqualTo(role);

    }
    @Test
    public void getRolesByIds_shouldReturnRoles() {
        FakeRoleDao fakeRoleDao = new FakeRoleDao();
        RoleServiceImp roleServiceImp = new RoleServiceImp(fakeRoleDao);

        Role role1 = new Role();
        role1.setId(1L);
        role1.setName("ROLE_ADMIN");
        fakeRoleDao.saveRole(role1);

        Role role2 = new Role();
        role2.setId(2L);
        role2.setName("ROLE_USER");
        fakeRoleDao.saveRole(role2);

        Set<Role> result = roleServiceImp.getRolesByIds(List.of(1L, 2L));

        assertThat(result).hasSize(2);
        assertThat(result).contains(role1, role2);
    }

}