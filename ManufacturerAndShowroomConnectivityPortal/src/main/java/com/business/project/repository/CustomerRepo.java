package com.business.project.repository;


import com.business.project.entity.CustomerEntity;

import java.util.List;

public interface CustomerRepo {
    boolean existsByEmail(String email);
    boolean existsByPhone(String phone);
    boolean existsByGst(String gst);
    boolean existsByName(String customerName);
    boolean existsByNameAndType(String customerName, String customerType);
    CustomerEntity save(CustomerEntity entity);
    List<CustomerEntity> findAll();
    CustomerEntity getById(Long id);
    boolean deleteById(Long id);
    List<CustomerEntity> findByType(String type);
}
