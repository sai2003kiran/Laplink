package com.business.project.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "purchase_order")
@NamedQueries({
        @NamedQuery(name = "PurchaseOrderEntity.findPendingOrders",
                query = "SELECT p FROM PurchaseOrderEntity p WHERE p.status = 'PENDING'"),
        @NamedQuery(name = "PurchaseOrderEntity.markAsApproved",
                query = "UPDATE PurchaseOrderEntity p SET p.status = 'APPROVED' WHERE p.id = :id"),
        @NamedQuery(name = "PurchaseOrderEntity.markAsRejected",
                query = "UPDATE PurchaseOrderEntity p SET p.status = 'REJECTED' WHERE p.id = :id")
})
public class PurchaseOrderEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String voucherType;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private CustomerEntity customer;

    @ManyToOne
    @JoinColumn(name = "product_group_id")
    private ProductListEntity productGroup;

    private String make;
    private String model;
    private String productCode;
    private String itemName;
    private double openingValue;
    private int openingBalance;
    private double purchasePrice;
    private LocalDate orderDueDate;
    private String status; // default: Pending
}
