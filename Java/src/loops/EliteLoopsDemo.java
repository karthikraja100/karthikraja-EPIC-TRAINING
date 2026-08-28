package loops;
import java.util.ArrayList;
import java.util.List;

public class EliteLoopsDemo {

    public static void main(String[] args) {

        // ==========================================
        // 1. THE NULL ENHANCED FOR-EACH TRAP
        // ==========================================
        System.out.println("--- 1. NULL REFERENCE LOOP ---");
        int[] luckyNumbers = null;

        try {
            // Even though it looks safe, running a for-each loop on a null array 
            // does NOT skip the loop. It crashes immediately!
            for (int num : luckyNumbers) {
                System.out.println(num);
            }
        } catch (NullPointerException e) {
            System.out.println("Caught NPE: Enhanced for loop cannot iterate over a null reference!");
        }


        // ==========================================
        // 2. CONCURRENT MODIFICATION TRAP
        // ==========================================
        System.out.println("\n--- 2. CONCURRENT MODIFICATION ---");
        List<String> names = new ArrayList<>();
        names.add("Alex");
        names.add("Blake");

        try {
            // You are strictly forbidden from structurally modifying a collection 
            // (adding or removing items) while iterating over it with a for-each loop.
            for (String name : names) {
                if (name.equals("Alex")) {
                    names.remove(name); // Modifying the underlying list structure mid-loop
                }
            }
        } catch (java.util.ConcurrentModificationException e) {
            System.out.println("Caught Exception: You cannot modify a collection inside a for-each loop!");
        }


        // ==========================================
        // 3. INFINITE LOOP VIA TYPE OVERFLOW
        // ==========================================
        System.out.println("\n--- 3. DATA TYPE OVERFLOW INFINITE LOOP ---");
        
        int executionCounter = 0;
        // This loop looks like it will terminate, but byte ranges from -128 to 127.
        // Once 'b' hits 127, b++ loops it right back to -128. It will NEVER hit 130!
        for (byte b = 120; b < 130; b++) {
            executionCounter++;
            if (executionCounter > 20) {
                System.out.println("Loop broken manually to prevent crash! 'b' overflowed and looped.");
                break;
            }
        }


        // ==========================================
        // 4. THE EMPTY STATEMENT (SEMICOLON) TRAP
        // ==========================================
        System.out.println("\n--- 4. THE HIDDEN EMPTY STATEMENT ---");
        
        int counter = 0;
        
        // Notice the accidental semicolon ';' right at the end of the loop header!
        // This means the loop body is EMPTY, and the code block below it is NOT part of the loop.
        for (int i = 0; i < 5; i++); 
        {
            // This block runs exactly ONCE after the entire loop above finishes counting to 5!
            counter = 99;
        }
        System.out.println("Counter value is: " + counter); // Prints 99
        
                String advancedWarnings = """
                    === CRITICAL TEST WARNINGS FOR ADVANCED LOOPS ===
                    
                    The Null Collection Loop Error: 
                    If a method returns a null list or array, and you pass it directly into 
                    an enhanced for-each loop, Java will not execute zero iterations. It 
                    throws a NullPointerException on the loop header itself. Always verify 
                    your object is not null before using a loop on it.
                    
                    The Concurrent Modification Trap: 
                    If you absolutely must remove or add elements while looping through 
                    a collection, you cannot use a for-each loop. You must explicitly use 
                    an Iterator object with its manual .remove() method.
                    
                    The Semicolon Loop Killer: 
                    Be incredibly careful when reading printed exam code questions. If a 
                    for or while loop header ends with a trailing semicolon (e.g., while(condition);), 
                    it forms an empty statement loop. If the condition is true, it stays 
                    stuck there forever; if false, it jumps straight past the next block 
                    of code, rendering curly braces meaningless.
                    """;

                System.out.println(advancedWarnings);
            }
        

    }
 

