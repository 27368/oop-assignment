package _27368.q3;

import java.time.LocalDate;
import java.time.LocalDateTime;

public final class TaxRecord extends Payment {
    private String receiptNo;
    private double totalTax;
    private double credits;

    public TaxRecord(int id, LocalDateTime createdDate, LocalDateTime updatedDate,
                     String authorityName, String region, String email,
                     String categoryName, double rate, String code,
                     String tin, String taxpayerName, String address,
                     String employerName, String employerTIN, String contact,
                     String employeeName, double salary, String employeeTIN,
                     String declarationMonth, double totalIncome,
                     LocalDate assessmentDate, double assessedTax,
                     LocalDate paymentDate, double paymentAmount,
                     String receiptNo, double totalTax, double credits) {
        super(id, createdDate, updatedDate, authorityName, region, email,
              categoryName, rate, code, tin, taxpayerName, address,
              employerName, employerTIN, contact, employeeName, salary, employeeTIN,
              declarationMonth, totalIncome, assessmentDate, assessedTax,
              paymentDate, paymentAmount);
        this.receiptNo = receiptNo;
        this.totalTax = totalTax;
        this.credits = credits;
    }

    public String getReceiptNo() {
        return receiptNo;
    }

    public void setReceiptNo(String receiptNo) {
        this.receiptNo = receiptNo;
    }

    public double getTotalTax() {
        return totalTax;
    }

    public void setTotalTax(double totalTax) {
        this.totalTax = totalTax;
    }

    public double getCredits() {
        return credits;
    }

    public void setCredits(double credits) {
        this.credits = credits;
    }

    public double computeTax() {
        double salary = getSalary();
        double rate = getRate();
        double taxPayable = (salary * rate / 100) - credits;
        return Math.max(0, taxPayable); // Ensure non-negative
    }
}

