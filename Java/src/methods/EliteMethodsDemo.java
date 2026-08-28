package methods;
public class EliteMethodsDemo {

    // ==========================================
    // 1. VARARGS AMBIGUITY TRAP
    // ==========================================
    public static void display(int... nums) {
        System.out.println("Invoked Varargs int method");
    }

    public static void display(Integer... nums) {
        System.out.println("Invoked Varargs Integer method");
    }

    // ==========================================
    // 2. THE OVERLOADING RETURN TYPE MYSTERY
    // ==========================================
    public static int process(int x) { 
        return x * 2; 
    }
    
    // public static double process(int x) { return x * 2.0; } 
    // COMPILATION ERROR! Changing only the return type does NOT overload a method.

    // ==========================================
    // 3. COVARIANT RETURN TYPE DEMONSTRATION
    // ==========================================
    class Base {
        Object getInfo() { return "Generic Info"; }
    }

    class Derived extends Base {
        // Covariant Return Type: Overriding a method allows you to change 
        // the return type to a more specific subclass (String is a subclass of Object).
        @Override
        String getInfo() { return "Specific Class Info"; }
    }

    // ==========================================
    // 4. THE RECURSION STACK OVERFLOW MECHANIC
    // ==========================================
    public static void crashStack(int counter) {
        // A recursive method without a correct base case/termination escape boundary
        if (counter == 0) {
            return; // Base case look-alike
        }
        // Infinite recursion: because counter is positive and increments, it never hits 0!
        crashStack(counter + 1); 
    }

    public static void main(String[] args) {
        System.out.println("--- 1. AMBIGUOUS METHOD CALLS ---");
        
        // display(10, 20); 
        // COMPILATION ERROR! The compiler panics because both varargs signatures match 
        // this call equally well, resulting in an ambiguous reference error.
        System.out.println("display(10, 20) commented out to allow successful compilation.");

        System.out.println("\n--- 2. RECURSIVE BLOWUP PROTECTION ---");
        try {
            crashStack(1);
        } catch (StackOverflowError e) {
            // Every method call consumes a stack frame. Too many nested calls crashes the JVM.
            System.out.println("Caught StackOverflowError! Memory limit hit on execution stack thread.");
        }
    }
}
