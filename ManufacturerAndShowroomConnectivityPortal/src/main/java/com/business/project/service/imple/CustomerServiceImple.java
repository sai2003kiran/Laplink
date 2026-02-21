package com.business.project.service.imple;

import com.business.project.dto.CustomerDto;
import com.business.project.entity.CustomerEntity;
import com.business.project.repository.CustomerRepo;
import com.business.project.service.CustomerService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CustomerServiceImple implements CustomerService {

    @Autowired
    private CustomerRepo repo;

    @Override
    public List<CustomerDto> fetchAllCustomers() {
        List<CustomerEntity> entities = repo.findAll();
        List<CustomerDto> dtos = new ArrayList<>();
        entities.forEach(entity -> {
            CustomerDto dto = new CustomerDto();
            BeanUtils.copyProperties(entity, dto);
            dtos.add(dto);
        });
        return dtos;
    }

    @Override
    public boolean existsByEmail(String email) {
        return repo.existsByEmail(email);
    }

    @Override
    public boolean existsByPhone(String phone) {
        return repo.existsByPhone(phone);
    }

    @Override
    public boolean existsByGst(String gst) {
        return repo.existsByGst(gst);
    }

    @Override
    public boolean existsByName(String customerName) {
        return repo.existsByName(customerName);
    }

    @Override
    public boolean existsByNameAndType(String customerName, String customerType) {
        return repo.existsByNameAndType(customerName, customerType);
    }


    @Override
    public CustomerDto fetchById(Long id) {
        CustomerEntity entity = repo.getById(id);
        CustomerDto dto = new CustomerDto();
        BeanUtils.copyProperties(entity, dto);
        return dto;
    }

    @Override
    public boolean saveCustomer(CustomerDto dto) {
        CustomerEntity entity = new CustomerEntity();
        BeanUtils.copyProperties(dto, entity);
        return repo.save(entity) != null;
    }

    @Override
    public void updateCustomer(CustomerDto dto) {
        CustomerEntity entity = repo.getById(dto.getId());
        if (entity != null) {
            BeanUtils.copyProperties(dto, entity);
            repo.save(entity);
        }
    }

    @Override
    public boolean deleteById(Long id) {
        return repo.deleteById(id);
    }

    @Override
    public List<CustomerEntity> findAllDebitCustomers() {
        return repo.findByType("Debitor");
    }

    @Override
    public CustomerEntity getById(Long customerId) {
        return repo.getById(customerId);
    }
}