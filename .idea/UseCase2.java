import java.util.ArrayList;

public class TrainBogies {
    public static void main(String[] args) {

        // Create ArrayList for passenger bogies
        ArrayList<String> bogies = new ArrayList<>();

        // Add bogies
        bogies.add("Sleeper");
        bogies.add("AC Chair");
        bogies.add("First Class");

        // Display bogies after insertion
        System.out.println("Bogies after adding:");
        System.out.println(bogies);

        // Remove one bogie (AC Chair)
        bogies.remove("AC Chair");

        // Display bogies after removal
        System.out.println("\nBogies after removing AC Chair:");
        System.out.println(bogies);

        // Check if Sleeper exists
        boolean exists = bogies.contains("Sleeper");
        System.out.println("\nDoes Sleeper bogie exist? " + exists);

        // Final list state
        System.out.println("\nFinal Bogie List:");
        System.out.println(bogies);
    }
}