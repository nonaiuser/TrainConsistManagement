import java.util.Arrays;
import java.util.Scanner;

public class UseCase19 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input number of bogie IDs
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

        // IMPORTANT: Ensure data is sorted before binary search
        Arrays.sort(bogieIds);

        System.out.println("\nSorted Bogie IDs (Required for Binary Search):");
        System.out.println(Arrays.toString(bogieIds));

        // Input search key
        System.out.print("\nEnter bogie ID to search: ");
        String key = sc.nextLine();

        // Binary Search setup
        int low = 0;
        int high = n - 1;
        boolean found = false;

        while (low <= high) {

            int mid = (low + high) / 2;

            int comparison = key.compareTo(bogieIds[mid]);

            if (comparison == 0) {
                System.out.println("Bogie ID found at index: " + mid);
                found = true;
                break;
            }
            else if (comparison > 0) {
                low = mid + 1; // search right half
            }
            else {
                high = mid - 1; // search left half
            }
        }

        if (!found) {
            System.out.println("Bogie ID not found.");
        }

        System.out.println("\nProgram continues safely after binary search operation.");

        sc.close();
    }
}
