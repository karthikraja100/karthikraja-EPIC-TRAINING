package coditional;
public class HardcoreConditionalsDemo {

    public static void main(String[] args) {
        
        // ==========================================
        // TRAP 1: THE ASSIGNMENT IN AN IF STATEMENT
        // ==========================================
        System.out.println("--- 1. ASSIGNMENT VS COMPARISON ---");
        boolean isActive = false;
        
        // This is assignment (=), NOT comparison (==). 
        // It sets isActive to true, and the whole expression evaluates to true!
        if (isActive = true) {
            System.out.println("Condition Passed! Current status: " + isActive); // Prints!
        } else {
            System.out.println("Condition Failed!");
        }

        
        // ==========================================
        // TRAP 2: OMITTING CURLY BRACES {} 
        // ==========================================
        System.out.println("\n--- 2. MISSING BRACES TRAP ---");
        int score = 60;
        
        if (score > 50) 
            System.out.println("Line A: You passed!"); // Strictly bound to the if. Skipped!
            System.out.println("Line B: This always runs!"); // NOT bound to the if. ALWAYS PRINTS!

            
        // ==========================================
        // TRAP 3: CLASSIC SWITCH FALL-THROUGH
        // ==========================================
        System.out.println("\n--- 3. SWITCH FALL-THROUGH ---");
        int level = 2;
        
        switch (level) {
            case 1:
                System.out.println("Level 1");
            case 2:
                System.out.println("Level 2"); // Matches here. Executes!
                // ERROR: Missing 'break;' statement here!
            case 3:
                System.out.println("Level 3"); // Falls through and executes!
                break;                         // Stops the fall-through here.
            default:
                System.out.println("Default Level");
        }

        
        // ==========================================
        // TRAP 4: MODERN SWITCH EXPRESSION 'yield' (Java 14+)
        // ==========================================
        System.out.println("\n--- 4. MODERN SWITCH YIELD ---");
        String signal = "YELLOW";
        
        // Using a switch block as an expression to return a value
        int actionCode = switch (signal) {
            case "GREEN" -> 1;
            case "RED" -> 2;
            default -> {
                System.out.println("Caution code evaluation...");
                yield 3; // 'yield' is used to return a value from a multi-line arrow case block
            }
        };
        System.out.println("Action Code returned: " + actionCode); // Prints 3
    }
}
