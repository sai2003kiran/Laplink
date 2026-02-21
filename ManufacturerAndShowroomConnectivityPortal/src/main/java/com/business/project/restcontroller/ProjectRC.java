package com.business.project.restcontroller;

import com.business.project.dto.RegistrationDto;
import com.business.project.service.RegistrationService;
import org.apache.commons.io.IOUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;

@RestController
@RequestMapping("/")
public class ProjectRC {

    @Autowired
    RegistrationService registrationService;


    @PostMapping("RegisterUser")
    public ResponseEntity<String> registerUser(@Valid RegistrationDto registrationDto, BindingResult result) {
        if (result.hasErrors()) {
            return ResponseEntity.badRequest().body("Validation failed: " + result.getAllErrors());
        }

        System.out.println(registrationDto);
        String message = registrationService.saveUser(registrationDto);

        if (message.equals("User already exists")) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(message);
        } else if (message.equals("User registered successfully")) {
            return ResponseEntity.ok(message);
        } else {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(message);
        }
    }

    // ✅ NEW METHOD: Upload/Update User Image
    @PostMapping("updateUserImage")
    public ResponseEntity<String> updateUserImage(
            @RequestParam("emailOrPhone") String emailOrPhone,
            @RequestParam("userImage") MultipartFile userImage
    ) {
        String message = registrationService.updateUserImage(emailOrPhone, userImage);
        if (message.equals("User not found")) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(message);
        } else if (message.equals("Image updated successfully")) {
            return ResponseEntity.ok(message);
        } else {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(message);
        }
    }

    // ✅ NEW METHOD: Display Image
    @GetMapping("getImage/{fileName}")
    public void getImage(@PathVariable String fileName, HttpServletResponse response) {
        try {
            File file = new File(System.getProperty("java.io.tmpdir") + "/user-images/" + fileName);
            if (!file.exists()) {
                file = new File(System.getProperty("java.io.tmpdir") + "/user-images/defaultUserImg.jpeg");
            }

            FileInputStream fis = new FileInputStream(file);
            BufferedInputStream bis = new BufferedInputStream(fis);
            ServletOutputStream os = response.getOutputStream();
            IOUtils.copy(bis, os);
            response.flushBuffer();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

