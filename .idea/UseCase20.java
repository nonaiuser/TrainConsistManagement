import java.util.Scanner;

public class UseCase20 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input number of bogies
        System.out.print("Enter number of bogies in the train: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        String[] bogies = new String[n];

        // Input bogie IDs only if n > 0
        if (n > 0) {
            System.out.println("Enter bogie IDs:");
            for (int i = 0; i < n; i++) {
                bogies[i] = sc.nextLine();
            }
        }

        // Search operation trigger
        System.out.print("\nEnter bogie ID to search: ");
        String searchKey = sc.nextLine();

        try {

            // Defensive check (Fail-Fast principle)
            if (bogies.length == 0) {
                throw new IllegalStateException("Search not allowed: Train has no bogies.");
            }

            // Linear search logic (simple demonstration)
            boolean found = false;

            for (int i = 0; i < bogies.length; i++) {
                if (bogies[i].equals(searchKey)) {
                    System.out.println("Bogie found at index: " + i);
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Bogie ID not found in the train.");
            }

        } catch (IllegalStateException e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        System.out.println("\nSystem continues safely after validation check.");

        sc.close();
    }
}