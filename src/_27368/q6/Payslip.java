package _27368.q6;

import java.time.LocalDate;
import java.time.LocalDateTime;

public final class Payslip extends Payroll {
    private String payslipNumber;
    private LocalDate issueDate;

    public Payslip(int id, LocalDateTime createdDate, LocalDateTime updatedDate,
                   String orgName, String orgCode, String rssbNumber, String contactEmail,
                   String deptName, String deptCode, String managerName,
                   String employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered,
                   int month, int year, LocalDate startDate, LocalDate endDate,
                   double basicPay, double transportAllowance, double housingAllowance,
                   double rssbContribution, double payeTax, double loanDeduction,
                   double overtimeHours, double overtimeRate, double bonus,
                   double grossSalary, double totalDeductions, double netSalary,
                   String payslipNumber, LocalDate issueDate) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail,
              deptName, deptCode, managerName, employeeID, fullName, position, baseSalary, rssbRegistered,
              month, year, startDate, endDate, basicPay, transportAllowance, housingAllowance,
              rssbContribution, payeTax, loanDeduction, overtimeHours, overtimeRate, bonus,
              grossSalary, totalDeductions, netSalary);
        this.payslipNumber = payslipNumber;
        this.issueDate = issueDate;
    }

    public String getPayslipNumber() {
        return payslipNumber;
    }

    public void setPayslipNumber(String payslipNumber) {
        this.payslipNumber = payslipNumber;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(LocalDate issueDate) {
        this.issueDate = issueDate;
    }

    public void generatePayslip() {
        System.out.println("27368\n==========================================");
        System.out.println("27368           PAYSLIP - RSSB SYSTEM");
        System.out.println("27368==========================================");
        System.out.println("27368Payslip Number: " + payslipNumber);
        System.out.println("27368Issue Date: " + issueDate);
        System.out.println("27368Organization: " + getOrgName() + " (" + getOrgCode() + ")");
        System.out.println("27368RSSB Number: " + getRssbNumber());
        System.out.println("27368Department: " + getDeptName() + " (" + getDeptCode() + ")");
        System.out.println("27368Manager: " + getManagerName());
        System.out.println("27368------------------------------------------");
        System.out.println("27368Employee ID: " + getEmployeeID());
        System.out.println("27368Full Name: " + getFullName());
        System.out.println("27368Position: " + getPosition());
        System.out.println("27368RSSB Registered: " + (isRssbRegistered() ? "Yes" : "No"));
        System.out.println("27368Pay Period: " + getMonth() + "/" + getYear());
        System.out.println("27368Period: " + getStartDate() + " to " + getEndDate());
        System.out.println("27368------------------------------------------");
        System.out.println("27368EARNINGS:");
        System.out.println("27368  Basic Pay:           $" + String.format("%.2f", getBasicPay()));
        System.out.println("27368  Transport Allowance: $" + String.format("%.2f", getTransportAllowance()));
        System.out.println("27368  Housing Allowance:   $" + String.format("%.2f", getHousingAllowance()));
        System.out.println("27368  Overtime (" + getOvertimeHours() + " hrs @ $" + 
                         String.format("%.2f", getOvertimeRate()) + "): $" + 
                         String.format("%.2f", getOvertimeHours() * getOvertimeRate()));
        System.out.println("27368  Bonus:               $" + String.format("%.2f", getBonus()));
        System.out.println("27368  Gross Salary:        $" + String.format("%.2f", getGrossSalary()));
        System.out.println("27368------------------------------------------");
        System.out.println("27368DEDUCTIONS:");
        System.out.println("27368  RSSB Contribution:  $" + String.format("%.2f", getRssbContribution()));
        System.out.println("27368  PAYE Tax:           $" + String.format("%.2f", getPayeTax()));
        System.out.println("27368  Loan Deduction:     $" + String.format("%.2f", getLoanDeduction()));
        System.out.println("27368  Total Deductions:   $" + String.format("%.2f", getTotalDeductions()));
        System.out.println("27368------------------------------------------");
        System.out.println("27368NET SALARY:           $" + String.format("%.2f", getNetSalary()));
        System.out.println("27368==========================================\n");
    }
}

