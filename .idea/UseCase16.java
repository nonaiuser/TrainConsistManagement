import java.util.Scanner;

public class UseCase16 {

    // Bubble Sort method
    public static void bubbleSort(int[] arr) {
        int n = arr.length;

        // Outer loop for passes
        for (int i = 0; i < n - 1; i++) {

            // Inner loop for comparisons
            for (int j = 0; j < n - i - 1; j++) {

                // Swap if elements are in wrong order
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    // Display array
    public static void display(int[] arr) {
        for (int value : arr) {
            System.out.print(value + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input size
        System.out.print("Enter number of passenger bogies: ");
        int n = sc.nextInt();

        int[] capacities = new int[n];

        // Input capacities
        System.out.println("Enter passenger bogie capacities:");
        for (int i = 0; i < n; i++) {
            capacities[i] = sc.nextInt();
        }

        System.out.println("\nOriginal Capacities:");
        display(capacities);

        // Sorting using Bubble Sort
        bubbleSort(capacities);

        System.out.println("\nSorted Capacities (Ascending Order):");
        display(capacities);

        System.out.println("\nSystem continues running safely after sorting operation.");

        sc.close();
    }
}