package com.business.project.service.imple;

import com.business.project.dto.PurchaseDto;
import com.business.project.entity.PurchaseOrderEntity;
import com.business.project.repository.PurchaseRepo;
import com.business.project.service.CustomerService;
import com.business.project.service.ProductListService;
import com.business.project.service.PurchaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PurchaseServiceImpl implements PurchaseService {

    @Autowired
    private PurchaseRepo purchaseRepo;

    @Autowired
    private CustomerService customerService;

    @Autowired
    private ProductListService productGroupService;

    @Override
    public boolean savePurchase(PurchaseDto dto) {

        PurchaseOrderEntity entity = new PurchaseOrderEntity();
        entity.setVoucherType(dto.getVoucherType());
        entity.setCustomer(customerService.getById(dto.getCustomerId()));
        entity.setProductGroup(productGroupService.getById(dto.getProductGroupId()));
        entity.setMake(dto.getMake());
        entity.setModel(dto.getModel());
        entity.setProductCode(dto.getProductCode());
        entity.setItemName(dto.getItemName());
        entity.setOpeningValue(dto.getOpeningValue());
        entity.setOpeningBalance(dto.getOpeningBalance());
        entity.setPurchasePrice(dto.getPurchasePrice());
        entity.setOrderDueDate(dto.getOrderDueDate());
        entity.setStatus("PENDING"); // default
        return purchaseRepo.save(entity);
    }
    @Override
    public List<PurchaseOrderEntity> getAllPurchases() {
        return purchaseRepo.findAll();
    }

    @Override
    public List<PurchaseOrderEntity> getPendingPurchases() {
        return purchaseRepo.findPendingOrders();
    }

    @Override
    public boolean markAsApproved(long id) {
        return purchaseRepo.markAsApproved(id);
    }

    @Override
    public boolean markAsRejected(long id) {
        return purchaseRepo.markAsRejected(id);
    }

    @Override
    public PurchaseOrderEntity findById(long id) {
        return purchaseRepo.findById(id);
    }

}
