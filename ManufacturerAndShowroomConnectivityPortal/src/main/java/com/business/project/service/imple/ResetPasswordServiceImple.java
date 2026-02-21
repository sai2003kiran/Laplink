package com.business.project.service.imple;

import com.business.project.entity.RegistrationEntity;
import com.business.project.repository.LoginRepo;
import com.business.project.service.ResetPasswordService;
import com.business.project.utity.EmailIntigration;
import com.business.project.utity.OtpGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;


@Service
public class ResetPasswordServiceImple implements ResetPasswordService {
    @Autowired
    private LoginRepo loginRepo;

    @Autowired
    private OtpGenerator otpGenerator;

    @Autowired
    private EmailIntigration emailIntigration;

    @Autowired
    private BCryptPasswordEncoder bCryptPasswordEncoder;

    @Override
    public String sendOtp(String emailOrPhone) {

        if ( emailOrPhone==null){
            return "noEmailError";
        }
        String otp = otpGenerator.generateOtp();
        emailIntigration.sendOtp(emailOrPhone, otp);
        RegistrationEntity user = loginRepo.findByEmailOrPhone(emailOrPhone);
        user.setOtp(bCryptPasswordEncoder.encode(otp));
        boolean result =  loginRepo.updateUser(user);
        if (!result){
            return "dbError";
        }
        return "noError";
    }

    @Override
    public String verifyOtp(String emailOrPhone ,String inputOtp) {
        if (emailOrPhone == null || inputOtp==null ){
            return "noMailError";
        }
        RegistrationEntity user = loginRepo.findByEmailOrPhone(emailOrPhone);
        if (!bCryptPasswordEncoder.matches(inputOtp,user.getOtp())){
            return "misMatchError";
        }
        return "noError";
    }

    @Override
    public String resetPassword(String emailOrPhone, String password, String confirmPassword) {
        RegistrationEntity user = loginRepo.findByEmailOrPhone(emailOrPhone);
        if (user == null) {
            return "noMailError";
        }

        if (!password.equals(confirmPassword)) {
            return "passwordError";
        }
        // ✅ Update password and unlock account
        user.setPassword(bCryptPasswordEncoder.encode(password));
        user.setFailedAttempts(0);
        user.setLockTime(null); // ✅ Unlock the account after password reset
        boolean updated = loginRepo.updateUser(user);
        if (!updated) {
            return "dbError";
        }
        System.out.println("Password reset successful and account unlocked for user: " + user.getEmail());
        return "noError";
    }

}
