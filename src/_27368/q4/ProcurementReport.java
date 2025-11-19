package _27368.q4;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public final class ProcurementReport extends Invoice {
    private LocalDate reportDate;
    private String summary;
    private static List<Double> allInvoiceAmounts = new ArrayList<>();

    public ProcurementReport(int id, LocalDateTime createdDate, LocalDateTime updatedDate,
                             String orgName, String address, String contactEmail,
                             String deptName, String deptCode,
                             String supplierName, String supplierTIN, String contact,
                             String productName, double unitPrice, int quantity,
                             String poNumber, LocalDate orderDate, double totalAmount,
                             LocalDate deliveryDate, String deliveredBy,
                             String inspectorName, String status, String remarks,
                             String invoiceNo, double invoiceAmount,
                             LocalDate reportDate, String summary) {
        super(id, createdDate, updatedDate, orgName, address, contactEmail,
              deptName, deptCode, supplierName, supplierTIN, contact,
              productName, unitPrice, quantity, poNumber, orderDate, totalAmount,
              deliveryDate, deliveredBy, inspectorName, status, remarks,
              invoiceNo, invoiceAmount);
        this.reportDate = reportDate;
        this.summary = summary;
        allInvoiceAmounts.add(invoiceAmount);
    }

    public LocalDate getReportDate() {
        return reportDate;
    }

    public void setReportDate(LocalDate reportDate) {
        this.reportDate = reportDate;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public double calculateTotal() {
        return allInvoiceAmounts.stream().mapToDouble(Double::doubleValue).sum();
    }

    public static void addInvoiceAmount(double amount) {
        allInvoiceAmounts.add(amount);
    }
}

