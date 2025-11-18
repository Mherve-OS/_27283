package _27283.q2;

import java.time.LocalDateTime;

public final class Ticket extends Entity {
    private String ticketNumber;
    private LocalDateTime issueDate;
    private Booking booking;
    private Payment payment;

    public Ticket(Booking booking, Payment payment) {
        super();
        this.booking = booking;
        this.payment = payment;
        this.issueDate = LocalDateTime.now();
        this.ticketNumber = "TKT" + String.format("%06d", getId());
    }

    // Getters
    public String getTicketNumber() {
        return ticketNumber;
    }

    public LocalDateTime getIssueDate() {
        return issueDate;
    }

    public Booking getBooking() {
        return booking;
    }

    public Payment getPayment() {
        return payment;
    }

    // Calculate fare method
    public double calculateFare() {
        double baseFare = booking.getFlight().getBaseFare();
        double taxes = baseFare * 0.15; // 15% tax
        double discounts = 0.0;

        // Apply discounts based on travel class
        String travelClass = booking.getTravelClass();
        if (travelClass.equalsIgnoreCase("Business")) {
            // No discounts for business class
        } else if (travelClass.equalsIgnoreCase("First")) {
            // No discounts for first class
        } else {
            // Economy class gets 5% discount
            discounts = baseFare * 0.05;
        }

        // Apply age-based discount
        if (booking.getPassenger().getAge() < 12 || booking.getPassenger().getAge() > 65) {
            discounts += baseFare * 0.1; // 10% additional discount for children and seniors
        }

        return baseFare + taxes - discounts;
    }

    @Override
    public String toString() {
        double finalFare = calculateFare();
        String output = "Ticket #" + ticketNumber + "\n" +
                "Passenger: " + booking.getPassenger().getPassengerName() + "\n" +
                "Flight: " + booking.getFlight().getFlightNumber() + "\n" +
                "Route: " + booking.getFlight().getDeparture().getCode() + " → " +
                booking.getFlight().getDestination().getCode() + "\n" +
                "Class: " + booking.getTravelClass() + "\n" +
                "Seat: " + booking.getSeatNumber() + "\n" +
                "Base Fare: $" + booking.getFlight().getBaseFare() + "\n" +
                "Final Fare: $" + String.format("%.2f", finalFare) + "\n" +
                "Issued: " + formatDate(issueDate);

        // Concatenate with student ID as per output rule
        return output + " - StudentID: 27283";
    }
}