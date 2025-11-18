package _27283.q2;

import java.util.Scanner;

public class FlightBookingSystem {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Flight Booking System ===");
        System.out.println("StudentID: 27283");

        // Create sample data
        Airport nyc = new Airport("John F. Kennedy International", "JFK", "New York");
        Airport lax = new Airport("Los Angeles International", "LAX", "Los Angeles");

        Airline delta = new Airline("Delta Airlines", "DL", "contact@delta.com");

        Flight flight1 = new Flight("DL123", nyc, lax, 350.0);

        Pilot pilot = new Pilot("John Smith", "P123456", 15);

        CabinCrew crew1 = new CabinCrew("Alice Johnson", "Flight Attendant", "Day");
        CabinCrew crew2 = new CabinCrew("Bob Wilson", "Purser", "Day");

        // Get passenger details
        Passenger passenger = createPassenger();

        // Create booking
        Booking booking = createBooking(passenger, flight1);

        // Process payment
        Payment payment = processPayment();

        // Issue ticket
        Ticket ticket = new Ticket(booking, payment);

        // Display final ticket
        System.out.println("\n=== BOOKING CONFIRMED ===");
        System.out.println(ticket.toString());
    }

    private static Passenger createPassenger() {
        System.out.println("\n=== Passenger Details ===");

        String name = getValidatedString("Enter passenger name: ", "Name cannot be empty");

        int age = getValidatedInt("Enter passenger age: ", 1, 120);

        String gender = getValidatedGender();

        String contact = getValidatedString("Enter contact information: ", "Contact cannot be empty");

        return new Passenger(name, age, gender, contact);
    }

    private static Booking createBooking(Passenger passenger, Flight flight) {
        System.out.println("\n=== Booking Details ===");

        String seatNumber = getValidatedString("Enter seat number: ", "Seat number cannot be empty");

        String travelClass = getValidatedTravelClass();

        return new Booking(passenger, flight, seatNumber, travelClass);
    }

    private static Payment processPayment() {
        System.out.println("\n=== Payment Details ===");

        String paymentMethod = getValidatedString("Enter payment method: ", "Payment method cannot be empty");

        double amount = getValidatedDouble("Enter payment amount: ", 0.01, 10000.0);

        return new Payment(paymentMethod, amount);
    }

    // Validation helper methods
    private static String getValidatedString(String prompt, String errorMessage) {
        String input;
        while (true) {
            System.out.print(prompt);
            input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("Error: " + errorMessage);
        }
    }

    private static int getValidatedInt(String prompt, int min, int max) {
        int value;
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                value = scanner.nextInt();
                scanner.nextLine(); // consume newline
                if (value >= min && value <= max) {
                    return value;
                } else {
                    System.out.println("Error: Please enter a number between " + min + " and " + max);
                }
            } else {
                System.out.println("Error: Please enter a valid number");
                scanner.nextLine(); // clear invalid input
            }
        }
    }

    private static double getValidatedDouble(String prompt, double min, double max) {
        double value;
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextDouble()) {
                value = scanner.nextDouble();
                scanner.nextLine(); // consume newline
                if (value >= min && value <= max) {
                    return value;
                } else {
                    System.out.println("Error: Please enter an amount between " + min + " and " + max);
                }
            } else {
                System.out.println("Error: Please enter a valid amount");
                scanner.nextLine(); // clear invalid input
            }
        }
    }

    private static String getValidatedGender() {
        String gender;
        while (true) {
            System.out.print("Enter gender (Male/Female/Other): ");
            gender = scanner.nextLine().trim();
            if (gender.equalsIgnoreCase("Male") || gender.equalsIgnoreCase("Female") ||
                    gender.equalsIgnoreCase("Other")) {
                return gender;
            }
            System.out.println("Error: Gender must be 'Male', 'Female', or 'Other'");
        }
    }

    private static String getValidatedTravelClass() {
        String travelClass;
        while (true) {
            System.out.print("Enter travel class (Economy/Business/First): ");
            travelClass = scanner.nextLine().trim();
            if (travelClass.equalsIgnoreCase("Economy") || travelClass.equalsIgnoreCase("Business") ||
                    travelClass.equalsIgnoreCase("First")) {
                return travelClass;
            }
            System.out.println("Error: Travel class must be 'Economy', 'Business', or 'First'");
        }
    }
}