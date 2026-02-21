package com.business.project.controller;


import com.business.project.dto.CustomerDto;
import com.business.project.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class CustomerController {

    @Autowired
    private CustomerService service;

    @GetMapping("/addCustomer")
    public String showAddCustomerPage() {
        return "addCustomer";
    }


    // ✅ View All Customer Profiles with Pagination
    @GetMapping("viewProfile")
    public String getAllProfiles(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            Model model) {

        List<CustomerDto> allCustomers = service.fetchAllCustomers();
        int totalCustomers = allCustomers.size();
        int totalPages = (int) Math.ceil((double) totalCustomers / size);

        int startIndex = (page - 1) * size;
        int endIndex = Math.min(startIndex + size, totalCustomers);

        List<CustomerDto> pageList = allCustomers.subList(startIndex, endIndex);

        model.addAttribute("listOfCustomers", pageList);
        model.addAttribute("totalCustomers", totalCustomers);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", totalPages);
        model.addAttribute("startIndex", startIndex + 1);
        model.addAttribute("endIndex", endIndex);

        return "CustomersView";  // ✅ Same JSP
    }

    // ✅ AJAX Duplicate Validation (Email, Phone, GST)
    @GetMapping("/checkDuplicate")
    @ResponseBody
    public boolean checkDuplicate(
            @RequestParam(required = false) String email,
            @RequestParam(required = false) String phone,
            @RequestParam(required = false) String gst,
            @RequestParam(required = false) String customerName,
            @RequestParam(required = false) String customerType) {

        // --- STEP 1: Check if same name but different type ---
        if (customerName != null && customerType != null) {
            boolean sameTypeExists = service.existsByNameAndType(customerName, customerType);
            boolean sameNameExists = service.existsByName(customerName);

            // If same name but different type → skip duplicate validation
            if (sameNameExists && !sameTypeExists) {
                return false;
            }
        }

        // --- STEP 2: Normal duplicate checks (one field at a time) ---
        if (email != null && service.existsByEmail(email)) {
            return true;
        }

        if (phone != null && service.existsByPhone(phone)) {
            return true;
        }

        if (gst != null && service.existsByGst(gst)) {
            return true;
        }

        return false;
    }


    // ✅ Get Single Customer Profile Details
    @GetMapping("getCustomerProfile")
    public String getCustomerById(@RequestParam("id") Long id, Model model) {
        CustomerDto customer = service.fetchById(id);
        model.addAttribute("customer", customer);
        return "customerDetail"; // ✅ JSP for single view
    }

    // ✅ Show Edit Form
    @GetMapping("editCustomer")
    public String editCustomer(@RequestParam("id") Long id, Model model) {
        CustomerDto customer = service.fetchById(id);
        model.addAttribute("customer", customer);
        return "editCustomer"; // ✅ editCustomer.jsp
    }

    @PostMapping("/saveCustomer")
    public String saveCustomer(@ModelAttribute("customer") CustomerDto dto, Model model) {
            boolean isSaved = service.saveCustomer(dto);
            if (isSaved) {
                model.addAttribute("successMsg", " Customer saved successfully!");
            } else {
                model.addAttribute("errorMsg", " Failed to save customer. Please try again.");
            }
            return "Admin";
    }

    // ✅ Handle Update Form Submission
    @PostMapping("updateCustomer")
    public String updateCustomer(
            @ModelAttribute CustomerDto updatedCustomer,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            Model model) {

        // Update the customer
        service.updateCustomer(updatedCustomer);

        // Recalculate pagination after update
        List<CustomerDto> allCustomers = service.fetchAllCustomers();
        int totalCustomers = allCustomers.size();
        int totalPages = (int) Math.ceil((double) totalCustomers / size);

        int startIndex = (page - 1) * size;
        int endIndex = Math.min(startIndex + size, totalCustomers);

        List<CustomerDto> pageList = allCustomers.subList(startIndex, endIndex);

        model.addAttribute("listOfCustomers", pageList);
        model.addAttribute("totalCustomers", totalCustomers);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", totalPages);
        model.addAttribute("startIndex", startIndex + 1);
        model.addAttribute("endIndex", endIndex);
        model.addAttribute("successMessage", "Customer updated successfully!");

        return "CustomersView";
    }

    // ✅ Delete Customer
    @GetMapping("deleteCustomer")
    public String deleteCustomer(
            @RequestParam("id") Long id,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            RedirectAttributes redirectAttributes) {

        // Delete customer
        service.deleteById(id);

        // Redirect to avoid resubmission
        redirectAttributes.addFlashAttribute("successMessage", "Customer deleted successfully!");
        return "redirect:/viewProfile?page=" + page + "&size=" + size;
    }
}


