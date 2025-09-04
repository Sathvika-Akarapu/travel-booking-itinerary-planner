package com.example.demo.Controller;

import com.example.demo.Entity.User;
import com.example.demo.Service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class UserController {

    @Autowired
    private UserService userService;

    // ✅ Show registration page
    @GetMapping("/users/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("user", new User());
        return "register"; // This should map to src/main/resources/templates/register.html
    }

    // ✅ Handle form submission for registration
    @PostMapping("/users/register")
    public String registerUser(@ModelAttribute("user") User user) {
    	userService.registerUser(user);
        return "redirect:/login"; // Redirect to login page after successful registration
    }

    // ✅ Show dashboard (if logged in)
    @GetMapping("/dashboard")
    public String showDashboard(HttpSession session, Model model) {
        User user = (User) session.getAttribute("loggedInUser");
        if (user == null) {
            return "redirect:/login";
        }
        model.addAttribute("user", user);
        return "dashboard"; // dashboard.html
    }
}
