package ru.senya.rest_controllers_zadacha_pp_3_1_4.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {

    @GetMapping (value = "/login")
    public String login() {
        return "login";
    }
}
