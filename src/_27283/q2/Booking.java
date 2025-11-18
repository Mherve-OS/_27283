package _27283.q2;

import java.time.LocalDateTime;

public class Booking extends Entity {
    private LocalDateTime bookingDate;
    private String seatNumber;
    private String travelClass;
    private Passenger passenger;
    private Flight flight;

    public Booking(Passenger passenger, Flight flight, String seatNumber, String travelClass) {
        super();
        this.passenger = passenger;
        this.flight = flight;
        this.bookingDate = LocalDateTime.now();
        setSeatNumber(seatNumber);
        setTravelClass(travelClass);
    }

    // Getters and setters with validation
    public LocalDateTime getBookingDate() {
        return bookingDate;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(String seatNumber) {
        if (seatNumber == null || seatNumber.trim().isEmpty()) {
            System.out.println("Error: Seat number cannot be empty");
            return;
        }
        this.seatNumber = seatNumber.trim().toUpperCase();
        setUpdatedDate(LocalDateTime.now());
    }

    public String getTravelClass() {
        return travelClass;
    }

    public void setTravelClass(String travelClass) {
        if (travelClass == null || (!travelClass.equalsIgnoreCase("Economy") &&
                !travelClass.equalsIgnoreCase("Business") && !travelClass.equalsIgnoreCase("First"))) {
            System.out.println("Error: Travel class must be 'Economy', 'Business', or 'First'");
            return;
        }
        this.travelClass = travelClass.substring(0, 1).toUpperCase() + travelClass.substring(1).toLowerCase();
        setUpdatedDate(LocalDateTime.now());
    }

    public Passenger getPassenger() {
        return passenger;
    }

    public Flight getFlight() {
        return flight;
    }

    @Override
    public String toString() {
        return "Booking #" + getId() + " - " + passenger.getPassengerName() + " on " +
                flight.getFlightNumber() + " (" + travelClass + " Class, Seat: " + seatNumber + ")";
    }
}