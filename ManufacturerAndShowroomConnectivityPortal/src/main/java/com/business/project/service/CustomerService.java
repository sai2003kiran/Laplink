package com.business.project.service;

import com.business.project.dto.CustomerDto;
import com.business.project.entity.CustomerEntity;

import java.util.List;

public interface CustomerService {
    List<CustomerDto> fetchAllCustomers();
    CustomerDto fetchById(Long id);
    boolean saveCustomer(CustomerDto dto);
    void updateCustomer(CustomerDto dto);
    boolean deleteById(Long id);
    List<CustomerEntity> findAllDebitCustomers();
    CustomerEntity getById(Long customerId);
    boolean existsByEmail(String email);
    boolean existsByPhone(String phone);
    boolean existsByGst(String gst);
    boolean existsByName(String customerName);
    boolean existsByNameAndType(String customerName, String customerType);



}
