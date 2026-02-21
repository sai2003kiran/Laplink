package com.business.project.service.imple;

import com.business.project.dto.RegistrationDto;
import com.business.project.entity.RegistrationEntity;
import com.business.project.repository.RegistrationRepo;
import com.business.project.service.RegistrationService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.UUID;

@Service
public class RegistrationServiceImple implements RegistrationService {

    @Autowired
    RegistrationRepo registrationRepo;

    @Autowired
    private BCryptPasswordEncoder bCryptPasswordEncoder;

    private final String uploadDir = System.getProperty("java.io.tmpdir") + "/user-images";

    @Override
    public String saveUser(RegistrationDto registrationDto) {
        try {
            // Check if email or phone already exists
            boolean exists = registrationRepo.existsByEmailOrPhone(
                    registrationDto.getEmail(), registrationDto.getPhoneNumber()
            );
            if (exists) {
                return "User already exists";
            }

            // Create new entity
            RegistrationEntity registrationEntity = new RegistrationEntity();
            BeanUtils.copyProperties(registrationDto, registrationEntity);

            // Encode password with BCrypt before saving
            if (registrationDto.getPassword() != null && !registrationDto.getPassword().isEmpty()) {
                String encoded = bCryptPasswordEncoder.encode(registrationDto.getPassword());
                registrationEntity.setPassword(encoded);
            }

            // Handle file upload robustly
            MultipartFile file = registrationDto.getUserImage();
            if (file != null && !file.isEmpty()) {
                File dir = new File(uploadDir);
                if (!dir.exists() && !dir.mkdirs()) {
                    return "Unable to create upload directory";
                }

                String original = StringUtils.cleanPath(file.getOriginalFilename());
                String unique = System.currentTimeMillis() + "_" + UUID.randomUUID().toString();
                String fileName = unique + (original.isEmpty() ? "" : "_" + original);

                File destination = new File(dir, fileName);
                file.transferTo(destination);

                registrationEntity.setUserImageName(fileName);
            } else {
                // set default image name used by `getImage` fallback
                registrationEntity.setUserImageName("defaultUserImg.jpeg");
            }

            // Save entity using repository (boolean return expected)
            boolean saved = registrationRepo.save(registrationEntity);
            if (saved) {
                return "User registered successfully";
            } else {
                return "Error occurred while saving user";
            }
        } catch (Exception e) {
            e.printStackTrace();
            return "Error occurred while saving user";
        }
    }
    @Override
    public RegistrationEntity findByEmailOrPhone(String emailOrPhone) {
        return registrationRepo.findByEmailOrPhone(emailOrPhone);
    }

    @Override
    public String updateUserImage(String emailOrPhone, MultipartFile userImage) {
        try {
            RegistrationEntity entity = registrationRepo.findByEmailOrPhone(emailOrPhone);
            if (entity == null) {
                return "User not found";
            }

            if (userImage != null && !userImage.isEmpty()) {
                File dir = new File(uploadDir);
                if (!dir.exists()) dir.mkdirs();

                String fileName = userImage.getOriginalFilename();
                File destination = new File(dir, fileName);
                userImage.transferTo(destination);

                entity.setUserImageName(fileName);
                registrationRepo.updateUser(entity);
                return "Image updated successfully";
            } else {
                return "No image provided";
            }
        } catch (Exception e) {
            e.printStackTrace();
            return "Error while updating image";
        }
    }

}