import java.util.HashSet;

public class UniqueBogieIDs {
    public static void main(String[] args) {

        // Create HashSet for unique bogie IDs
        HashSet<String> bogieIDs = new HashSet<>();

        // Adding bogie IDs
        bogieIDs.add("B101");
        bogieIDs.add("B102");
        bogieIDs.add("B103");
        bogieIDs.add("B101"); // Duplicate
        bogieIDs.add("B102"); // Duplicate

        // Display unique bogie IDs
        System.out.println("Unique Bogie IDs:");
        System.out.println(bogieIDs);

        // Show effect of duplicate insertion
        System.out.println("\nTotal unique bogies: " + bogieIDs.size());
    }
}