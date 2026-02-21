package com.business.project.service;

import com.business.project.entity.PurchaseOrderEntity;

public interface InvoiceService {
    byte[] generateInvoicePDF(PurchaseOrderEntity purchase);
    void sendInvoiceEmail(PurchaseOrderEntity purchase, byte[] pdfBytes);
}
