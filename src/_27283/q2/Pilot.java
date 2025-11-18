package _27283.q2;

import java.time.LocalDateTime;

public class Pilot extends Entity {
    private String pilotName;
    private String licenseNumber;
    private int experienceYears;

    public Pilot(String pilotName, String licenseNumber, int experienceYears) {
        super();
        setPilotName(pilotName);
        setLicenseNumber(licenseNumber);
        setExperienceYears(experienceYears);
    }

    // Getters and setters with validation
    public String getPilotName() {
        return pilotName;
    }

    public void setPilotName(String pilotName) {
        if (pilotName == null || pilotName.trim().isEmpty()) {
            System.out.println("Error: Pilot name cannot be empty");
            return;
        }
        this.pilotName = pilotName.trim();
        setUpdatedDate(LocalDateTime.now());
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public void setLicenseNumber(String licenseNumber) {
        if (licenseNumber == null || licenseNumber.trim().isEmpty()) {
            System.out.println("Error: License number cannot be empty");
            return;
        }
        this.licenseNumber = licenseNumber.trim();
        setUpdatedDate(LocalDateTime.now());
    }

    public int getExperienceYears() {
        return experienceYears;
    }

    public void setExperienceYears(int experienceYears) {
        if (experienceYears < 2) {
            System.out.println("Error: Experience years must be at least 2");
            return;
        }
        this.experienceYears = experienceYears;
        setUpdatedDate(LocalDateTime.now());
    }

    @Override
    public String toString() {
        return pilotName + " (License: " + licenseNumber + ", Exp: " + experienceYears + " years)";
    }
}