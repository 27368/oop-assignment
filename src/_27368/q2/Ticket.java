package _27368.q2;

import java.time.LocalDate;
import java.time.LocalDateTime;

public final class Ticket extends Payment {
    private String ticketNumber;
    private LocalDate issueDate;

    public Ticket(int id, LocalDateTime createdDate, LocalDateTime updatedDate,
                  String airportName, String code, String location,
                  String airlineName, String airlineCode, String contactEmail,
                  String flightNumber, String departure, String destination, double baseFare,
                  String pilotName, String licenseNumber, int experienceYears,
                  String crewName, String role, String shift,
                  String passengerName, int age, String gender, String contact,
                  LocalDate bookingDate, String seatNumber, String travelClass,
                  LocalDate paymentDate, String paymentMethod, double amountPaid,
                  String ticketNumber, LocalDate issueDate) {
        super(id, createdDate, updatedDate, airportName, code, location,
              airlineName, airlineCode, contactEmail,
              flightNumber, departure, destination, baseFare,
              pilotName, licenseNumber, experienceYears,
              crewName, role, shift,
              passengerName, age, gender, contact,
              bookingDate, seatNumber, travelClass,
              paymentDate, paymentMethod, amountPaid);
        this.ticketNumber = ticketNumber;
        this.issueDate = issueDate;
    }

    public String getTicketNumber() {
        return ticketNumber;
    }

    public void setTicketNumber(String ticketNumber) {
        this.ticketNumber = ticketNumber;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(LocalDate issueDate) {
        this.issueDate = issueDate;
    }

    public double calculateFare() {
        double baseFare = getBaseFare();
        double taxes = baseFare * 0.15; // 15% tax
        double discounts = 0.0;
        
        // Apply class-based pricing
        String travelClass = getTravelClass();
        if (travelClass.equals("Business")) {
            baseFare = baseFare * 1.5;
        } else if (travelClass.equals("First")) {
            baseFare = baseFare * 2.0;
        }
        
        // Age-based discount
        if (getAge() < 12 || getAge() >= 65) {
            discounts = baseFare * 0.1; // 10% discount
        }
        
        return baseFare + taxes - discounts;
    }
}

