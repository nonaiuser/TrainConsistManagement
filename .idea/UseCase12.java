import java.util.ArrayList;
import java.util.List;

class GoodsBogie {
    String type;
    String cargo;

    public GoodsBogie(String type, String cargo) {
        this.type = type;
        this.cargo = cargo;
    }
}

public class UseCase12 {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App - UseCase12 ===");

        // Create goods bogies
        List<GoodsBogie> bogies = new ArrayList<>();
        bogies.add(new GoodsBogie("Cylindrical", "Petroleum"));
        bogies.add(new GoodsBogie("Box", "Electronics"));
        bogies.add(new GoodsBogie("Flatbed", "Steel"));

        // Safety validation rule:
        // Cylindrical bogie → only Petroleum allowed
        boolean isSafe = bogies.stream()
                .allMatch(b ->
                        !b.type.equalsIgnoreCase("Cylindrical")
                                || b.cargo.equalsIgnoreCase("Petroleum")
                );

        // Output result
        if (isSafe) {
            System.out.println("✔ Train is SAFETY COMPLIANT");
        } else {
            System.out.println("✘ Train is NOT SAFE - Invalid cargo configuration detected");
        }

        // Program continues...
    }
}