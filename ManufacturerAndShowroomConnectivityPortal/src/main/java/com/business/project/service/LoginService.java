package com.business.project.service;

import com.business.project.dto.LoginDto;
import org.springframework.ui.Model;

public interface LoginService {
    String loginUser(LoginDto loginDto, Model model);
}
