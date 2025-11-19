package _27368.q3;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Scanner;

public class TaxAdminMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("27368==========================================");
        System.out.println("27368   TAX ADMINISTRATION SYSTEM");
        System.out.println("27368   Student ID: 27368");
        System.out.println("27368==========================================\n");

        try {
            System.out.println("27368Enter Entity Details:");
            System.out.print("ID: ");
            int id = Integer.parseInt(scanner.nextLine());
            LocalDateTime now = LocalDateTime.now();
            
            System.out.println("27368\nEnter Tax Authority Details:");
            System.out.print("Authority Name: ");
            String authorityName = scanner.nextLine();
            System.out.print("Region: ");
            String region = scanner.nextLine();
            System.out.print("Email: ");
            String email = scanner.nextLine();
            
            System.out.println("27368\nEnter Tax Category Details:");
            System.out.print("Category Name: ");
            String categoryName = scanner.nextLine();
            System.out.print("Rate (>0): ");
            double rate = Double.parseDouble(scanner.nextLine());
            System.out.print("Code (≥3 chars): ");
            String code = scanner.nextLine();
            
            System.out.println("27368\nEnter Taxpayer Details:");
            System.out.print("TIN (9 digits): ");
            String tin = scanner.nextLine();
            System.out.print("Taxpayer Name: ");
            String taxpayerName = scanner.nextLine();
            System.out.print("Address: ");
            String address = scanner.nextLine();
            
            System.out.println("27368\nEnter Employer Details:");
            System.out.print("Employer Name: ");
            String employerName = scanner.nextLine();
            System.out.print("Employer TIN (9 digits): ");
            String employerTIN = scanner.nextLine();
            System.out.print("Contact (10 digits): ");
            String contact = scanner.nextLine();
            
            System.out.println("27368\nEnter Employee Details:");
            System.out.print("Employee Name: ");
            String employeeName = scanner.nextLine();
            System.out.print("Salary (>0): ");
            double salary = Double.parseDouble(scanner.nextLine());
            System.out.print("Employee TIN (9 digits): ");
            String employeeTIN = scanner.nextLine();
            
            System.out.println("27368\nEnter Tax Declaration Details:");
            System.out.print("Declaration Month: ");
            String declarationMonth = scanner.nextLine();
            System.out.print("Total Income (≥0): ");
            double totalIncome = Double.parseDouble(scanner.nextLine());
            
            System.out.println("27368\nEnter Tax Assessment Details:");
            System.out.print("Assessment Date (YYYY-MM-DD): ");
            LocalDate assessmentDate = LocalDate.parse(scanner.nextLine());
            System.out.print("Assessed Tax (≥0): ");
            double assessedTax = Double.parseDouble(scanner.nextLine());
            
            System.out.println("27368\nEnter Payment Details:");
            System.out.print("Payment Date (YYYY-MM-DD): ");
            LocalDate paymentDate = LocalDate.parse(scanner.nextLine());
            System.out.print("Payment Amount (>0): ");
            double paymentAmount = Double.parseDouble(scanner.nextLine());
            
            System.out.println("27368\nEnter Tax Record Details:");
            System.out.print("Receipt Number: ");
            String receiptNo = scanner.nextLine();
            System.out.print("Total Tax: ");
            double totalTax = Double.parseDouble(scanner.nextLine());
            System.out.print("Credits: ");
            double credits = Double.parseDouble(scanner.nextLine());
            
            TaxRecord record = new TaxRecord(
                id, now, now, authorityName, region, email,
                categoryName, rate, code, tin, taxpayerName, address,
                employerName, employerTIN, contact, employeeName, salary, employeeTIN,
                declarationMonth, totalIncome, assessmentDate, assessedTax,
                paymentDate, paymentAmount, receiptNo, totalTax, credits
            );
            
            System.out.println("27368\n\n========== ALL INSERTED DATA ==========");
            System.out.println("27368ID: " + record.getId());
            System.out.println("27368Tax Authority: " + record.getAuthorityName() + " (" + record.getRegion() + ")");
            System.out.println("27368Email: " + record.getEmail());
            System.out.println("27368Tax Category: " + record.getCategoryName() + " (" + record.getCode() + ")");
            System.out.println("27368Rate: " + record.getRate() + "%");
            System.out.println("27368Taxpayer TIN: " + record.getTin());
            System.out.println("27368Taxpayer Name: " + record.getTaxpayerName());
            System.out.println("27368Address: " + record.getAddress());
            System.out.println("27368Employer: " + record.getEmployerName() + " (TIN: " + record.getEmployerTIN() + ")");
            System.out.println("27368Contact: " + record.getContact());
            System.out.println("27368Employee: " + record.getEmployeeName() + " (TIN: " + record.getEmployeeTIN() + ")");
            System.out.println("27368Salary: $" + record.getSalary());
            System.out.println("27368Declaration Month: " + record.getDeclarationMonth());
            System.out.println("27368Total Income: $" + record.getTotalIncome());
            System.out.println("27368Assessment Date: " + record.getAssessmentDate());
            System.out.println("27368Assessed Tax: $" + record.getAssessedTax());
            System.out.println("27368Payment Date: " + record.getPaymentDate());
            System.out.println("27368Payment Amount: $" + record.getPaymentAmount());
            System.out.println("27368Receipt No: " + record.getReceiptNo());
            System.out.println("27368Total Tax: $" + record.getTotalTax());
            System.out.println("27368Credits: $" + record.getCredits());
            
            double computedTax = record.computeTax();
            System.out.println("27368\n========== COMPUTED TAX ==========");
            System.out.println("27368Tax Payable: $" + String.format("%.2f", computedTax));
            System.out.println("27368Formula: (Salary × Rate) - Credits");
            System.out.println("27368Calculation: ($" + record.getSalary() + " × " + record.getRate() + "%) - $" + record.getCredits() + " = $" + String.format("%.2f", computedTax));
            System.out.println("27368==================================\n");
            
        } catch (Exception e) {
            System.out.println("27368Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            scanner.close();
        }
    }
}

