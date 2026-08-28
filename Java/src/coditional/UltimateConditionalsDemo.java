package coditional;
public class UltimateConditionalsDemo {

    public static void main(String[] args) {

        // ==========================================
        // 1. FLOATING-POINT PRECISION IN IF STATEMENTS
        // ==========================================
        System.out.println("--- 1. FLOATING-POINT PRECISION TRAP ---");
        double firstValue = 0.1;
        double secondValue = 0.2;
        
        // Due to binary floating-point representations, 0.1 + 0.2 equals 0.30000000000000004
        if (firstValue + secondValue == 0.3) {
            System.out.println("They are mathematically equal!");
        } else {
            System.out.println("Condition Failed: " + (firstValue + secondValue) + " is not exactly 0.3!"); // Prints!
        }


        // ==========================================
        // 2. MODERN SWITCH PATTERN MATCHING (Java 21+)
        // ==========================================
        System.out.println("\n--- 2. SWITCH PATTERN MATCHING ---");
        Object mysteryData = "Exam Master";

        // Modern Java allows switching directly on an Object type and checking its class shape!
        switch (mysteryData) {
            case Integer i -> System.out.println("It's an Integer! Squared: " + (i * i));
            case String s  -> System.out.println("It's a String! Character length: " + s.length()); // Triggers here
            case null      -> System.out.println("It's a null reference safely handled!");
            default        -> System.out.println("Unknown underlying data type.");
        }


        // ==========================================
        // 3. THE GUARDED PATTERN / WHEN CLAUSE (Java 21+)
        // ==========================================
        System.out.println("\n--- 3. GUARDED CASE CONDITIONS ---");
        Object numericData = 45;

        switch (numericData) {
            // The 'when' keyword adds a secondary conditional filter directly inside a single switch case label!
            case Integer n when n > 100 -> System.out.println("Large integer: " + n);
            case Integer n when n <= 100 -> System.out.println("Small integer detected: " + n); // Triggers here!
            default -> System.out.println("Not an integer field.");
        }


        // ==========================================
        // 4. THE COMPILER LABELLING ORDER TRAP
        // ==========================================
        System.out.println("\n--- 4. DOMINANCE COMPILATION TRAP ---");
        Object fallbackCheck = "Testing Order";

        switch (fallbackCheck) {
            // A broader type (like Object) must NEVER come before a narrower type (like String).
            // case Object obj -> System.out.println("This dominates everything!"); 
            case String s   -> System.out.println("Specific String processing occurs here.");
            case Object obj -> System.out.println("Fallback generic object handler.");
        }
        System.out.println("Execution finished cleanly.");
    }
}

