package com.business.project.repository;

import com.business.project.entity.AdminEntity;
import com.business.project.entity.RegistrationEntity;
import com.business.project.entity.UserEntity;

public interface LoginRepo {
    RegistrationEntity findByEmailOrPhone(String emailOrPhone);
    boolean saveAdmin(AdminEntity adminEntity);
    boolean saveUser(UserEntity userEntity);
    boolean updateUser(RegistrationEntity existingUser);
}
