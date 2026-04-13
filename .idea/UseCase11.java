import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class UseCase11 {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App - UseCase11 ===");

        Scanner sc = new Scanner(System.in);

        // Regex patterns
        Pattern trainPattern = Pattern.compile("TRN-\\d{4}");
        Pattern cargoPattern = Pattern.compile("PET-[A-Z]{2}");

        // User input
        System.out.print("Enter Train ID (format TRN-1234): ");
        String trainId = sc.nextLine();

        System.out.print("Enter Cargo Code (format PET-AB): ");
        String cargoCode = sc.nextLine();

        // Validate Train ID
        Matcher trainMatcher = trainPattern.matcher(trainId);
        boolean isTrainValid = trainMatcher.matches();

        // Validate Cargo Code
        Matcher cargoMatcher = cargoPattern.matcher(cargoCode);
        boolean isCargoValid = cargoMatcher.matches();

        // Output results
        if (isTrainValid) {
            System.out.println("✔ Train ID is valid");
        } else {
            System.out.println("✘ Invalid Train ID format");
        }

        if (isCargoValid) {
            System.out.println("✔ Cargo Code is valid");
        } else {
            System.out.println("✘ Invalid Cargo Code format");
        }

        sc.close();

        // Program continues...
    }
}