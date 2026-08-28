package Monday;

public class UltimateEdgeCasesDemo {

    public static void main(String[] args) {
        
        // ==========================================
        // 1. STRING POOL & IDENTITY (== vs .equals())
        // ==========================================
        System.out.println("--- 1. STRING POOL TRAPS ---");
        
        String str1 = "Java"; // Created in the optimization String Pool
        String str2 = "Java"; // Reuses the same memory reference from the pool
        String str3 = new String("Java"); // Forces a brand new object on the heap
        
        // '==' compares memory locations, '.equals()' compares the actual text content
        System.out.println("str1 == str2: " + (str1 == str2)); // Prints true (Same address)
        System.out.println("str1 == str3: " + (str1 == str3)); // Prints false (Different address!)
        System.out.println("str1.equals(str3): " + str1.equals(str3)); // Prints true (Same text)

        
        // ==========================================
        // 2. ARRAY REFERENCE COPIES (Shallow Copy)
        // ==========================================
        System.out.println("\n--- 2. ARRAY REFERENCE TRAPS ---");
        
        int[] originalArray = {10, 20, 30};
        int[] copiedArray = originalArray; // Copies the REFERENCE address, not the data!
        
        copiedArray[0] = 99; // Changing the copy affects the original array
        
        System.out.println("Original Array index 0: " + originalArray[0]); // Prints 99!

        
        // ==========================================
        // 3. LOGICAL SHORT-CIRCUIT EVALUATION
        // ==========================================
        System.out.println("\n--- 3. SHORT-CIRCUIT EVALUATION ---");
        
        int testValue = 10;
        
        // '&&' stops instantly if the first condition is false. The second part never runs!
        boolean result = (testValue > 50) && ((testValue = 500) > 100);
        
        System.out.println("Result: " + result);       // Prints false
        System.out.println("testValue remains: " + testValue); // Prints 10 (Skipped modification!)

        
        // ==========================================
        // 4. THE NULL POINTER EXCEPTION (NPE) TRAP
        // ==========================================
        System.out.println("\n--- 4. THE NULL REFERENCE TRAP ---");
        
        String secureText = null; // Holds no memory reference address
        
        try {
            // Attempting to use a method on a null reference crashes the program
            int length = secureText.length(); 
        } catch (NullPointerException e) {
            System.out.println("Caught Expected Error: Cannot call methods on null references!");
        }
    }
}

