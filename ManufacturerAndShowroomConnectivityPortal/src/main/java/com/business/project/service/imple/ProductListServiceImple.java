package com.business.project.service.imple;

import com.business.project.dto.ProductListDto;
import com.business.project.entity.ProductListEntity;
import com.business.project.repository.ProductListRepo;
import com.business.project.service.ProductListService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class ProductListServiceImple implements ProductListService {

    @Autowired
    private ProductListRepo productListRepo;

    @Override
    public void saveProduct(ProductListDto dto) {
        // Check if product name already exists
        boolean exists = productListRepo.existsByProductName(dto.getProductName());

        if (exists) {
            throw new RuntimeException(
                    "Product with name '" + dto.getProductName() + "' already exists"
            );
        }

        // Convert DTO → Entity
        ProductListEntity product = new ProductListEntity();
        BeanUtils.copyProperties(dto, product);

        // Save the entity, not the DTO
        productListRepo.saveProducts(product);
    }

    @Override
    public ProductListEntity getById(Long productGroupId) {
        return productListRepo.getById(productGroupId);
    }

    @Override
    public List<ProductListEntity> findAllProductNames() {
        return productListRepo.findAllProductNames();
    }
}
