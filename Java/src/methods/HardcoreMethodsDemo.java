package methods;
public class HardcoreMethodsDemo {

    int instanceData = 50;
    static int staticData = 100;

    // ==========================================
    // TRAP 1: METHOD OVERLOADING AMBIGUITY (Widening vs Boxing)
    // ==========================================
    // Version A: Takes a long primitive
    public static void processNumber(long num) {
        System.out.println("1. Overload Resolution: Widened to long primitive.");
    }

    // Version B: Takes an Integer Wrapper object
    public static void processNumber(Integer num) {
        System.out.println("1. Overload Resolution: Autoboxed to Integer Object.");
    }


    // ==========================================
    // TRAP 2: PASS-BY-VALUE WITH PRIMITIVES
    // ==========================================
    public static void modifyPrimitive(int value) {
        value = value + 500; // Modifies local stack copy only!
    }


    // ==========================================
    // TRAP 3: PASS-BY-VALUE WITH OBJECT REFERENCES
    // ==========================================
    public static void modifyReference(int[] numbers) {
        numbers[0] = 999; // Modifies data inside the real heap object!
        
        // Reassigning the pointer to a brand-new object
        numbers = new int[]{11, 22, 33}; 
        numbers[0] = -1; // This change stays isolated to the new object copy
    }


    // ==========================================
    // TRAP 4: STATIC VS NON-STATIC CONTEXTS
    // ==========================================
    public static void staticContextMethod() {
        System.out.println("4. Static direct read: " + staticData);
        
        // System.out.println(instanceData); // COMPILATION ERROR! Cannot access instance field directly.
        // nonStaticMethod();                // COMPILATION ERROR! Cannot call non-static method directly.

        // Fix: You must explicitly instantiate an object to bridge the gap
        HardcoreMethodsDemo bridgeObj = new HardcoreMethodsDemo();
        System.out.println("4. Static indirect read: " + bridgeObj.instanceData);
        bridgeObj.nonStaticMethod();
    }

    public void nonStaticMethod() {
        System.out.println("4. Instance method successfully executed.");
    }


    // ==========================================
    // MAIN EXECUTION ENGINE
    // ==========================================
    public static void main(String[] args) {
        
        // Test Trap 1: Passing a primitive standard int (45)
        // Rule: Java prefers "Widening" an int to a long over "Autoboxing" it to an Integer object!
        int testInt = 45;
        processNumber(testInt); // Matches Version A (long num)


        // Test Trap 2: Primitive Pass-By-Value
        int originalValue = 10;
        modifyPrimitive(originalValue);
        System.out.println("2. Primitive Value outside method: " + originalValue); // Prints 10! Unchanged.


        // Test Trap 3: Object Reference Pass-By-Value
        int[] originalArray = {10, 20, 30};
        modifyReference(originalArray);
        System.out.println("3. Array index 0 outside method: " + originalArray[0]); // Prints 999! Changed.


        // Test Trap 4: Scoping context run
        staticContextMethod();
    }
}
