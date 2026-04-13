import java.util.Arrays;
import java.util.Scanner;

public class UseCase17 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input size
        System.out.print("Enter number of bogie types: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        // Array for bogie type names
        String[] bogieTypes = new String[n];

        // Input bogie types
        System.out.println("Enter bogie type names:");
        for (int i = 0; i < n; i++) {
            bogieTypes[i] = sc.nextLine();
        }

        // Display original list
        System.out.println("\nOriginal Bogie Types:");
        System.out.println(Arrays.toString(bogieTypes));

        // Sorting using built-in method
        Arrays.sort(bogieTypes);

        // Display sorted list
        System.out.println("\nSorted Bogie Types (Alphabetical Order):");
        System.out.println(Arrays.toString(bogieTypes));

        System.out.println("\nProgram completed successfully. System continues running safely.");

        sc.close();
    }
}