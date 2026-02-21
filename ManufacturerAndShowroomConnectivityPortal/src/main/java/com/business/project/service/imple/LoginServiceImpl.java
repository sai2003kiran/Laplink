package com.business.project.service.imple;

import com.business.project.dto.LoginDto;
import com.business.project.entity.AdminEntity;
import com.business.project.entity.RegistrationEntity;
import com.business.project.entity.UserEntity;
import com.business.project.enums.Role;
import com.business.project.repository.LoginRepo;
import com.business.project.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Service
public class LoginServiceImpl implements LoginService {

    private static final int MAX_FAILED_ATTEMPTS = 3;

    @Autowired
    private LoginRepo loginRepo;

    @Autowired
    private BCryptPasswordEncoder bCryptPasswordEncoder;


    @Override
    public String loginUser(LoginDto loginDto, Model model) {
        String emailOrPhone = loginDto.getEmailOrPhone();
        String enteredPassword = loginDto.getPassword();

        RegistrationEntity user = loginRepo.findByEmailOrPhone(emailOrPhone);
        if (user == null) {
            return "User not found. Please register first.";
        }

        // Check if locked
        if (user.getLockTime() != null && LocalDateTime.now().isBefore(user.getLockTime())) {
            Duration remaining = Duration.between(LocalDateTime.now(), user.getLockTime());
            long hours = remaining.toHours();
            long minutes = remaining.toMinutes() % 60;
            return "Your account is locked. Try again after " + hours + "h " + minutes + "m.";
        }

        // Validate password
        if (!bCryptPasswordEncoder.matches(enteredPassword, user.getPassword())) {
            int attempts = user.getFailedAttempts() + 1;
            user.setFailedAttempts(attempts);

            if (attempts >= MAX_FAILED_ATTEMPTS) {
                user.setLockTime(LocalDateTime.now().plusHours(24));
                user.setFailedAttempts(0);
                loginRepo.updateUser(user);
                return "Too many failed attempts. Account locked for 24 hours.";
            } else {
                loginRepo.updateUser(user);
                return "Invalid password. Attempt " + attempts + " of 3.";
            }
        }

        // ✅ Reset attempts on success
        user.setFailedAttempts(0);
        user.setLockTime(null);
        loginRepo.updateUser(user);

        // ✅ Record login
        if (user.getRole() == Role.User) {
            UserEntity userEntity = new UserEntity();
            userEntity.setEmailOrPhoneNumber(user.getEmail() != null ? user.getEmail() : user.getPhoneNumber());
            userEntity.setPassword(user.getPassword());
            userEntity.setLoginDate(LocalDate.now());
            userEntity.setLoginTime(LocalTime.now());
            loginRepo.saveUser(userEntity);
        } else if (user.getRole() == Role.Admin) {
            AdminEntity adminEntity = new AdminEntity();
            adminEntity.setEmailOrPhoneNumber(user.getEmail() != null ? user.getEmail() : user.getPhoneNumber());
            adminEntity.setPassword(user.getPassword());
            adminEntity.setLoginDate(LocalDate.now());
            adminEntity.setLoginTime(LocalTime.now());
            loginRepo.saveAdmin(adminEntity);
        }

        // ✅ Return role result
        return user.getRole().toString().toUpperCase();
    }

}
