// Custom Runtime Exception
class CargoSafetyException extends RuntimeException {
    public CargoSafetyException(String message) {
        super(message);
    }
}

// Cargo class
class Cargo {
    private String type;

    public Cargo(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }
}

// Bogie class
class Bogie {
    private String shape;

    public Bogie(String shape) {
        this.shape = shape;
    }

    public String getShape() {
        return shape;
    }
}

// Service class for assignment logic
class CargoAssignmentService {

    public void assignCargo(Cargo cargo, Bogie bogie) {

        try {
            System.out.println("Attempting to assign " + cargo.getType()
                    + " to " + bogie.getShape() + " bogie.");

            // Validation rule: petroleum cannot go into rectangular bogie
            if ("petroleum".equalsIgnoreCase(cargo.getType())
                    && "rectangular".equalsIgnoreCase(bogie.getShape())) {
                throw new CargoSafetyException(
                        "Unsafe Assignment: Petroleum cannot be loaded into a rectangular bogie!");
            }

            System.out.println("Cargo assigned successfully.");

        } catch (CargoSafetyException e) {
            System.out.println("ERROR: " + e.getMessage());

        } finally {
            System.out.println("Logging: Assignment attempt completed for cargo: "
                    + cargo.getType());
            System.out.println("--------------------------------------");
        }
    }
}

// Main class
public class UseCase15 {
    public static void main(String[] args) {

        CargoAssignmentService service = new CargoAssignmentService();

        // Test cases
        Cargo safeCargo = new Cargo("coal");
        Bogie rectangularBogie = new Bogie("rectangular");

        Cargo unsafeCargo = new Cargo("petroleum");

        // Case 1: Safe assignment
        service.assignCargo(safeCargo, rectangularBogie);

        // Case 2: Unsafe assignment (throws exception but handled safely)
        service.assignCargo(unsafeCargo, rectangularBogie);

        // Program continues after failure
        System.out.println("System continues running safely after handling exceptions.");
    }
}