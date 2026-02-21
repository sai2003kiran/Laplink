package com.business.project.service;

import com.business.project.dto.RegistrationDto;
import com.business.project.entity.RegistrationEntity;
import org.springframework.web.multipart.MultipartFile;

public interface RegistrationService {
    String saveUser(RegistrationDto registrationDto);
    RegistrationEntity findByEmailOrPhone(String emailOrPhone);
    String updateUserImage(String emailOrPhone, MultipartFile userImage);
}
