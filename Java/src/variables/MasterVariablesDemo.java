package variables;
import static java.lang.Integer.MAX_VALUE;
public class MasterVariablesDemo {

    // 1. TRANSIENT & VOLATILE MODIFIERS (Class-level field variables only)
    // transient: Tells Java's Serialization engine NOT to save this variable to a file.
    // volatile: Tells the CPU to read this directly from main memory, not from a core cache.
    transient int sensitiveData = 9999;
    volatile boolean flag = true;

    // A variable name that matches our static import above to test precedence
    int MAX_VALUE = 500; 

    public static void main(String[] args) {
        MasterVariablesDemo demo = new MasterVariablesDemo();
        
        // ==========================================
        // 1. STATIC IMPORT PRECEDENCE TRAP
        // ==========================================
        System.out.println("--- 1. NAMESPACE PRECEDENCE ---");
        // Direct access uses the statically imported variable
     //   System.out.println("Statically Imported Max Value: " + MAX_VALUE); // Prints 2147483647
        // Object reference bypasses the import to use the instance field
        System.out.println("Instance Field Value: " + demo.MAX_VALUE); // Prints 500

        // ==========================================
        // 2. LOOP DECLARATION SCOPE TRAP
        // ==========================================
        System.out.println("\n--- 2. LOOP SCOPE LIFE CYCLE ---");
        for (int i = 0; i < 3; i++) {
            System.out.println("Loop variable i: " + i);
        }
        // System.out.println(i); // COMPILATION ERROR! 'i' was born and died strictly inside the loop block.

        // ==========================================
        // 3. VARARGS VARIABLE TRAP
        // ==========================================
        System.out.println("\n--- 3. VARARGS VARIANT ---");
        demo.printNumbers(10, 20, 30); // Passes 3 integers
        demo.printNumbers();           // Passes 0 integers (creates an empty array automatically!)
    }

    // Varargs allows a method to accept zero or multiple arguments.
    // Behind the scenes, 'nums' is converted into a standard array: int[] nums
    public void printNumbers(int... nums) {
        System.out.println("Received argument count: " + nums.length);
        if (nums.length > 0) {
            System.out.println("First element: " + nums[0]);
        }
    }
}
