import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class CurrencyConverter {

    private static final Map<String, Double> RATES_FROM_CAD = new HashMap<>();
    private static final Map<String, String> SYMBOLS = new HashMap<>();

    static {
        RATES_FROM_CAD.put("CAD",   1.00);
        RATES_FROM_CAD.put("USD",   0.75);
        RATES_FROM_CAD.put("PKR", 208.50);
        RATES_FROM_CAD.put("GBP",   0.59);
        RATES_FROM_CAD.put("EUR",   0.69);
        RATES_FROM_CAD.put("MXN",  12.80);

        SYMBOLS.put("CAD", "CA$");
        SYMBOLS.put("USD", "US$");
        SYMBOLS.put("PKR", "₨");
        SYMBOLS.put("GBP", "£");
        SYMBOLS.put("EUR", "€");
        SYMBOLS.put("MXN", "MX$");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== CAD Currency Converter ===");
        System.out.println("Supported: " + RATES_FROM_CAD.keySet() + "\n");

        // Get and validate currency
        String target;
        do {
            System.out.print("Convert CAD to: ");
            target = scanner.nextLine().trim().toUpperCase();
            if (!RATES_FROM_CAD.containsKey(target)) {
                System.out.println("Unsupported currency. Try again.");
            }
        } while (!RATES_FROM_CAD.containsKey(target));

        // Get and validate amount
        double amount = 0;
        boolean validAmount = false;
        do {
            System.out.print("Enter CAD amount: ");
            if (scanner.hasNextDouble()) {
                amount = scanner.nextDouble();
                if (amount > 0) {
                    validAmount = true;
                } else {
                    System.out.println("Amount must be positive.");
                }
            } else {
                System.out.println("Invalid number.");
                scanner.next(); // discard bad input
            }
        } while (!validAmount);

        // Convert and display
        double converted = amount * RATES_FROM_CAD.get(target);
        String fromSymbol = SYMBOLS.get("CAD");
        String toSymbol   = SYMBOLS.get(target);

        System.out.printf("%nCA$%.2f CAD → %s%.2f %s%n", amount, toSymbol, converted, target);

        scanner.close();
    }
}