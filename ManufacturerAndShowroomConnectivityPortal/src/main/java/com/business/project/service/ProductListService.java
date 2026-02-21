package com.business.project.service;

import com.business.project.dto.ProductListDto;
import com.business.project.entity.ProductListEntity;

import java.util.List;

public interface ProductListService {
    void saveProduct(ProductListDto dto);
    ProductListEntity getById(Long productGroupId);
    List<ProductListEntity> findAllProductNames();
}
