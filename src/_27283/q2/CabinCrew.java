package _27283.q2;

import java.time.LocalDateTime;

public class CabinCrew extends Entity {
    private String crewName;
    private String role;
    private String shift;

    public CabinCrew(String crewName, String role, String shift) {
        super();
        setCrewName(crewName);
        setRole(role);
        setShift(shift);
    }

    // Getters and setters with validation
    public String getCrewName() {
        return crewName;
    }

    public void setCrewName(String crewName) {
        if (crewName == null || crewName.trim().isEmpty()) {
            System.out.println("Error: Crew name cannot be empty");
            return;
        }
        this.crewName = crewName.trim();
        setUpdatedDate(LocalDateTime.now());
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        if (role == null || role.trim().isEmpty()) {
            System.out.println("Error: Role cannot be empty");
            return;
        }
        this.role = role.trim();
        setUpdatedDate(LocalDateTime.now());
    }

    public String getShift() {
        return shift;
    }

    public void setShift(String shift) {
        if (shift == null || (!shift.equalsIgnoreCase("Day") && !shift.equalsIgnoreCase("Night"))) {
            System.out.println("Error: Shift must be either 'Day' or 'Night'");
            return;
        }
        this.shift = shift.substring(0, 1).toUpperCase() + shift.substring(1).toLowerCase();
        setUpdatedDate(LocalDateTime.now());
    }

    @Override
    public String toString() {
        return crewName + " - " + role + " (" + shift + " Shift)";
    }
}