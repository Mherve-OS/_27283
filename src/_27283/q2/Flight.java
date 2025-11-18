package _27283.q2;

import java.time.LocalDateTime;

public class Flight extends Entity {
    private String flightNumber;
    private Airport departure;
    private Airport destination;
    private double baseFare;

    public Flight(String flightNumber, Airport departure, Airport destination, double baseFare) {
        super();
        setFlightNumber(flightNumber);
        setDeparture(departure);
        setDestination(destination);
        setBaseFare(baseFare);
    }

    // Getters and setters with validation
    public String getFlightNumber() {
        return flightNumber;
    }

    public void setFlightNumber(String flightNumber) {
        if (flightNumber == null || flightNumber.trim().isEmpty()) {
            System.out.println("Error: Flight number cannot be empty");
            return;
        }
        this.flightNumber = flightNumber.trim();
        setUpdatedDate(LocalDateTime.now());
    }

    public Airport getDeparture() {
        return departure;
    }

    public void setDeparture(Airport departure) {
        if (departure == null) {
            System.out.println("Error: Departure airport cannot be null");
            return;
        }
        this.departure = departure;
        setUpdatedDate(LocalDateTime.now());
    }

    public Airport getDestination() {
        return destination;
    }

    public void setDestination(Airport destination) {
        if (destination == null) {
            System.out.println("Error: Destination airport cannot be null");
            return;
        }
        this.destination = destination;
        setUpdatedDate(LocalDateTime.now());
    }

    public double getBaseFare() {
        return baseFare;
    }

    public void setBaseFare(double baseFare) {
        if (baseFare <= 0) {
            System.out.println("Error: Base fare must be greater than 0");
            return;
        }
        this.baseFare = baseFare;
        setUpdatedDate(LocalDateTime.now());
    }

    @Override
    public String toString() {
        return flightNumber + ": " + departure.getCode() + " → " + destination.getCode() + " - $" + baseFare;
    }
}