import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

class Bogie {
    String name;
    int capacity;

    public Bogie(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
    }
}

public class UseCase13 {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App - UseCase13 ===");

        // Create collection of bogies
        List<Bogie> bogies = new ArrayList<>();

        // Adding sample data
        for (int i = 0; i < 100000; i++) {
            bogies.add(new Bogie("Bogie-" + i, i % 100));
        }

        int threshold = 50;

        // -------------------------------
        // LOOP-BASED FILTERING
        // -------------------------------
        long startLoop = System.nanoTime();

        List<Bogie> loopResult = new ArrayList<>();
        for (Bogie b : bogies) {
            if (b.capacity > threshold) {
                loopResult.add(b);
            }
        }

        long endLoop = System.nanoTime();
        long loopTime = endLoop - startLoop;

        // -------------------------------
        // STREAM-BASED FILTERING
        // -------------------------------
        long startStream = System.nanoTime();

        List<Bogie> streamResult = bogies.stream()
                .filter(b -> b.capacity > threshold)
                .collect(Collectors.toList());

        long endStream = System.nanoTime();
        long streamTime = endStream - startStream;

        // -------------------------------
        // RESULTS
        // -------------------------------
        System.out.println("Loop-based filtering time   : " + loopTime + " ns");
        System.out.println("Stream-based filtering time : " + streamTime + " ns");

        // Program continues...
    }
}