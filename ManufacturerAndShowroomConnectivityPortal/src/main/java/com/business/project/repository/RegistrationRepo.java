package com.business.project.repository;

import com.business.project.entity.RegistrationEntity;

public interface RegistrationRepo {
    boolean save(RegistrationEntity registrationEntity);
    boolean existsByEmailOrPhone(String email, String phoneNumber);
    RegistrationEntity findByEmailOrPhone(String emailOrPhone);
    boolean updateUser(RegistrationEntity entity);
}
