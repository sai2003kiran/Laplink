package com.business.project.controller;

import com.business.project.service.ResetPasswordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ResetPasswordController {
    @Autowired
    ResetPasswordService resetPasswordService;

    @GetMapping("forgotPassword")
    public   String forgotPassword(){return "forgot";}

    @GetMapping("/resetPassword")
    public String showResetPasswordPage(String email, Model model) {
        model.addAttribute("email", email);
        return "resetPassword";
    }
    @PostMapping("SendOtp")
    public String sendOtp( String email , Model model){
        System.out.println("✅ sendOtp called for email: " + email);
        String  result = resetPasswordService.sendOtp(email);
        if(result.equals("noEmailError")){
            model.addAttribute("noEmailError","email doesn't exist");
        }
        if(result.equals("dbError")){
            model.addAttribute("dbError","server error");
        }

        model.addAttribute("email",email);
        System.out.println("sendOtp ended");
        return "forgot";

    }

    @PostMapping("verifyOtp")
    public String verifyOtp(String otp , String email,Model model){
        System.out.println("verifyotp started");
        String result = resetPasswordService.verifyOtp(email,otp);
        if(result.equals("noMailError")){
            model.addAttribute("noMailError","no mail");
            return "forgot";        }
        if (result.equals("misMatchError")){
            model.addAttribute("misMatchError","otp is invalid");
            return "forgot";
        }
        // ✅ pass email to reset page
        model.addAttribute("email", email);
        System.err.println(email);
        System.out.println("verifyotp ended");
        return "resetPassword";
    }

    @PostMapping("resetPassword")
    public String resetPassword(String emailOrPhone ,String newPassword , String confirmPassword, Model model){
        System.out.println("reset started");
        System.out.println("hidden email"+emailOrPhone);
        System.out.println("conform password"+confirmPassword);
        System.out.println("newpassword"+newPassword);
        String  result = resetPasswordService.resetPassword(emailOrPhone,newPassword, confirmPassword);
        if(result.equals("noMailError")){
            model.addAttribute("noMailError","no mail");
            return "resetPassword";        }
        if (result.equals("passwordError")){
            model.addAttribute("misMatchError","password doesn't match");
            return "resetPassword";
        }
        model.addAttribute("email", emailOrPhone);
        System.out.println("reset ended");
        return  "login";
    }

}
