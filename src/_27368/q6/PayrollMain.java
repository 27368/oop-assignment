package _27368.q6;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Scanner;

public class PayrollMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("27368==========================================");
        System.out.println("27368   PAYROLL MANAGEMENT SYSTEM (RSSB)");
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
            System.out.print("Organization Code (≥3 chars): ");
            String orgCode = scanner.nextLine();
            System.out.print("RSSB Number (8 digits): ");
            String rssbNumber = scanner.nextLine();
            System.out.print("Contact Email: ");
            String contactEmail = scanner.nextLine();
            
            System.out.println("27368\nEnter Department Details:");
            System.out.print("Department Name: ");
            String deptName = scanner.nextLine();
            System.out.print("Department Code (≥3 chars): ");
            String deptCode = scanner.nextLine();
            System.out.print("Manager Name: ");
            String managerName = scanner.nextLine();
            
            System.out.println("27368\nEnter Employee Details:");
            System.out.print("Employee ID (≥1000): ");
            String employeeID = scanner.nextLine();
            System.out.print("Full Name: ");
            String fullName = scanner.nextLine();
            System.out.print("Position: ");
            String position = scanner.nextLine();
            System.out.print("Base Salary (>0): ");
            double baseSalary = Double.parseDouble(scanner.nextLine());
            System.out.print("RSSB Registered (true/false): ");
            boolean rssbRegistered = Boolean.parseBoolean(scanner.nextLine());
            
            System.out.println("27368\nEnter Payroll Period Details:");
            System.out.print("Month (1-12): ");
            int month = Integer.parseInt(scanner.nextLine());
            System.out.print("Year (≥2000): ");
            int year = Integer.parseInt(scanner.nextLine());
            System.out.print("Start Date (YYYY-MM-DD): ");
            LocalDate startDate = LocalDate.parse(scanner.nextLine());
            System.out.print("End Date (YYYY-MM-DD): ");
            LocalDate endDate = LocalDate.parse(scanner.nextLine());
            
            System.out.println("27368\nEnter Salary Structure Details:");
            System.out.print("Basic Pay (≥0): ");
            double basicPay = Double.parseDouble(scanner.nextLine());
            System.out.print("Transport Allowance (≥0): ");
            double transportAllowance = Double.parseDouble(scanner.nextLine());
            System.out.print("Housing Allowance (≥0): ");
            double housingAllowance = Double.parseDouble(scanner.nextLine());
            
            System.out.println("27368\nEnter Deduction Details:");
            double rssbContribution = basicPay * 0.05; // 5% of basic pay
            System.out.println("27368RSSB Contribution (auto-calculated as 5% of basic pay): $" + String.format("%.2f", rssbContribution));
            System.out.print("PAYE Tax (≥0): ");
            double payeTax = Double.parseDouble(scanner.nextLine());
            System.out.print("Loan Deduction (≥0): ");
            double loanDeduction = Double.parseDouble(scanner.nextLine());
            
            System.out.println("27368\nEnter Allowance Details:");
            System.out.print("Overtime Hours (≥0): ");
            double overtimeHours = Double.parseDouble(scanner.nextLine());
            System.out.print("Overtime Rate (≥0): ");
            double overtimeRate = Double.parseDouble(scanner.nextLine());
            System.out.print("Bonus (≥0): ");
            double bonus = Double.parseDouble(scanner.nextLine());
            
            // Calculate gross salary and deductions
            double grossSalary = basicPay + transportAllowance + housingAllowance + 
                               (overtimeHours * overtimeRate) + bonus;
            double totalDeductions = rssbContribution + payeTax + loanDeduction;
            double netSalary = grossSalary - totalDeductions;
            
            System.out.println("27368\nCalculated Values:");
            System.out.println("27368Gross Salary: $" + String.format("%.2f", grossSalary));
            System.out.println("27368Total Deductions: $" + String.format("%.2f", totalDeductions));
            System.out.println("27368Net Salary: $" + String.format("%.2f", netSalary));
            
            System.out.println("27368\nEnter Payslip Details:");
            System.out.print("Payslip Number: ");
            String payslipNumber = scanner.nextLine();
            System.out.print("Issue Date (YYYY-MM-DD): ");
            LocalDate issueDate = LocalDate.parse(scanner.nextLine());
            
            Payslip payslip = new Payslip(
                id, now, now, orgName, orgCode, rssbNumber, contactEmail,
                deptName, deptCode, managerName, employeeID, fullName, position, 
                baseSalary, rssbRegistered, month, year, startDate, endDate,
                basicPay, transportAllowance, housingAllowance,
                rssbContribution, payeTax, loanDeduction,
                overtimeHours, overtimeRate, bonus,
                grossSalary, totalDeductions, netSalary,
                payslipNumber, issueDate
            );
            
            System.out.println("27368\n\n========== ALL INSERTED DATA ==========");
            System.out.println("27368ID: " + payslip.getId());
            System.out.println("27368Organization: " + payslip.getOrgName() + " (" + payslip.getOrgCode() + ")");
            System.out.println("27368RSSB Number: " + payslip.getRssbNumber());
            System.out.println("27368Contact Email: " + payslip.getContactEmail());
            System.out.println("27368Department: " + payslip.getDeptName() + " (" + payslip.getDeptCode() + ")");
            System.out.println("27368Manager: " + payslip.getManagerName());
            System.out.println("27368Employee ID: " + payslip.getEmployeeID());
            System.out.println("27368Full Name: " + payslip.getFullName());
            System.out.println("27368Position: " + payslip.getPosition());
            System.out.println("27368Base Salary: $" + payslip.getBaseSalary());
            System.out.println("27368RSSB Registered: " + (payslip.isRssbRegistered() ? "Yes" : "No"));
            System.out.println("27368Pay Period: " + payslip.getMonth() + "/" + payslip.getYear());
            System.out.println("27368Period: " + payslip.getStartDate() + " to " + payslip.getEndDate());
            System.out.println("27368Basic Pay: $" + payslip.getBasicPay());
            System.out.println("27368Transport Allowance: $" + payslip.getTransportAllowance());
            System.out.println("27368Housing Allowance: $" + payslip.getHousingAllowance());
            System.out.println("27368RSSB Contribution: $" + payslip.getRssbContribution());
            System.out.println("27368PAYE Tax: $" + payslip.getPayeTax());
            System.out.println("27368Loan Deduction: $" + payslip.getLoanDeduction());
            System.out.println("27368Overtime Hours: " + payslip.getOvertimeHours());
            System.out.println("27368Overtime Rate: $" + payslip.getOvertimeRate());
            System.out.println("27368Bonus: $" + payslip.getBonus());
            System.out.println("27368Gross Salary: $" + payslip.getGrossSalary());
            System.out.println("27368Total Deductions: $" + payslip.getTotalDeductions());
            System.out.println("27368Net Salary: $" + payslip.getNetSalary());
            System.out.println("27368Payslip Number: " + payslip.getPayslipNumber());
            System.out.println("27368Issue Date: " + payslip.getIssueDate());
            
            payslip.generatePayslip();
            
        } catch (Exception e) {
            System.out.println("27368Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            scanner.close();
        }
    }
}

