package _27368.q6;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Payroll extends Allowance {
    private double grossSalary;
    private double totalDeductions;
    private double netSalary;

    public Payroll(int id, LocalDateTime createdDate, LocalDateTime updatedDate,
                   String orgName, String orgCode, String rssbNumber, String contactEmail,
                   String deptName, String deptCode, String managerName,
                   String employeeID, String fullName, String position, double baseSalary, boolean rssbRegistered,
                   int month, int year, LocalDate startDate, LocalDate endDate,
                   double basicPay, double transportAllowance, double housingAllowance,
                   double rssbContribution, double payeTax, double loanDeduction,
                   double overtimeHours, double overtimeRate, double bonus,
                   double grossSalary, double totalDeductions, double netSalary) {
        super(id, createdDate, updatedDate, orgName, orgCode, rssbNumber, contactEmail,
              deptName, deptCode, managerName, employeeID, fullName, position, baseSalary, rssbRegistered,
              month, year, startDate, endDate, basicPay, transportAllowance, housingAllowance,
              rssbContribution, payeTax, loanDeduction, overtimeHours, overtimeRate, bonus);
        
        // Calculate gross salary = basic + allowances
        double calculatedGross = basicPay + transportAllowance + housingAllowance + 
                                (overtimeHours * overtimeRate) + bonus;
        
        // Calculate total deductions
        double calculatedDeductions = rssbContribution + payeTax + loanDeduction;
        
        // Calculate net salary = gross - deductions
        double calculatedNet = calculatedGross - calculatedDeductions;
        
        if (Math.abs(grossSalary - calculatedGross) > 0.01) {
            throw new IllegalArgumentException("Gross salary must equal basic + allowances");
        }
        if (Math.abs(totalDeductions - calculatedDeductions) > 0.01) {
            throw new IllegalArgumentException("Total deductions must equal sum of all deductions");
        }
        if (Math.abs(netSalary - calculatedNet) > 0.01) {
            throw new IllegalArgumentException("Net salary must equal gross - deductions");
        }
        
        this.grossSalary = grossSalary;
        this.totalDeductions = totalDeductions;
        this.netSalary = netSalary;
    }

    public double getGrossSalary() {
        return grossSalary;
    }

    public void setGrossSalary(double grossSalary) {
        this.grossSalary = grossSalary;
    }

    public double getTotalDeductions() {
        return totalDeductions;
    }

    public void setTotalDeductions(double totalDeductions) {
        this.totalDeductions = totalDeductions;
    }

    public double getNetSalary() {
        return netSalary;
    }

    public void setNetSalary(double netSalary) {
        this.netSalary = netSalary;
    }
}

