package com.business.project.service.imple;

import com.business.project.entity.PurchaseOrderEntity;
import com.business.project.service.InvoiceService;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;

import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;
import javax.servlet.ServletContext;
import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class InvoiceServiceImpl implements InvoiceService {

    @Autowired
    private JavaMailSender mailSender;

    @Autowired
    private ServletContext servletContext;
    // ✅ Company constants – change as per your business
    private static final String COMPANY_NAME = "LapLink Technologies Pvt Ltd";
    private static final String COMPANY_ADDR_1 = "No. 21, Cottonpet Main Street";
    private static final String COMPANY_ADDR_2 = "Bengaluru - 560053, Karnataka, India";
    private static final String COMPANY_PHONE = "+91-98440 99551";
    private static final String COMPANY_EMAIL = "support@laplinktech.com";
    private static final String COMPANY_GSTIN = "29ABCDE1234F1Z5";

    // GST %
    private static final BigDecimal GST_RATE = new BigDecimal("0.18"); // 18 %
    private static final DecimalFormat MONEY = new DecimalFormat("#,##0.00");

    // =========================================================
    //              INVOICE PDF GENERATION
    // =========================================================
    @Override
    public byte[] generateInvoicePDF(PurchaseOrderEntity purchase) {

        ByteArrayOutputStream out = new ByteArrayOutputStream();

        try {
            Document document = new Document(PageSize.A4, 36, 36, 36, 36);
            PdfWriter.getInstance(document, out);
            document.open();

            // ----------------------------------------------
            // Fonts
            // ----------------------------------------------
            Font headerTitle = new Font(Font.FontFamily.HELVETICA, 22, Font.BOLD, new BaseColor(40, 40, 40));
            Font labelFont = new Font(Font.FontFamily.HELVETICA, 10, Font.BOLD, BaseColor.BLACK);
            Font normal = new Font(Font.FontFamily.HELVETICA, 10, Font.NORMAL, BaseColor.BLACK);
            Font small = new Font(Font.FontFamily.HELVETICA, 9, Font.NORMAL, BaseColor.GRAY);
            Font tableHeaderFont = new Font(Font.FontFamily.HELVETICA, 10, Font.BOLD, BaseColor.WHITE);
            Font rowFont = new Font(Font.FontFamily.HELVETICA, 9, Font.NORMAL, BaseColor.BLACK);

            // ----------------------------------------------
            // PREMIUM HEADER WITH LOGO + COMPANY
            // ----------------------------------------------
            PdfPTable header = new PdfPTable(2);
            header.setWidthPercentage(100);
            header.setWidths(new float[]{1.3f, 4f});

            // =====================================================
            //              FIXED LOGO LOADING (WORKING)
            // =====================================================
            try {
                // Absolute path (Windows)
                String logoPath = "F:/Community/ManufacturerAndShowroomConnectivityPortal/src/main/resources/static/images/company-logo.png";

                // iText 5 Image loading
                Image logo = Image.getInstance(logoPath);

                // Resize
                logo.scaleAbsolute(120, 120);

                // Wrap inside cell
                PdfPCell logoCell = new PdfPCell(logo, false);
                logoCell.setBorder(Rectangle.NO_BORDER);
                logoCell.setHorizontalAlignment(Element.ALIGN_LEFT);
                logoCell.setPadding(5);

                header.addCell(logoCell);

                System.out.println("✔ Logo loaded successfully from: " + logoPath);

            } catch (Exception e) {
                e.printStackTrace();
                PdfPCell empty = new PdfPCell(new Phrase(" "));
                empty.setBorder(Rectangle.NO_BORDER);
                header.addCell(empty);
            }

            PdfPCell company = new PdfPCell();
            company.setBorder(Rectangle.NO_BORDER);
            company.addElement(new Paragraph(COMPANY_NAME, headerTitle));
            company.addElement(new Paragraph(COMPANY_ADDR_1, small));
            company.addElement(new Paragraph(COMPANY_ADDR_2, small));
            company.addElement(new Paragraph("GSTIN: " + COMPANY_GSTIN, small));
            company.addElement(new Paragraph("Phone: " + COMPANY_PHONE + " | " + COMPANY_EMAIL, small));
            header.addCell(company);

            document.add(header);
            document.add(new Paragraph(" "));

            // ----------------------------------------------
            // INVOICE TITLE BAR
            // ----------------------------------------------
            PdfPTable titleTable = new PdfPTable(1);
            titleTable.setWidthPercentage(100);

            PdfPCell titleCell = new PdfPCell(
                    new Phrase("TAX INVOICE", new Font(Font.FontFamily.HELVETICA, 16, Font.BOLD, BaseColor.WHITE))
            );
            titleCell.setBackgroundColor(new BaseColor(33, 150, 243));
            titleCell.setHorizontalAlignment(Element.ALIGN_CENTER);
            titleCell.setPadding(10);
            titleTable.addCell(titleCell);

            document.add(titleTable);
            document.add(new Paragraph(" "));

            // ----------------------------------------------
            // INVOICE META INFO
            // ----------------------------------------------
            String invoiceNo = generateInvoiceNumber(purchase);
            String invoiceDate = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm"));

            PdfPTable info = new PdfPTable(2);
            info.setWidthPercentage(100);
            info.setWidths(new float[]{3, 3});

            PdfPCell leftInfo = new PdfPCell();
            leftInfo.setBorder(Rectangle.NO_BORDER);
            leftInfo.addElement(new Paragraph("Invoice Number: " + invoiceNo, normal));
            leftInfo.addElement(new Paragraph("Order ID: " + purchase.getId(), normal));
            info.addCell(leftInfo);

            PdfPCell rightInfo = new PdfPCell();
            rightInfo.setBorder(Rectangle.NO_BORDER);
            rightInfo.addElement(new Paragraph("Invoice Date: " + invoiceDate, normal));
            rightInfo.addElement(new Paragraph("Due Date: " + purchase.getOrderDueDate(), normal));
            info.addCell(rightInfo);

            document.add(info);
            document.add(new Paragraph(" "));

            // ----------------------------------------------
            // BILL TO SECTION
            // ----------------------------------------------
            PdfPTable billBox = new PdfPTable(1);
            billBox.setWidthPercentage(100);

            PdfPCell billHeader = new PdfPCell(new Phrase("BILL TO", labelFont));
            billHeader.setBackgroundColor(new BaseColor(240, 240, 255));
            billHeader.setPadding(6);
            billBox.addCell(billHeader);

            PdfPCell billBody = new PdfPCell();
            billBody.setPadding(8);
            billBody.addElement(new Paragraph(purchase.getCustomer().getCustomerName(), normal));
            billBody.addElement(new Paragraph(purchase.getCustomer().getBillingAddress(), small));
            billBody.addElement(new Paragraph(
                    purchase.getCustomer().getCity() + " - " + purchase.getCustomer().getPincode(),
                    small
            ));
            billBody.addElement(new Paragraph(
                    purchase.getCustomer().getState() + ", " + purchase.getCustomer().getCountry(),
                    small
            ));
            billBody.addElement(new Paragraph("Phone: " + purchase.getCustomer().getPhoneNumber(), small));
            billBody.addElement(new Paragraph("Email: " + purchase.getCustomer().getEmail(), small));
            billBody.addElement(new Paragraph("Customer GSTIN: " + purchase.getCustomer().getGstNumber(), small));

            billBox.addCell(billBody);
            document.add(billBox);

            document.add(new Paragraph(" "));

            // ----------------------------------------------
            // ITEMS TABLE (supports multiple items if you loop)
            // ----------------------------------------------
            PdfPTable itemTable = new PdfPTable(7);
            itemTable.setWidthPercentage(100);
            itemTable.setWidths(new float[]{0.7f, 3f, 1.4f, 1.4f, 1f, 1.3f, 1.7f});

            BaseColor headerBlue = new BaseColor(33, 150, 243);

            addTableHeader(itemTable, "S.No", tableHeaderFont, headerBlue);
            addTableHeader(itemTable, "Description", tableHeaderFont, headerBlue);
            addTableHeader(itemTable, "Make", tableHeaderFont, headerBlue);
            addTableHeader(itemTable, "Model", tableHeaderFont, headerBlue);
            addTableHeader(itemTable, "Qty", tableHeaderFont, headerBlue);
            addTableHeader(itemTable, "Unit Price (₹)", tableHeaderFont, headerBlue);
            addTableHeader(itemTable, "Amount (₹)", tableHeaderFont, headerBlue);

            // Currently single line item from PurchaseOrderEntity
            int qty = purchase.getOpeningBalance();
            BigDecimal unit = BigDecimal.valueOf(purchase.getOpeningValue());
            BigDecimal amount = unit.multiply(BigDecimal.valueOf(qty));

            addItemCell(itemTable, "1", rowFont);
            addItemCell(itemTable, purchase.getItemName(), rowFont);
            addItemCell(itemTable, purchase.getMake(), rowFont);
            addItemCell(itemTable, purchase.getModel(), rowFont);
            addItemCell(itemTable, String.valueOf(qty), rowFont);
            addItemCell(itemTable, MONEY.format(unit), rowFont);
            addItemCell(itemTable, MONEY.format(amount), rowFont);

            document.add(itemTable);

            document.add(new Paragraph(" "));

            // ----------------------------------------------
            // TOTALS BOX
            // ----------------------------------------------
            PdfPTable totals = new PdfPTable(2);
            totals.setWidthPercentage(40);
            totals.setHorizontalAlignment(Element.ALIGN_RIGHT);
            totals.setSpacingBefore(5f);

            BigDecimal subTotal = amount.setScale(2, RoundingMode.HALF_UP);
            BigDecimal gstAmt = subTotal.multiply(GST_RATE).setScale(2, RoundingMode.HALF_UP);
            BigDecimal grand = subTotal.add(gstAmt).setScale(2, RoundingMode.HALF_UP);

            addTotalCell(totals, "Sub Total:", subTotal);
            addTotalCell(totals, "GST (" + GST_RATE.multiply(new BigDecimal("100")).intValue() + "%):", gstAmt);
            addTotalCell(totals, "Grand Total:", grand);

            document.add(totals);

            document.add(new Paragraph(" "));
            Paragraph footer = new Paragraph(
                    "Goods once sold will not be taken back. For billing corrections, contact support within 24 hours.",
                    small
            );
            footer.setAlignment(Element.ALIGN_CENTER);
            document.add(footer);

            document.close();
            return out.toByteArray();

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // =========================================================
    //              EMAIL SENDING
    // =========================================================
    @Override
    public void sendInvoiceEmail(PurchaseOrderEntity purchase, byte[] pdfBytes) {
        String invoiceNo = generateInvoiceNumber(purchase);

        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);

            helper.setTo(purchase.getCustomer().getEmail());
            helper.setSubject("Invoice " + invoiceNo + " - Thank you for your purchase");
            helper.setText(
                    "Dear " + purchase.getCustomer().getCustomerName() + ",\n\n"
                            + "Thank you for your purchase from " + COMPANY_NAME + ".\n"
                            + "Please find your tax invoice attached with this email.\n\n"
                            + "Invoice No: " + invoiceNo + "\n"
                            + "Order ID  : " + purchase.getId() + "\n\n"
                            + "For any queries, feel free to contact us at " + COMPANY_EMAIL + ".\n\n"
                            + "Regards,\n"
                            + COMPANY_NAME,
                    false
            );

            helper.addAttachment("invoice_" + invoiceNo + ".pdf", new ByteArrayResource(pdfBytes));

            mailSender.send(message);
            System.out.println("✅ Invoice email sent successfully for " + invoiceNo);

        } catch (MessagingException e) {
            e.printStackTrace();
        }
    }

    // =========================================================
    //              HELPERS
    // =========================================================

    private String generateInvoiceNumber(PurchaseOrderEntity purchase) {
        String year = String.valueOf(LocalDateTime.now().getYear());
        return "INV-" + year + "-" + String.format("%06d", purchase.getId());
    }

    private void addTableHeader(PdfPTable table, String text, Font font, BaseColor bg) {
        PdfPCell cell = new PdfPCell(new Phrase(text, font));
        cell.setBackgroundColor(bg);
        cell.setPadding(6);
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
        table.addCell(cell);
    }

    private void addItemCell(PdfPTable table, String text, Font font) {
        PdfPCell cell = new PdfPCell(new Phrase(text, font));
        cell.setPadding(6);
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
        table.addCell(cell);
    }

    private void addTotalCell(PdfPTable table, String label, BigDecimal value) {
        Font labelFont = new Font(Font.FontFamily.HELVETICA, 10, Font.BOLD, BaseColor.BLACK);
        Font valueFont = new Font(Font.FontFamily.HELVETICA, 10, Font.NORMAL, BaseColor.BLACK);

        PdfPCell l = new PdfPCell(new Phrase(label, labelFont));
        l.setBorder(Rectangle.NO_BORDER);
        l.setHorizontalAlignment(Element.ALIGN_RIGHT);
        l.setPadding(4f);

        PdfPCell v = new PdfPCell(new Phrase("₹ " + MONEY.format(value), valueFont));
        v.setBorder(Rectangle.NO_BORDER);
        v.setHorizontalAlignment(Element.ALIGN_RIGHT);
        v.setPadding(4f);

        table.addCell(l);
        table.addCell(v);
    }
}