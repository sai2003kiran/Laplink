package com.business.project.controller;

import com.business.project.dto.LoginDto;
import com.business.project.entity.RegistrationEntity;
import com.business.project.service.LoginService;
import com.business.project.service.RegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpSession;
import javax.validation.Valid;

import static org.springframework.util.StringUtils.capitalize;

@Controller
public class LoginController {

    @Autowired
    private LoginService loginService;

    @Autowired
    private RegistrationService registrationService;

    @GetMapping("adminDashboard")
    public String adminDashboard() {
        return "Admin"; // your JSP page for admin
    }

    @GetMapping("userDashboard")
    public String userDashboard() {
        return "User"; // your JSP page for user
    }


    @GetMapping("/login")
    public String showLogin() {
        return "login";
    }

    @PostMapping("/loginUser")
    public String loginUser(@Valid @ModelAttribute LoginDto loginDto, Model model, HttpSession session) {
        String role = loginService.loginUser(loginDto, model);

        if (role.equalsIgnoreCase("ADMIN") || role.equalsIgnoreCase("USER")) {
            RegistrationEntity user = registrationService.findByEmailOrPhone(loginDto.getEmailOrPhone());
            if (user != null) {
                session.setAttribute("displayName", capitalize(user.getFristName() + user.getLastName()));
                session.setAttribute("userRole", role);
                session.setAttribute("emailOrPhone", loginDto.getEmailOrPhone());

                // ✅ Add this line — store image file name from DB
                session.setAttribute("profileImage", user.getUserImageName());
            }


            return role.equalsIgnoreCase("ADMIN") ? "Admin" : "User";
        }

        model.addAttribute("error", role);
        return "login";
    }

    // ✅ Logout
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }

}
