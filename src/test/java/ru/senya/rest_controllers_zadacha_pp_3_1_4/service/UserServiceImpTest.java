package ru.senya.rest_controllers_zadacha_pp_3_1_4.service;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import ru.senya.rest_controllers_zadacha_pp_3_1_4.dao.FakeRoleDao;
import ru.senya.rest_controllers_zadacha_pp_3_1_4.dao.FakeUserDao;
import ru.senya.rest_controllers_zadacha_pp_3_1_4.model.Role;
import ru.senya.rest_controllers_zadacha_pp_3_1_4.model.User;

import java.util.List;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;


class UserServiceImpTest {

    @Test
    public void getListUsers_shouldReturnListUsers() {

        FakeRoleDao fakeRoleDao = new FakeRoleDao();
        RoleServiceImp roleServiceImp = new RoleServiceImp(fakeRoleDao);

        FakeUserDao fakeUserDao = new FakeUserDao();
        PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

        UserServiceImp userServiceImp = new UserServiceImp(passwordEncoder, fakeUserDao, roleServiceImp);

        Role role = new Role();
        role.setId(1L);
        role.setName("ROLE ADMIN");
        fakeRoleDao.saveRole(role);

        User user = new User();
        user.setId(1L);
        user.setName("Dron");
        user.setSurname("Dronio");
        user.setAge(33);
        user.setEmail("@mail.ru");
        user.setPassword("123456");
        user.setRoles(Set.of(role));
        fakeUserDao.saveUser(user);


        List<User> result = userServiceImp.listUsers();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getId()).isEqualTo(1L);
        assertThat(result.get(0).getName()).isEqualTo("Dron");
        assertThat(result.get(0).getSurname()).isEqualTo("Dronio");
        assertThat(result.get(0).getAge()).isEqualTo(33);
        assertThat(result.get(0).getEmail()).isEqualTo("@mail.ru");
        assertThat(result.get(0).getPassword()).isEqualTo("123456");
        assertThat(result.get(0).getRoles()).contains(role);
    }

    @Test
    public void saveUser_shouldSaveUser() {
        FakeRoleDao fakeRoleDao = new FakeRoleDao();
        RoleServiceImp roleServiceImp = new RoleServiceImp(fakeRoleDao);

        FakeUserDao fakeUserDao = new FakeUserDao();
        PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

        UserServiceImp userServiceImp = new UserServiceImp(passwordEncoder, fakeUserDao, roleServiceImp);

        Role role = new Role();
        role.setId(1L);
        role.setName("ROLE ADMIN");
        fakeRoleDao.saveRole(role);

        User user = new User();
        user.setId(1L);
        user.setName("Dron");
        user.setSurname("Dronio");
        user.setAge(33);
        user.setEmail("@mail.ru");
        user.setPassword("123456");
        user.setRoles(Set.of(role));

        userServiceImp.saveUser(user, List.of(role.getId()));

        assertThat(fakeUserDao.listUsers()).contains(user);
    }

    @Test
    public void updateUser_shouldUpdateUser() {

        FakeRoleDao fakeRoleDao = new FakeRoleDao();
        RoleServiceImp roleServiceImp = new RoleServiceImp(fakeRoleDao);

        FakeUserDao fakeUserDao = new FakeUserDao();
        PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

        UserServiceImp userServiceImp = new UserServiceImp(passwordEncoder, fakeUserDao, roleServiceImp);

        Role role = new Role();
        role.setId(1L);
        role.setName("ROLE ADMIN");
        fakeRoleDao.saveRole(role);

        User user = new User();
        user.setId(1L);
        user.setName("Dron");
        user.setSurname("Dronio");
        user.setAge(33);
        user.setEmail("@mail.ru");
        user.setPassword("123456");
        user.setRoles(Set.of(role));
        fakeUserDao.saveUser(user);

        user.setName("Alex");
        user.setSurname("Alexov");
        user.setAge(40);
        user.setEmail("@newmail.ru");

        userServiceImp.updateUser(user, List.of(role.getId()));

        User result = fakeUserDao.findUserByID(1L);


        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getName()).isEqualTo("Alex");
        assertThat(result.getSurname()).isEqualTo("Alexov");
        assertThat(result.getAge()).isEqualTo(40);
        assertThat(result.getEmail()).isEqualTo("@newmail.ru");
        assertThat(result.getPassword()).isEqualTo("123456");
        assertThat(result.getRoles()).contains(role);
    }

    @Test
    public void deleteUser_shouldDeleteUser() {

        FakeRoleDao fakeRoleDao = new FakeRoleDao();
        RoleServiceImp roleServiceImp = new RoleServiceImp(fakeRoleDao);

        FakeUserDao fakeUserDao = new FakeUserDao();
        PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

        UserServiceImp userServiceImp = new UserServiceImp(passwordEncoder, fakeUserDao, roleServiceImp);

        Role role = new Role();
        role.setId(1L);
        role.setName("ROLE ADMIN");
        fakeRoleDao.saveRole(role);

        User user = new User();
        user.setId(1L);
        user.setName("Dron");
        user.setSurname("Dronio");
        user.setAge(33);
        user.setEmail("@mail.ru");
        user.setPassword("123456");
        user.setRoles(Set.of(role));

        fakeUserDao.saveUser(user);


        userServiceImp.deleteUser(user.getId());

        assertThat(fakeUserDao.listUsers().isEmpty());
        assertThat(fakeUserDao.findUserByID(1L)).isNull();
    }

    @Test
    public void findByEmail_shouldReturnEmailUser() {

        FakeRoleDao fakeRoleDao = new FakeRoleDao();
        RoleServiceImp roleServiceImp = new RoleServiceImp(fakeRoleDao);

        FakeUserDao fakeUserDao = new FakeUserDao();
        PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

        UserServiceImp userServiceImp = new UserServiceImp(passwordEncoder, fakeUserDao, roleServiceImp);

        Role role = new Role();
        role.setId(1L);
        role.setName("ROLE ADMIN");
        fakeRoleDao.saveRole(role);

        User user = new User();
        user.setId(1L);
        user.setName("Dron");
        user.setSurname("Dronio");
        user.setAge(33);
        user.setEmail("@mail.ru");
        user.setPassword("123456");
        user.setRoles(Set.of(role));
        fakeUserDao.saveUser(user);


        User user1 = userServiceImp.findByEmail(user.getEmail());

        assertThat(user1).isNotNull();
        assertThat(user1).isEqualTo(user);

    }

    @Test
    public void findById_shouldReturnUserById() {

        FakeRoleDao fakeRoleDao = new FakeRoleDao();
        RoleServiceImp roleServiceImp = new RoleServiceImp(fakeRoleDao);

        FakeUserDao fakeUserDao = new FakeUserDao();
        PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

        UserServiceImp userServiceImp = new UserServiceImp(passwordEncoder, fakeUserDao, roleServiceImp);

        Role role = new Role();
        role.setId(1L);
        role.setName("ROLE ADMIN");
        fakeRoleDao.saveRole(role);

        User user = new User();
        user.setId(1L);
        user.setName("Dron");
        user.setSurname("Dronio");
        user.setAge(33);
        user.setEmail("@mail.ru");
        user.setPassword("123456");
        user.setRoles(Set.of(role));
        fakeUserDao.saveUser(user);


        User user1 = userServiceImp.findUserByID(user.getId());

        assertThat(user1).isNotNull();
        assertThat(user1).isEqualTo(user);

    }
}




