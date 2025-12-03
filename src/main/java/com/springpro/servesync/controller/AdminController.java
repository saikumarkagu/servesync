package com.springpro.servesync.controller;

import com.springpro.servesync.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminController {

    @Autowired
    private UserService UserService;

    @GetMapping("/admin/users")
    public String users(Model model) {
        model.addAttribute("users", UserService.getAllUsers());
        return "admin/users";  // loads templates/admin/users.html
    }
}
