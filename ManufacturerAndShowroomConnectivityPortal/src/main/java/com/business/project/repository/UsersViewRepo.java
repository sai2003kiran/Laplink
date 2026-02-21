package com.business.project.repository;

import com.business.project.entity.RegistrationEntity;

import java.util.List;

public interface UsersViewRepo {
    List<RegistrationEntity> getAllUsers();
    RegistrationEntity getUserById(Long id);
    boolean deleteUser(Long id);
    void saveOrUpdate(RegistrationEntity entity);

}

