package com.business.project.service;

import com.business.project.dto.RegistrationDto;

import java.util.List;

public interface UsersViewService {
    List<RegistrationDto> fetchAllUsers();
    RegistrationDto fetchUserById(Long id);
    void updateUser(RegistrationDto dto);
    boolean deleteUserById(Long id);
}
