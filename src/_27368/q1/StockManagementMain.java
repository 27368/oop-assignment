package _27368.q1;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Scanner;

public class StockManagementMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("27368==========================================");
        System.out.println("27368   STOCK MANAGEMENT SYSTEM");
        System.out.println("27368   Student ID: 27368");
        System.out.println("27368==========================================\n");

        try {
            System.out.println("27368Enter Entity Details:");
            System.out.print("ID: ");
            int id = Integer.parseInt(scanner.nextLine());
            LocalDateTime now = LocalDateTime.now();
            
            System.out.println("27368\nEnter Warehouse Details:");
            System.out.print("Warehouse Name: ");
            String warehouseName = scanner.nextLine();
            System.out.print("Location: ");
            String location = scanner.nextLine();
            System.out.print("Contact Number (10 digits): ");
            String contactNumber = scanner.nextLine();
            
            System.out.println("27368\nEnter Category Details:");
            System.out.print("Category Name: ");
            String categoryName = scanner.nextLine();
            System.out.print("Category Code (alphanumeric, ≥3 chars): ");
            String categoryCode = scanner.nextLine();
            
            System.out.println("27368\nEnter Supplier Details:");
            System.out.print("Supplier Name: ");
            String supplierName = scanner.nextLine();
            System.out.print("Supplier Email: ");
            String supplierEmail = scanner.nextLine();
            System.out.print("Supplier Phone (10 digits): ");
            String supplierPhone = scanner.nextLine();
            
            System.out.println("27368\nEnter Product Details:");
            System.out.print("Product Name: ");
            String productName = scanner.nextLine();
            System.out.print("Unit Price (>0): ");
            double unitPrice = Double.parseDouble(scanner.nextLine());
            System.out.print("Stock Limit (≥0): ");
            int stockLimit = Integer.parseInt(scanner.nextLine());
            
            System.out.println("27368\nEnter Stock Item Details:");
            System.out.print("Quantity Available (≥0): ");
            int quantityAvailable = Integer.parseInt(scanner.nextLine());
            System.out.print("Reorder Level (≥0): ");
            int reorderLevel = Integer.parseInt(scanner.nextLine());
            
            System.out.println("27368\nEnter Purchase Details:");
            System.out.print("Purchase Date (YYYY-MM-DD): ");
            LocalDate purchaseDate = LocalDate.parse(scanner.nextLine());
            System.out.print("Purchased Quantity (>0): ");
            int purchasedQuantity = Integer.parseInt(scanner.nextLine());
            System.out.print("Supplier Name: ");
            String supplierNamePurchase = scanner.nextLine();
            
            System.out.println("27368\nEnter Sale Details:");
            System.out.print("Sale Date (YYYY-MM-DD): ");
            LocalDate saleDate = LocalDate.parse(scanner.nextLine());
            System.out.print("Sold Quantity (>0): ");
            int soldQuantity = Integer.parseInt(scanner.nextLine());
            System.out.print("Customer Name: ");
            String customerName = scanner.nextLine();
            
            System.out.println("27368\nEnter Inventory Details:");
            System.out.print("Total Items (≥0): ");
            int totalItems = Integer.parseInt(scanner.nextLine());
            System.out.print("Stock Value (≥0): ");
            double stockValue = Double.parseDouble(scanner.nextLine());
            
            System.out.println("27368\nEnter Stock Report Details:");
            System.out.print("Report Date (YYYY-MM-DD): ");
            LocalDate reportDate = LocalDate.parse(scanner.nextLine());
            System.out.print("Remarks: ");
            String remarks = scanner.nextLine();
            
            StockReport report = new StockReport(
                id, now, now, warehouseName, location, contactNumber,
                categoryName, categoryCode, supplierName, supplierEmail, supplierPhone,
                productName, unitPrice, stockLimit, quantityAvailable, reorderLevel,
                purchaseDate, purchasedQuantity, supplierNamePurchase,
                saleDate, soldQuantity, customerName, totalItems, stockValue,
                reportDate, remarks
            );
            
            System.out.println("27368\n\n========== ALL INSERTED DATA ==========");
            System.out.println("27368" + report.toString());
            System.out.println("27368\n");
            
            report.generateReport();
            
        } catch (Exception e) {
            System.out.println("27368Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            scanner.close();
        }
    }
}

