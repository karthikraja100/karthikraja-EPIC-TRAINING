package loops;
public class HardcoreLoopsDemo {

    public static void main(String[] args) {
        
        // ==========================================
        // TRAP 1: LABELED BREAKS IN NESTED LOOPS
        // ==========================================
        System.out.println("--- 1. LABELED BREAK MECHANICS ---");
        
        // 'rowLoop' is a custom identifier label attached to the outer loop
        rowLoop: 
        for (int row = 1; row <= 3; row++) {
            for (int col = 1; col <= 3; col++) {
                if (row == 2 && col == 2) {
                    // This breaks out of BOTH loops instantly, not just the inner one!
                    break rowLoop; 
                }
                System.out.print("(" + row + "," + col + ") ");
            }
        }
        System.out.println("\nExited labeled loop smoothly."); // Output: (1,1) (1,2) (1,3) (2,1)

        
        // ==========================================
        // TRAP 2: THE ENHANCED FOR-EACH COPY MYSTERY
        // ==========================================
        System.out.println("\n--- 2. ENHANCED FOR-EACH MODIFICATION ---");
        int[] dataset = {10, 20, 30};
        
        // Inside a for-each loop, 'element' is a copy of the value, NOT a reference pointer!
        for (int element : dataset) {
            element = element * 2; // Changes local copy variable only
        }
        
        // Let's print the original array to see if anything changed
        System.out.println("Original Array index 0: " + dataset[0]); // Prints 10! Unchanged.

        
        // ==========================================
        // TRAP 3: MULTIPLE INITIALIZERS IN A FOR LOOP
        // ==========================================
        System.out.println("\n--- 3. MULTIPLE VARIABLES IN FOR HEADER ---");
        
        // You can declare multiple variables in a for loop header ONLY if they share the SAME type.
        for (int i = 0, j = 10; i < j; i++, j -= 2) {
            System.out.println("i: " + i + ", j: " + j);
        }

        
        // ==========================================
        // TRAP 4: THE UNREACHABLE STATEMENT RULE
        // ==========================================
        System.out.println("\n--- 4. THE CONSTANT INFINITE LOOP TRAP ---");
        
        boolean loopFlag = false;
        while (loopFlag) {
            System.out.println("This is fine because loopFlag can theoretically change.");
        }
        
        // while (false) {
        //     System.out.println("Error!"); // COMPILATION ERROR! The compiler sees 'false' as an unchangeable constant.
        // }
        
        System.out.println("Loop checks completed successfully.");
        String testWarnings = """
                === SEVERE TEST WARNINGS TO MEMORIZE ===
                
                [1] The Labeled Continue Trap: 
                If you use a labeled continue rowLoop;, it does not terminate the loop. 
                Instead, it instantly aborts the remaining inner cycles and forces the 
                outer loop header to immediately fire its update expression (row++) and 
                start the next row cycle.
                
                [2] The For-Each Structural Limit: 
                You cannot use an enhanced for-each loop if you need to modify array values, 
                access numeric position indices, or iterate through an array backwards. 
                You must use a traditional index-based for loop for those tasks.
                
                [3] The Loop Header Multi-Type Trap: 
                Writing for(int i = 0, double d = 0.5; i < 5; i++) will cause an immediate 
                compilation error. You are strictly forbidden from declaring different data 
                types inside the initialization clause of a single for loop.
                """;

            System.out.println(testWarnings);
    }
}
