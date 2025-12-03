package com.springpro.servesync.controller;


import com.springpro.servesync.dto.RegisterRequest;
import com.springpro.servesync.model.Role;
import com.springpro.servesync.model.User;
import com.springpro.servesync.repository.RoleRepository;
import com.springpro.servesync.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@Controller
public class AuthController {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(UserRepository userRepository,
                          RoleRepository roleRepository,
                          PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";  // templates/login.html
    }

    @GetMapping("/register")
    public String registerForm(Model model) {
        model.addAttribute("registerRequest", new RegisterRequest());
        return "register"; // templates/register.html
    }

    @PostMapping("/register")
    public String handleRegister(@Valid @ModelAttribute RegisterRequest registerRequest,
                                 BindingResult result,
                                 Model model) {

        if (result.hasErrors()) {
            return "register";
        }

        if (userRepository.findByUsername(registerRequest.getUsername()).isPresent()) {
            result.rejectValue("username", "error.username", "Username already in use");
            return "register";
        }

        // translate requested role into ROLE_*
        String roleName = "ROLE_" + registerRequest.getRole().toUpperCase();
        Role role = roleRepository.findByName(roleName)
                .orElseThrow(() -> new RuntimeException("Role not found: " + roleName));

        User user = new User();
        user.setUsername(registerRequest.getUsername());
        user.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
        user.setFullName(registerRequest.getFullName());
        user.setEmail(registerRequest.getEmail());
        user.setRoles(Set.of(role));

        userRepository.save(user);

        return "redirect:/login?registered";
    }
}
