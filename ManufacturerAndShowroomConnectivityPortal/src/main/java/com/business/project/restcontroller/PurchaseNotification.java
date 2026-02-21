package com.business.project.restcontroller;
import com.business.project.service.PurchaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/")
@ResponseBody
public class PurchaseNotification {
    @Autowired
    private PurchaseService purchaseService;

    @PostMapping("/notification-count")
    @ResponseBody
    public String getPendingCount() {
        int count = purchaseService.getPendingPurchases().size();
        return String.valueOf(count);
    }
}
