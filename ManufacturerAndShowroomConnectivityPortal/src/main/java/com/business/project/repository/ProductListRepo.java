package com.business.project.repository;

import com.business.project.dto.ProductListDto;
import com.business.project.entity.ProductListEntity;

import javax.validation.constraints.NotNull;
import java.util.List;

public interface ProductListRepo {
    void saveProducts(ProductListEntity product);

    ProductListEntity getById(Long id);

    List<ProductListEntity> findAllProductNames();

    boolean existsByProductName(String productName);
}
