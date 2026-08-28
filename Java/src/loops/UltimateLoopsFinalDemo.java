package loops;
import java.util.List;

public class UltimateLoopsFinalDemo {

    // A volatile flag to demonstrate thread-safe loop control optimization
    private volatile boolean isRunning = true;

    public static void main(String[] args) {
        UltimateLoopsFinalDemo demo = new UltimateLoopsFinalDemo();
        
        // ==========================================
        // 1. NESTED LABELED MULTI-CONTINUE TRAP
        // ==========================================
        System.out.println("--- 1. LABELED MULTI-CONTINUE ---");
        
        outerBlock:
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                if (i == j) {
                    // Jumps directly to the update expression of the OUTER loop (i++)
                    // Skipping the rest of the inner loop entirely
                    continue outerBlock; 
                }
                System.out.print("[" + i + "," + j + "] ");
            }
        }
        System.out.println("\nFinished labeled continue operations."); 
        // Output: [2,1] [3,1] [3,2]

        
        // ==========================================
        // 2. THE STREAM FOR-EACH SHORT-CIRCUIT TRAP
        // ==========================================
        System.out.println("\n--- 2. STREAM ITERATION EXCEPTION ---");
        List<String> items = List.of("A", "B", "BREAK", "C");

        // Inside a Java Stream .forEach() loop, you CANNOT use 'break' or 'continue'!
        items.forEach(item -> {
            if (item.equals("BREAK")) {
                // break; // COMPILATION ERROR! break is illegal inside a lambda expression.
                // continue; // COMPILATION ERROR! continue is illegal here.
                return; // Acts like a 'continue' for this single iteration item only!
            }
            System.out.print(item + " "); // Output: A B C
        });
        System.out.println();

        
        // ==========================================
        // 3. THE OMITTED FOR-LOOP EXPRESSIONS (The ;; Infinite Loop)
        // ==========================================
        System.out.println("\n--- 3. OMITTED LOOP HEADERS ---");
        int customCounter = 0;
        
        // All three components of a classic for loop are completely optional!
        // Leaving the condition blank defaults strictly to 'true' (Infinite loop)
        for (;;) { 
            customCounter++;
            if (customCounter >= 2) {
                System.out.println("Exited completely blank for(;;) loop header using a manual break.");
                break; 
            }
        }

        
        // ==========================================
        // 4. FLOATING-POINT APPROXIMATION INFINITE LOOP
        // ==========================================
        System.out.println("\n--- 4. FLOATING-POINT STEP ACCUMULATION TRAP ---");
        int loopsRun = 0;
        
        // This looks like it will run exactly 10 times, but 0.1 cannot be represented precisely in binary.
        // Thus, balance might never hit exactly 1.0, skipping past it into an infinite loop!
        for (double balance = 0.0; balance != 1.0; balance += 0.1) {
            loopsRun++;
            if (loopsRun > 20) {
                System.out.println("Saved! The loop ran " + loopsRun + " times because 'balance' missed 1.0 entirely!");
                break;
            }
        }
    }
}
