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

    private final RoleService roleService;

    public AdminController( RoleService roleService) {
        this.roleService = roleService;
    }

    @GetMapping(value = "")
    public String listUserMetod(Model model) {
        model.addAttribute("roles", roleService.getAllRoles());
        return "index";
    }
}

