package coditional;
public class EliteConditionalsDemo {

    public static void main(String[] args) {
        
        // ==========================================
        // 1. THE DANGLING ELSE AMBIGUITY TRAP
        // ==========================================
        System.out.println("--- 1. DANGLING ELSE TRAP ---");
        int targetValue = 5;
        int checkValue = 20;

        // Indentation can lie! Java matches an 'else' to the closest unclosed 'if'
        if (targetValue > 10) 
            if (checkValue > 15) 
                System.out.println("Path A");
        else 
            System.out.println("Path B"); // This else belongs to the INNER if, not the outer one!
        
        System.out.println("Execution passed the dangling block cleanly."); // Nothing prints above!

        
        // ==========================================
        // 2. TERNARY AUTO-UNBOXING NULLPOINTEREXCEPTION
        // ==========================================
        System.out.println("\n--- 2. TERNARY AUTO-UNBOXING TRAP ---");
        boolean conditionFlag = true;
        Integer boxedValue = null;
        int primitiveValue = 10;

        try {
            // Because one side is a primitive (int), Java tries to auto-unbox the other side (Integer) to match types!
            int result = conditionFlag ? primitiveValue : boxedValue; 
            System.out.println("Result: " + result);
        } catch (NullPointerException e) {
            System.out.println("Caught NPE: Conditional operator triggered unboxing on a null reference!");
        }

        
        // ==========================================
        // 3. SHORT-CIRCUIT COMBINED WITH CONDITIONALS
        // ==========================================
        System.out.println("\n--- 3. SHORT-CIRCUIT EVALUATION WITHIN IF ---");
        int count = 5;
        
        // Logical OR (||) short-circuits if the first operand is true
        if (count > 2 || (++count < 10)) {
            System.out.println("Condition matched!");
        }
        System.out.println("Count value after evaluation: " + count); // Prints 5! The ++count step was skipped.

        
        // ==========================================
        // 4. THE DEAD CODE / COMPREHENSION TRAP
        // ==========================================
        System.out.println("\n--- 4. CONSTANT CONDITION OPTIMIZATION ---");
        
        // The Java compiler evaluates basic math constants at compile time
        if (10 > 20) {
            // System.out.println("Unreachable!"); // UNCOMMENTING THIS CAUSES A COMPILATION ERROR in some structures
        }
        
        // However, using final variables works differently:
        final boolean isLocked = true;
        if (!isLocked) {
            // While logic dictates this is unreachable, Java allows empty blocks for final flags
            System.out.println("This block is dead code.");
        }
    }
}

