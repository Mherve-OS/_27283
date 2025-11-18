package _27283.q2;

import java.time.LocalDateTime;

public class Passenger extends Entity {
    private String passengerName;
    private int age;
    private String gender;
    private String contact;

    public Passenger(String passengerName, int age, String gender, String contact) {
        super();
        setPassengerName(passengerName);
        setAge(age);
        setGender(gender);
        setContact(contact);
    }

    // Getters and setters with validation
    public String getPassengerName() {
        return passengerName;
    }

    public void setPassengerName(String passengerName) {
        if (passengerName == null || passengerName.trim().isEmpty()) {
            System.out.println("Error: Passenger name cannot be empty");
            return;
        }
        this.passengerName = passengerName.trim();
        setUpdatedDate(LocalDateTime.now());
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age <= 0) {
            System.out.println("Error: Age must be greater than 0");
            return;
        }
        this.age = age;
        setUpdatedDate(LocalDateTime.now());
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        if (gender == null || (!gender.equalsIgnoreCase("Male") &&
                !gender.equalsIgnoreCase("Female") && !gender.equalsIgnoreCase("Other"))) {
            System.out.println("Error: Gender must be 'Male', 'Female', or 'Other'");
            return;
        }
        this.gender = gender.substring(0, 1).toUpperCase() + gender.substring(1).toLowerCase();
        setUpdatedDate(LocalDateTime.now());
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        if (contact == null || contact.trim().isEmpty()) {
            System.out.println("Error: Contact information cannot be empty");
            return;
        }
        this.contact = contact.trim();
        setUpdatedDate(LocalDateTime.now());
    }

    @Override
    public String toString() {
        return passengerName + " (" + age + " years, " + gender + ") - Contact: " + contact;
    }
}