package Projecttt;

import java.util.Random;

public class Random_numbers {
    public static void main(String[] args) {

        // 🎲 Create a Random object
        Random random = new Random();

        // ✅ Random integer from 1 to 6 (like a dice roll)
        int randomInt = random.nextInt(1, 7); // upper bound is exclusive
        System.out.println("Random int (1–6): " + randomInt);

        // ✅ Random double between 0.0 and 1.0
        double randomDouble = random.nextDouble(); // [0.0, 1.0)
        System.out.println("Random double (0.0–1.0): " + randomDouble);

        // ✅ Random float between 0.0 and 1.0
        float randomFloat = random.nextFloat(); // [0.0, 1.0)
        System.out.println("Random float (0.0–1.0): " + randomFloat);

        // ✅ Random boolean
        boolean randomBoolean = random.nextBoolean();
        System.out.println("Random boolean: " + randomBoolean);

        // ✅ Random long
        long randomLong = random.nextLong();
        System.out.println("Random long: " + randomLong);

        // ✅ Random double between custom range [a, b)
        double customDouble = random.nextDouble(5.0, 10.0); // Java 17+
        System.out.println("Random double (5.0–10.0): " + customDouble);

        // ✅ Random integer from 50 to 100
        int customInt = random.nextInt(50, 101); // [50, 100]
        System.out.println("Random int (50–100): " + customInt);
    }
}
