package _27368.q2;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Scanner;

public class FlightBookingMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("27368==========================================");
        System.out.println("27368   FLIGHT BOOKING SYSTEM");
        System.out.println("27368   Student ID: 27368");
        System.out.println("27368==========================================\n");

        try {
            System.out.println("27368Enter Entity Details:");
            System.out.print("ID: ");
            int id = Integer.parseInt(scanner.nextLine());
            LocalDateTime now = LocalDateTime.now();
            
            System.out.println("27368\nEnter Airport Details:");
            System.out.print("Airport Name: ");
            String airportName = scanner.nextLine();
            System.out.print("Code (3 uppercase letters): ");
            String code = scanner.nextLine().toUpperCase();
            System.out.print("Location: ");
            String location = scanner.nextLine();
            
            System.out.println("27368\nEnter Airline Details:");
            System.out.print("Airline Name: ");
            String airlineName = scanner.nextLine();
            System.out.print("Airline Code (2-4 letters): ");
            String airlineCode = scanner.nextLine();
            System.out.print("Contact Email: ");
            String contactEmail = scanner.nextLine();
            
            System.out.println("27368\nEnter Flight Details:");
            System.out.print("Flight Number: ");
            String flightNumber = scanner.nextLine();
            System.out.print("Departure: ");
            String departure = scanner.nextLine();
            System.out.print("Destination: ");
            String destination = scanner.nextLine();
            System.out.print("Base Fare (>0): ");
            double baseFare = Double.parseDouble(scanner.nextLine());
            
            System.out.println("27368\nEnter Pilot Details:");
            System.out.print("Pilot Name: ");
            String pilotName = scanner.nextLine();
            System.out.print("License Number: ");
            String licenseNumber = scanner.nextLine();
            System.out.print("Experience Years (≥2): ");
            int experienceYears = Integer.parseInt(scanner.nextLine());
            
            System.out.println("27368\nEnter Cabin Crew Details:");
            System.out.print("Crew Name: ");
            String crewName = scanner.nextLine();
            System.out.print("Role: ");
            String role = scanner.nextLine();
            System.out.print("Shift (Day/Night): ");
            String shift = scanner.nextLine();
            
            System.out.println("27368\nEnter Passenger Details:");
            System.out.print("Passenger Name: ");
            String passengerName = scanner.nextLine();
            System.out.print("Age (>0): ");
            int age = Integer.parseInt(scanner.nextLine());
            System.out.print("Gender (Male/Female/Other): ");
            String gender = scanner.nextLine();
            System.out.print("Contact: ");
            String contact = scanner.nextLine();
            
            System.out.println("27368\nEnter Booking Details:");
            System.out.print("Booking Date (YYYY-MM-DD): ");
            LocalDate bookingDate = LocalDate.parse(scanner.nextLine());
            System.out.print("Seat Number: ");
            String seatNumber = scanner.nextLine();
            System.out.print("Travel Class (Economy/Business/First): ");
            String travelClass = scanner.nextLine();
            
            System.out.println("27368\nEnter Payment Details:");
            System.out.print("Payment Date (YYYY-MM-DD): ");
            LocalDate paymentDate = LocalDate.parse(scanner.nextLine());
            System.out.print("Payment Method: ");
            String paymentMethod = scanner.nextLine();
            System.out.print("Amount Paid (>0): ");
            double amountPaid = Double.parseDouble(scanner.nextLine());
            
            System.out.println("27368\nEnter Ticket Details:");
            System.out.print("Ticket Number: ");
            String ticketNumber = scanner.nextLine();
            System.out.print("Issue Date (YYYY-MM-DD): ");
            LocalDate issueDate = LocalDate.parse(scanner.nextLine());
            
            Ticket ticket = new Ticket(
                id, now, now, airportName, code, location,
                airlineName, airlineCode, contactEmail,
                flightNumber, departure, destination, baseFare,
                pilotName, licenseNumber, experienceYears,
                crewName, role, shift,
                passengerName, age, gender, contact,
                bookingDate, seatNumber, travelClass,
                paymentDate, paymentMethod, amountPaid,
                ticketNumber, issueDate
            );
            
            System.out.println("27368\n\n========== ALL INSERTED DATA ==========");
            System.out.println("27368ID: " + ticket.getId());
            System.out.println("27368Airport: " + ticket.getAirportName() + " (" + ticket.getCode() + ")");
            System.out.println("27368Airline: " + ticket.getAirlineName() + " (" + ticket.getAirlineCode() + ")");
            System.out.println("27368Flight: " + ticket.getFlightNumber() + " from " + ticket.getDeparture() + " to " + ticket.getDestination());
            System.out.println("27368Base Fare: $" + ticket.getBaseFare());
            System.out.println("27368Pilot: " + ticket.getPilotName() + " (License: " + ticket.getLicenseNumber() + ", Exp: " + ticket.getExperienceYears() + " years)");
            System.out.println("27368Crew: " + ticket.getCrewName() + " (" + ticket.getRole() + ", " + ticket.getShift() + " shift)");
            System.out.println("27368Passenger: " + ticket.getPassengerName() + " (Age: " + ticket.getAge() + ", Gender: " + ticket.getGender() + ")");
            System.out.println("27368Booking Date: " + ticket.getBookingDate());
            System.out.println("27368Seat: " + ticket.getSeatNumber() + ", Class: " + ticket.getTravelClass());
            System.out.println("27368Payment: $" + ticket.getAmountPaid() + " via " + ticket.getPaymentMethod());
            System.out.println("27368Ticket Number: " + ticket.getTicketNumber());
            System.out.println("27368Issue Date: " + ticket.getIssueDate());
            
            double calculatedFare = ticket.calculateFare();
            System.out.println("27368\n========== CALCULATED FARE ==========");
            System.out.println("27368Total Fare (with taxes and discounts): $" + String.format("%.2f", calculatedFare));
            System.out.println("27368=====================================\n");
            
        } catch (Exception e) {
            System.out.println("27368Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            scanner.close();
        }
    }
}

