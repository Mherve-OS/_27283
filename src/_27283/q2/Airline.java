package _27283.q2;

import java.time.LocalDateTime;

public class Airline extends Entity {
    private String airlineName;
    private String airlineCode;
    private String contactEmail;

    public Airline(String airlineName, String airlineCode, String contactEmail) {
        super();
        setAirlineName(airlineName);
        setAirlineCode(airlineCode);
        setContactEmail(contactEmail);
    }

    // Getters and setters with validation
    public String getAirlineName() {
        return airlineName;
    }

    public void setAirlineName(String airlineName) {
        if (airlineName == null || airlineName.trim().isEmpty()) {
            System.out.println("Error: Airline name cannot be empty");
            return;
        }
        this.airlineName = airlineName.trim();
        setUpdatedDate(LocalDateTime.now());
    }

    public String getAirlineCode() {
        return airlineCode;
    }

    public void setAirlineCode(String airlineCode) {
        if (airlineCode == null || airlineCode.length() < 2 || airlineCode.length() > 4 ||
                !airlineCode.matches("[A-Za-z]{2,4}")) {
            System.out.println("Error: Airline code must be 2-4 letters");
            return;
        }
        this.airlineCode = airlineCode.toUpperCase();
        setUpdatedDate(LocalDateTime.now());
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        if (contactEmail == null || !contactEmail.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            System.out.println("Error: Invalid email format");
            return;
        }
        this.contactEmail = contactEmail.trim();
        setUpdatedDate(LocalDateTime.now());
    }

    @Override
    public String toString() {
        return airlineName + " (" + airlineCode + ")";
    }
}