package com.business.project.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "Customer_info")
@NamedQueries({
        @NamedQuery(
                name = "CustomerEntity.existsByEmail",
                query = "SELECT COUNT(c) FROM CustomerEntity c WHERE LOWER(c.email) = LOWER(:email)"
        ),
        @NamedQuery(
                name = "CustomerEntity.existsByPhone",
                query = "SELECT COUNT(c) FROM CustomerEntity c WHERE c.phoneNumber = :phone"
        ),
        @NamedQuery(
                name = "CustomerEntity.existsByGst",
                query = "SELECT COUNT(c) FROM CustomerEntity c WHERE c.gstNumber = :gst"
        ),
        @NamedQuery(
                name = "CustomerEntity.existsByName",
                query = "SELECT COUNT(c) FROM CustomerEntity c WHERE LOWER(c.customerName) = LOWER(:customerName)"
        ),
        @NamedQuery(
                name = "CustomerEntity.existsByNameAndType",
                query = "SELECT COUNT(c) FROM CustomerEntity c WHERE LOWER(c.customerName) = LOWER(:customerName) AND LOWER(c.customerType) = LOWER(:customerType)"
        )
})
public class CustomerEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String customerName;
    private String customerType;
    private String email;
    private String phoneNumber;
    private String gstNumber;
    private String country;
    private String state;
    private String city;
    private String pincode;
    private String billingAddress;
    private String shippingAddress;
    private String paymentMode;
}

