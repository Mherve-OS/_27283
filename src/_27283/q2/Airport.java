package _27283.q2;


import java.time.LocalDateTime;

public class Airport extends Entity {
    private String airportName;
    private String code;
    private String location;

    public Airport(String airportName, String code, String location) {
        super();
        setAirportName(airportName);
        setCode(code);
        setLocation(location);
    }

    // Getters and setters with validation
    public String getAirportName() {
        return airportName;
    }

    public void setAirportName(String airportName) {
        if (airportName == null || airportName.trim().isEmpty()) {
            System.out.println("Error: Airport name cannot be empty");
            return;
        }
        this.airportName = airportName.trim();
        setUpdatedDate(LocalDateTime.now());
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        if (code == null || code.length() != 3 || !code.matches("[A-Z]{3}")) {
            System.out.println("Error: Airport code must be exactly 3 uppercase letters");
            return;
        }
        this.code = code.toUpperCase();
        setUpdatedDate(LocalDateTime.now());
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        if (location == null || location.trim().isEmpty()) {
            System.out.println("Error: Location cannot be empty");
            return;
        }
        this.location = location.trim();
        setUpdatedDate(LocalDateTime.now());
    }

    @Override
    public String toString() {
        return airportName + " (" + code + ") - " + location;
    }
}