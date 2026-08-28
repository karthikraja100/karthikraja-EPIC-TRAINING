package variables;
public class EliteVariablesDemo {

    // 1. THE STATIC INITIALIZATION BLOCK
    // Runs exactly ONCE when the class is first loaded into memory, before main() starts!
    static int finalScore;
    static {
        int temporaryCalculation = 50; 
        finalScore = temporaryCalculation * 2;
        System.out.println("--- 1. STATIC BLOCK EXECUTION ---");
        System.out.println("Static block initialized finalScore to: " + finalScore);
    }

    // 2. THE INSTANCE INITIALIZATION BLOCK
    // Runs EVERY TIME a new object instance is created, right BEFORE the constructor executes!
    int instanceIdentifier;
    {
        instanceIdentifier = 777;
        System.out.println("\n--- 2. INSTANCE BLOCK EXECUTION ---");
        System.out.println("Instance block pre-set identifier to: " + instanceIdentifier);
    }

    // Constructor
    public EliteVariablesDemo() {
        System.out.println("Constructor executed!");
    }

    public static void main(String[] args) {
        // Trigger class loading and instance initialization blocks
        EliteVariablesDemo demoObject = new EliteVariablesDemo();

        // ==========================================
        // 3. COMPOUND ASSIGNMENT TRAP (Hidden Casts)
        // ==========================================
        System.out.println("\n--- 3. COMPOUND ASSIGNMENT TRAP ---");
        byte smallByte = 10;
        
        // smallByte = smallByte + 5; // COMPILATION ERROR! (smallByte + 5) promotes to an int.
        smallByte += 5; // Works perfectly! Compound assignments automatically inject a hidden cast: (byte)(smallByte + 5)
        System.out.println("Byte value after automatic compound cast: " + smallByte);

        // ==========================================
        // 4. EFFECTIVELY FINAL SCOPE TRAP
        // ==========================================
        System.out.println("\n--- 4. EFFECTIVELY FINAL SCOPE ---");
        int scoreThreshold = 100; // This variable is never modified, making it "effectively final"
        
        Runnable r = () -> {
            // Local variables accessed inside lambdas/anonymous classes MUST be final or effectively final
            System.out.println("Threshold value inside lambda: " + scoreThreshold);
        };
        r.run();
        
        // scoreThreshold = 105; // COMPILATION ERROR! Modifying this breaks the lambda expression above.
    }
}
