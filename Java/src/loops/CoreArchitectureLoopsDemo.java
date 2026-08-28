package loops;
public class CoreArchitectureLoopsDemo {

    public static void main(String[] args) {

        // ==========================================
        // 1. THE CHECKED EXCEPTION LOOP TERMINATION TRAP
        // ==========================================
        System.out.println("--- 1. EXCEPTION PROPAGATION LOOP BREAK ---");
        
        int iterationCount = 0;
        try {
            for (int i = 0; i < 5; i++) {
                iterationCount++;
                if (i == 2) {
                    // Throwing an exception instantly blows up the loop execution path!
                    // It bypasses any remaining code lines inside the loop body.
                    throw new Exception("Forced Break");
                }
            }
        } catch (Exception e) {
            System.out.println("Loop killed by exception. Total cycles run: " + iterationCount); // Prints 3
        }


        // ==========================================
        // 2. ARRAY COVARIANCE ELEMENT ASSIGNMENT TRAP
        // ==========================================
        System.out.println("\n--- 2. COVARIANT ARRAY ASSIGNMENT IN LOOP ---");
        
        // Creating a String array but assigning it to an Object array reference (Covariance)
        Object[] objects = new String[3]; 
        
        try {
            // The compiler thinks this is totally fine because an Integer IS an Object.
            for (int i = 0; i < objects.length; i++) {
                objects[i] = i; // Throws ArrayStoreException at runtime!
            }
        } catch (ArrayStoreException e) {
            System.out.println("Caught Runtime Error: Cannot store an Integer loop counter into a String array!");
        }


        // ==========================================
        // 3. THE 'var' ARRAY INITIALIZATION LOOP TRAP
        // ==========================================
        System.out.println("\n--- 3. LOCAL TYPE INFERENCE VARIANT LOOP ---");
        
        // var illegalArray = {1, 2, 3}; // COMPILATION ERROR! Java cannot infer type from an array literal initializer.
        var legalArray = new int[]{10, 20, 30}; // This works perfectly!
        
        int totalSum = 0;
        for (var score : legalArray) { // Java 10+ allows 'var' inside loop headers
            totalSum += score;
        }
        System.out.println("Calculated Total Array Sum: " + totalSum); // Prints 60
    }
}
