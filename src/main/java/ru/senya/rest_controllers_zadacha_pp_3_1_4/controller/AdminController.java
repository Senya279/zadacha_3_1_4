package ru.senya.rest_controllers_zadacha_pp_3_1_4.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.senya.rest_controllers_zadacha_pp_3_1_4.model.User;
import ru.senya.rest_controllers_zadacha_pp_3_1_4.service.RoleService;
import ru.senya.rest_controllers_zadacha_pp_3_1_4.service.UserService;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final UserService userService;
    private final RoleService roleService;

    public AdminController(UserService userService, RoleService roleService) {
        this.roleService = roleService;
        this.userService = userService;
    }

    @GetMapping(value = "")
    public String listUserMetod(Model model) {
        model.addAttribute("users", userService.listUsers());
        model.addAttribute("roles", roleService.getAllRoles());
        model.addAttribute("newUser",new User());
        return "index";
    }

    @PostMapping(value = "/save")
    public String saveUserPos(@ModelAttribute("user") User user,
                              @RequestParam(value = "rolesId") List<Long> rolesId) {
        userService.saveUser(user,rolesId);
        return "redirect:/admin";
    }

    @PostMapping(value = "/update")
    public String updateUserPos(@ModelAttribute("user") User user,
                                @RequestParam(value = "rolesId") List<Long> rolesId) {
        userService.updateUser(user,rolesId);
        return "redirect:/admin";
    }

    @PostMapping(value = "/delete")
    public String deleteUserPos(@RequestParam("id") Long id) {
        userService.deleteUser(id);
        return "redirect:/admin";
    }
}

