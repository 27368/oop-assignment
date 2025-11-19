package _27368.q1;

import java.time.LocalDate;
import java.time.LocalDateTime;

public final class StockReport extends Inventory {
    private LocalDate reportDate;
    private String remarks;

    public StockReport(int id, LocalDateTime createdDate, LocalDateTime updatedDate,
                       String warehouseName, String location, String contactNumber,
                       String categoryName, String categoryCode,
                       String supplierName, String supplierEmail, String supplierPhone,
                       String productName, double unitPrice, int stockLimit,
                       int quantityAvailable, int reorderLevel,
                       java.time.LocalDate purchaseDate, int purchasedQuantity, String supplierNamePurchase,
                       java.time.LocalDate saleDate, int soldQuantity, String customerName,
                       int totalItems, double stockValue,
                       LocalDate reportDate, String remarks) {
        super(id, createdDate, updatedDate, warehouseName, location, contactNumber,
              categoryName, categoryCode, supplierName, supplierEmail, supplierPhone,
              productName, unitPrice, stockLimit, quantityAvailable, reorderLevel,
              purchaseDate, purchasedQuantity, supplierNamePurchase,
              saleDate, soldQuantity, customerName, totalItems, stockValue);
        this.reportDate = reportDate;
        this.remarks = remarks;
    }

    public LocalDate getReportDate() {
        return reportDate;
    }

    public void setReportDate(LocalDate reportDate) {
        this.reportDate = reportDate;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public void generateReport() {
        System.out.println("27368\n========== STOCK REPORT ==========");
        System.out.println("27368Report Date: " + reportDate);
        System.out.println("27368Warehouse: " + getWarehouseName());
        System.out.println("27368Location: " + getLocation());
        System.out.println("27368Product: " + getProductName());
        System.out.println("27368Category: " + getCategoryName() + " (" + getCategoryCode() + ")");
        System.out.println("27368Supplier: " + getSupplierName());
        System.out.println("27368Unit Price: $" + String.format("%.2f", getUnitPrice()));
        System.out.println("27368Quantity Available: " + getQuantityAvailable());
        System.out.println("27368Total Items in Inventory: " + getTotalItems());
        System.out.println("27368Total Stock Value: $" + String.format("%.2f", getStockValue()));
        System.out.println("27368Total Purchased: " + getPurchasedQuantity());
        System.out.println("27368Total Sold: " + getSoldQuantity());
        System.out.println("27368Remaining Stock: " + (getQuantityAvailable() - getSoldQuantity()));
        System.out.println("27368Remarks: " + remarks);
        System.out.println("27368===================================\n");
    }

    @Override
    public String toString() {
        return super.toString() + ", StockReport{reportDate=" + reportDate + 
               ", remarks='" + remarks + "'}";
    }
}

