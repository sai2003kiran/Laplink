package com.business.project.controller;
import com.business.project.dto.RegistrationDto;
import com.business.project.service.UsersViewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class UsersViewController {

    @Autowired
    private UsersViewService service;

    // ✅ View all USERS (role = 'USER')
    @GetMapping("viewUsers")
    public String getAllUsers(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "1") int size,
            Model model) {

        List<RegistrationDto> allUsers = service.fetchAllUsers();
        int totalUsers = allUsers.size();
        int totalPages = (int) Math.ceil((double) totalUsers / size);

        int startIndex = (page - 1) * size;
        int endIndex = Math.min(startIndex + size, totalUsers);

        List<RegistrationDto> pageList = allUsers.subList(startIndex, endIndex);

        model.addAttribute("users", pageList);
        model.addAttribute("totalUsers", totalUsers);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", totalPages);
        model.addAttribute("startIndex", startIndex + 1);
        model.addAttribute("endIndex", endIndex);

        return "UsersView";
    }

    // ✅ Show edit form
    @GetMapping("editUser")
    public String editUser(@RequestParam("id") Long id, Model model) {
        RegistrationDto user = service.fetchUserById(id);
        model.addAttribute("user", user);
        return "editUser"; // editUser.jsp
    }

    // ✅ Handle update
    @PostMapping("updateUser")
    public String updateUser(
            @ModelAttribute RegistrationDto updatedUser,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "1") int size,
            Model model) {

        // Update user info
        service.updateUser(updatedUser);

        // Refresh user list after update
        List<RegistrationDto> allUsers = service.fetchAllUsers();
        int totalUsers = allUsers.size();
        int totalPages = (int) Math.ceil((double) totalUsers / size);
        int startIndex = (page - 1) * size;
        int endIndex = Math.min(startIndex + size, totalUsers);
        List<RegistrationDto> pageList = allUsers.subList(startIndex, endIndex);

        model.addAttribute("users", pageList);
        model.addAttribute("totalUsers", totalUsers);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", totalPages);
        model.addAttribute("startIndex", startIndex + 1);
        model.addAttribute("endIndex", endIndex);
        model.addAttribute("successMessage", "User updated successfully!");

        return "UsersView";
    }

    // ✅ Delete user
    @GetMapping("deleteUser")
    public String deleteUser(@RequestParam("id") Long id,
                             @RequestParam(defaultValue = "1") int page,
                             @RequestParam(defaultValue = "1") int size,
                             RedirectAttributes redirectAttributes) {

        service.deleteUserById(id);

        redirectAttributes.addFlashAttribute("successMessage", "User deleted successfully!");
        return "redirect:/viewUsers?page=" + page + "&size=" + size;
    }
}
