package com.business.project.utity.imple;

import com.business.project.utity.EmailIntigration;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;


@Component
public class EmailIntigrationimple implements EmailIntigration {
    @Autowired
    private JavaMailSender javaMailSender;
    @Override
    public void sendOtp(String to, String otp) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("saik03414@gmail.com");
        message.setTo(to);
        message.setSubject("Your one time OTP");
        message.setText("your one time pass dont  share this with anyone : "+otp);
        javaMailSender.send(message);
    }
}
