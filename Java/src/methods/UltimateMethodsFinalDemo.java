package methods;
public class UltimateMethodsFinalDemo {

    // ==========================================
    // 1. INHERITANCE METHOD OVERLOADING DOMINANCE
    // ==========================================
    public static void printType(Object obj) {
        System.out.println("1. Overload Result: Matched broad Object parameter.");
    }

    public static void printType(String str) {
        System.out.println("1. Overload Result: Matched specific String parameter.");
    }


    // ==========================================
    // 2. PASS-BY-VALUE: THE REFERENCE SWAP PROOF
    // ==========================================+
    public static void swapReferences(String first, String second) {
        // Attempting to swap memory addresses assigned to the parameters
        String temporary = first;
        first = second;
        second = temporary;
        // The parameters 'first' and 'second' are copies. Swapping them does nothing outside!
    }


    // ==========================================
    // 3. STRICT FLOATING-POINT MATHEMATICS
    // ==========================================
    // strictfp ensures floating-point calculations match precisely on every single CPU hardware platform.
    public strictfp double calculatePreciseRatio(double a, double b) {
        return (a * b) / (a + b);
    }


    // ==========================================
    // 4. PRIVATE METHOD HIDDEN ACCESSIBILITY TRAP
    // ==========================================
    static class ParentClass {
        private void secureAction() {
            System.out.println("Parent Action Run");
        }
    }

    static class ChildClass extends ParentClass {
        // This is NOT an override! A private method cannot be seen by subclasses.
        // This is a brand new, completely independent method that looks like an override.
        public void secureAction() {
            System.out.println("4. Child Independent Action Run.");
        }
    }


    // ==========================================
    // EXECUTION ENGINE
    // ==========================================
    public static void main(String[] args) {
        
        // Test Trap 1: Specificity Preference
        // Java always matches the most specific type possible in an inheritance tree.
        // String is a subclass of Object, so it wins the priority choice!
        printType("Hello Test"); // Prints the String version
        printType((Object) "Hello Test"); // Bypasses specific matching via explicit cast!


        // Test Trap 2: The Swap Illusion
        String nameA = "Alice";
        String nameB = "Bob";
        swapReferences(nameA, nameB);
        System.out.println("2. Swap Check: nameA is still " + nameA + ", nameB is still " + nameB); // Unchanged!


        // Test Trap 4: Private Override Illusion Run
        ChildClass testInstance = new ChildClass();
        testInstance.secureAction();
    }
}
