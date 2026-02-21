package com.business.project.service;

public interface ResetPasswordService {
    String sendOtp(String emailOrPhone);

    String verifyOtp(String emailOrPhone, String otp);

    String resetPassword(String emailOrPhone, String newPassword, String confirmPassword);
}
