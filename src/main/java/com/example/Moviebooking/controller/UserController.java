package com.example.Moviebooking.controller;



import com.example.Moviebooking.model.User;
import com.example.Moviebooking.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Show registration form
    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("user", new User());
        return "register";  // register.html
    }

    // Process user registration
    @PostMapping("/register")
    public String registerUser(@ModelAttribute("user") User user, Model model) {
        if (userService.existsByUsername(user.getUsername())) {
            model.addAttribute("error", "Username already exists");
            return "register";
        }

        userService.registerUser(user);
        return "redirect:/login?registerSuccess";
    }

    // Login page (handled by Spring Security)
    @GetMapping("/login")
    public String loginPage() {
        return "login"; // login.html
    }

    // User profile page
    @GetMapping("/profile")
    public String profilePage(Authentication authentication, Model model) {
        if (authentication == null) {
            return "redirect:/login";
        }

        String username = authentication.getName();
        User user = userService.getUserByUsername(username);
        model.addAttribute("user", user);
        return "profile"; // profile.html
    }

    // Update profile
    @PostMapping("/profile/update")
    public String updateProfile(@ModelAttribute("user") User updatedUser, Authentication authentication) {
        if (authentication == null) {
            return "redirect:/login";
        }

        userService.updateUserProfile(updatedUser);
        return "redirect:/profile?success";
    }
}

