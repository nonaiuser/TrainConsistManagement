import java.util.Scanner;

public class UseCase18 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input number of bogies
        System.out.print("Enter number of bogie IDs: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        // Array to store bogie IDs
        String[] bogieIds = new String[n];

        // Input bogie IDs
        System.out.println("Enter bogie IDs:");
        for (int i = 0; i < n; i++) {
            bogieIds[i] = sc.nextLine();
        }

        // Input search key
        System.out.print("\nEnter bogie ID to search: ");
        String searchKey = sc.nextLine();

        // Linear Search
        boolean found = false;

        for (int i = 0; i < n; i++) {
            if (bogieIds[i].equals(searchKey)) {
                System.out.println("Bogie ID found at position: " + i);
                found = true;
                break; // early termination
            }
        }

        // Result if not found
        if (!found) {
            System.out.println("Bogie ID not found in the list.");
        }

        System.out.println("\nProgram continues safely after search operation.");

        sc.close();
    }
}