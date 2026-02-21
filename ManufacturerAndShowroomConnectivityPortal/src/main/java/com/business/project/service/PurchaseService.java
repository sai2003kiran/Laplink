package com.business.project.service;

import com.business.project.dto.PurchaseDto;
import com.business.project.entity.PurchaseOrderEntity;

import java.util.List;


public interface PurchaseService {
    boolean savePurchase(PurchaseDto dto);
    List<PurchaseOrderEntity> getAllPurchases();

    List<PurchaseOrderEntity> getPendingPurchases();

    boolean markAsApproved(long id);

    boolean markAsRejected(long id);

    PurchaseOrderEntity findById(long id);
}
