package com.business.project.repository;

import com.business.project.entity.PurchaseOrderEntity;

import java.util.List;

public interface PurchaseRepo {
    boolean save(PurchaseOrderEntity entity);
    List<PurchaseOrderEntity> findAll();

    List<PurchaseOrderEntity> findPendingOrders();

    boolean markAsApproved(long id);

    boolean markAsRejected(long id);
    PurchaseOrderEntity findById(long id);
}
