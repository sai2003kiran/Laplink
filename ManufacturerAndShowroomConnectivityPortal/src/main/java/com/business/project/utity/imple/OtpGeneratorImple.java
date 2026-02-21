package com.business.project.utity.imple;

import com.business.project.utity.OtpGenerator;
import org.springframework.stereotype.Component;

import java.util.Random;


@Component
public class OtpGeneratorImple implements OtpGenerator {
    @Override
    public String generateOtp() {
        Random random = new Random();
        return String.format("%06d", random.nextInt(1000000));
    }
}
