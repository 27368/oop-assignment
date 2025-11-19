package _27368.q4;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Scanner;

public class ProcurementMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("27368==========================================");
        System.out.println("27368   PROCUREMENT MANAGEMENT SYSTEM");
        System.out.println("27368   Student ID: 27368");
        System.out.println("27368==========================================\n");

        try {
            System.out.println("27368Enter Entity Details:");
            System.out.print("ID: ");
            int id = Integer.parseInt(scanner.nextLine());
            LocalDateTime now = LocalDateTime.now();
            
            System.out.println("27368\nEnter Organization Details:");
            System.out.print("Organization Name: ");
            String orgName = scanner.nextLine();
            System.out.print("Address: ");
            String address = scanner.nextLine();
            System.out.print("Contact Email: ");
            String contactEmail = scanner.nextLine();
            
            System.out.println("27368\nEnter Department Details:");
            System.out.print("Department Name: ");
            String deptName = scanner.nextLine();
            System.out.print("Department Code (alphanumeric, ≥3 chars): ");
            String deptCode = scanner.nextLine();
            
            System.out.println("27368\nEnter Supplier Details:");
            System.out.print("Supplier Name: ");
            String supplierName = scanner.nextLine();
            System.out.print("Supplier TIN (9 digits): ");
            String supplierTIN = scanner.nextLine();
            System.out.print("Contact (10 digits): ");
            String contact = scanner.nextLine();
            
            System.out.println("27368\nEnter Product Details:");
            System.out.print("Product Name: ");
            String productName = scanner.nextLine();
            System.out.print("Unit Price (>0): ");
            double unitPrice = Double.parseDouble(scanner.nextLine());
            System.out.print("Quantity (≥0): ");
            int quantity = Integer.parseInt(scanner.nextLine());
            
            System.out.println("27368\nEnter Purchase Order Details:");
            System.out.print("PO Number: ");
            String poNumber = scanner.nextLine();
            System.out.print("Order Date (YYYY-MM-DD): ");
            LocalDate orderDate = LocalDate.parse(scanner.nextLine());
            System.out.print("Total Amount (>0): ");
            double totalAmount = Double.parseDouble(scanner.nextLine());
            
            System.out.println("27368\nEnter Delivery Details:");
            System.out.print("Delivery Date (YYYY-MM-DD): ");
            LocalDate deliveryDate = LocalDate.parse(scanner.nextLine());
            System.out.print("Delivered By: ");
            String deliveredBy = scanner.nextLine();
            
            System.out.println("27368\nEnter Inspection Details:");
            System.out.print("Inspector Name: ");
            String inspectorName = scanner.nextLine();
            System.out.print("Status (Passed/Failed): ");
            String status = scanner.nextLine();
            System.out.print("Remarks: ");
            String remarks = scanner.nextLine();
            
            System.out.println("27368\nEnter Invoice Details:");
            System.out.print("Invoice Number: ");
            String invoiceNo = scanner.nextLine();
            System.out.print("Invoice Amount (>0): ");
            double invoiceAmount = Double.parseDouble(scanner.nextLine());
            
            System.out.println("27368\nEnter Procurement Report Details:");
            System.out.print("Report Date (YYYY-MM-DD): ");
            LocalDate reportDate = LocalDate.parse(scanner.nextLine());
            System.out.print("Summary: ");
            String summary = scanner.nextLine();
            
            ProcurementReport report = new ProcurementReport(
                id, now, now, orgName, address, contactEmail,
                deptName, deptCode, supplierName, supplierTIN, contact,
                productName, unitPrice, quantity, poNumber, orderDate, totalAmount,
                deliveryDate, deliveredBy, inspectorName, status, remarks,
                invoiceNo, invoiceAmount, reportDate, summary
            );
            
            System.out.println("27368\n\n========== ALL INSERTED DATA ==========");
            System.out.println("27368ID: " + report.getId());
            System.out.println("27368Organization: " + report.getOrgName());
            System.out.println("27368Address: " + report.getAddress());
            System.out.println("27368Contact Email: " + report.getContactEmail());
            System.out.println("27368Department: " + report.getDeptName() + " (" + report.getDeptCode() + ")");
            System.out.println("27368Supplier: " + report.getSupplierName() + " (TIN: " + report.getSupplierTIN() + ")");
            System.out.println("27368Contact: " + report.getContact());
            System.out.println("27368Product: " + report.getProductName());
            System.out.println("27368Unit Price: $" + report.getUnitPrice());
            System.out.println("27368Quantity: " + report.getQuantity());
            System.out.println("27368PO Number: " + report.getPoNumber());
            System.out.println("27368Order Date: " + report.getOrderDate());
            System.out.println("27368Total Amount: $" + report.getTotalAmount());
            System.out.println("27368Delivery Date: " + report.getDeliveryDate());
            System.out.println("27368Delivered By: " + report.getDeliveredBy());
            System.out.println("27368Inspector: " + report.getInspectorName());
            System.out.println("27368Status: " + report.getStatus());
            System.out.println("27368Remarks: " + report.getRemarks());
            System.out.println("27368Invoice No: " + report.getInvoiceNo());
            System.out.println("27368Invoice Amount: $" + report.getInvoiceAmount());
            System.out.println("27368Report Date: " + report.getReportDate());
            System.out.println("27368Summary: " + report.getSummary());
            
            double total = report.calculateTotal();
            System.out.println("27368\n========== CALCULATED TOTAL ==========");
            System.out.println("27368Total of All Invoice Amounts: $" + String.format("%.2f", total));
            System.out.println("27368======================================\n");
            
        } catch (Exception e) {
            System.out.println("27368Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            scanner.close();
        }
    }
}

