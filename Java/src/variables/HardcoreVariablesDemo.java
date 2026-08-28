package variables;

public class HardcoreVariablesDemo {

    // 1. INSTANCE VARIABLE (Lives on Heap)
    int value = 10; 
    
    // 2. STATIC VARIABLE (Lives in Global Class Memory)
    static int sharedValue = 20;

    public static void main(String[] args) {
        // TRAP 1: Local variable declared but NOT initialized
        int uninitializedLocal; 
        
        // System.out.println(uninitializedLocal); // COMPILATION ERROR! Local variables have no defaults.

        // TRAP 2: Accessing variables from a static context
        // System.out.println(value); // COMPILATION ERROR! Static main cannot see instance variable 'value' directly.
        System.out.println("1. Static Access: " + sharedValue); // Works perfectly! Prints 20

        // Create an instance to bypass the static block restriction
        HardcoreVariablesDemo objectHandle = new HardcoreVariablesDemo();
        objectHandle.shadowingTrap(30);
    }

    public void shadowingTrap(int value) {
        // TRAP 3: VARIABLE SHADOWING
        // The parameter 'value' (30) shadows the instance variable 'value' (10)
        System.out.println("2. Shadowed Value: " + value); // Prints 30
        
        // TRAP 4: USING 'this' TO BREAK SHADOWING
        // 'this.value' explicitly bypasses the local parameter to grab the heap instance variable
        System.out.println("3. Original Instance Value: " + this.value); // Prints 10

        // TRAP 5: BLOCK SCOPE
        {
            int blockScopedVariable = 99;
            System.out.println("4. Inside Block: " + blockScopedVariable); // Prints 99
        }
        // System.out.println(blockScopedVariable); // COMPILATION ERROR! Variable died when the block closed.
    }
}
