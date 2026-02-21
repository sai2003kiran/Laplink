package com.business.project.controller;

import com.business.project.dto.PurchaseDto;
import com.business.project.entity.PurchaseOrderEntity;
import com.business.project.service.CustomerService;
import com.business.project.service.InvoiceService;
import com.business.project.service.ProductListService;
import com.business.project.service.PurchaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;


@Controller
@RequestMapping("/")
public class PurchaseController {

    @Autowired
    private PurchaseService purchaseService;

    @Autowired
    private CustomerService customerService;

    @Autowired
    private InvoiceService invoiceService;

    @Autowired
    private ProductListService productGroupService;

    /**  Show Purchase Form */
    @GetMapping("/addPurchase")
    public String showPurchaseForm(Model model) {
        model.addAttribute("customers", customerService.findAllDebitCustomers()); // Only DEBIT customers
        model.addAttribute("productGroups", productGroupService.findAllProductNames()); // Only product_name
        model.addAttribute("purchaseDto", new PurchaseDto());
        return "purchase-form";
    }

    /**  Save Purchase */
    @PostMapping("/savePurchase")
    public String savePurchase(@ModelAttribute PurchaseDto dto, Model model) {

        boolean saved = purchaseService.savePurchase(dto);

        if (saved)
            model.addAttribute("message", "Order Saved Successfully as PENDING!");
        else
            model.addAttribute("error", "Failed to save purchase.");

        // return to same form page
        model.addAttribute("customers", customerService.findAllDebitCustomers());
        model.addAttribute("productGroups", productGroupService.findAllProductNames());

        return "purchase-form";
    }


    /** View All Purchases */
    @GetMapping("/viewPurchases")
    public String viewPurchases(Model model) {
        model.addAttribute("purchases", purchaseService.getAllPurchases());
        return "purchase-view";
    }   

    /** ✅ 1. Show Notification Page */
    @GetMapping("/notifications")
    public String showNotifications(Model model) {
        model.addAttribute("pendingOrders", purchaseService.getPendingPurchases());
        return "notification";  // --> notification.jsp
    }

    @PostMapping("/approvePurchase")
    public String approvePurchase(@RequestParam("id") long id) {
        purchaseService.markAsApproved(id);
        return "redirect:/notifications";
    }

    @PostMapping("/rejectPurchase")
    public String rejectPurchase(@RequestParam("id") long id) {
        purchaseService.markAsRejected(id);
        return "redirect:/notifications";
    }

    @GetMapping("/generateInvoice")
    public ResponseEntity<byte[]> generateInvoice(@RequestParam long id, HttpSession session) {

        PurchaseOrderEntity purchase = purchaseService.findById(id);

        if (purchase == null) {
            return ResponseEntity.notFound().build();
        }

        // Generate PDF bytes
        byte[] pdfBytes = invoiceService.generateInvoicePDF(purchase);

        // Send Email with PDF attachment
        invoiceService.sendInvoiceEmail(purchase, pdfBytes);

        // Also allow browser to download
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("attachment", "invoice_" + id + ".pdf");

        return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);
    }


}
