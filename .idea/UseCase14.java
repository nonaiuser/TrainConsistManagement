class InvalidCapacityException extends Exception {
    public InvalidCapacityException(String message) {
        super(message);
    }
}

// Passenger Bogie class with validation
class PassengerBogie {
    String name;
    int capacity;

    public PassengerBogie(String name, int capacity) throws InvalidCapacityException {

        if (capacity <= 0) {
            throw new InvalidCapacityException(
                    "Capacity must be greater than 0. Invalid value: " + capacity
            );
        }

        this.name = name;
        this.capacity = capacity;
    }

    @Override
    public String toString() {
        return name + " (Capacity: " + capacity + ")";
    }
}

public class UseCase14 {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App - UseCase14 ===");

        try {
            // Valid bogies
            PassengerBogie b1 = new PassengerBogie("Sleeper", 72);
            PassengerBogie b2 = new PassengerBogie("AC Chair", 60);

            System.out.println("Created: " + b1);
            System.out.println("Created: " + b2);

            // Invalid bogie (will throw exception)
            PassengerBogie b3 = new PassengerBogie("First Class", -10);
            System.out.println("Created: " + b3);

        } catch (InvalidCapacityException e) {
            System.out.println("❌ Exception caught: " + e.getMessage());
        }

        System.out.println("Program continues safely...");
    }
}