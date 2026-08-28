package Monday;
public class AdvancedDataTypesDemo {
    
    // Class-level variables to demonstrate Automatic Default Values
    static int defaultInt;
    static boolean defaultBoolean;
    static String defaultString;

    public static void main(String[] args) {
        
        // ==========================================
        // 1. DEFAULT VALUES (Only works for class fields, not local variables!)
        // ==========================================
        System.out.println("--- 1. AUTOMATIC DEFAULT VALUES ---");
        System.out.println("Default int: " + defaultInt);         // Prints 0
        System.out.println("Default boolean: " + defaultBoolean); // Prints false
        System.out.println("Default String: " + defaultString);   // Prints null

        
        // ==========================================
        // 2. TYPE CASTING (Converting one type to another)
        // ==========================================
        System.out.println("\n--- 2. TYPE CASTING ---");
        
        // Implicit (Widening) Casting: Small type to Large type (Automatic)
        int sampleInt = 45;
        double convertedDouble = sampleInt; 
        System.out.println("Implicit Cast (int to double): " + convertedDouble); // Prints 45.0

        // Explicit (Narrowing) Casting: Large type to Small type (Manual required)
        double sampleDouble = 9.78;
        int convertedInt = (int) sampleDouble; // Truncates the decimal part completely
        System.out.println("Explicit Cast (double to int): " + convertedInt);   // Prints 9

        
        // ==========================================
        // 3. WRAPPER CLASSES (Turning primitives into Objects)
        // ==========================================
        System.out.println("\n--- 3. WRAPPER CLASSES & UTILITIES ---");
        
        // Autoboxing: Primitive 'int' automatically converts to 'Integer' object
        Integer objectInteger = 100; 
        
        // Wrapper classes provide useful built-in helper methods
        System.out.println("Max possible Int value: " + Integer.MAX_VALUE);
        System.out.println("Min possible Int value: " + Integer.MIN_VALUE);
        
        // Parsing a String into a usable primitive number
        String numericText = "500";
        int parsedNumber = Integer.parseInt(numericText);
        System.out.println("Parsed String to Int: " + (parsedNumber + 100)); // Prints 600

        
        // ==========================================
        // 4. ALTERNATIVE NUMBER BASES (Literals)
        // ==========================================
        System.out.println("\n--- 4. NUMBER BASES & UNDERSCORES ---");
        
        int binaryNum = 0b1010;   // '0b' prefix = Binary (Base 2). 1010 in binary is 10
        int hexNum = 0x1A;        // '0x' prefix = Hexadecimal (Base 16). 1A in hex is 26
        int readableNum = 1_000_000; // Underscores can visually separate large numbers (Java 7+)

        System.out.println("Binary 0b1010 in Decimal: " + binaryNum);
        System.out.println("Hex 0x1A in Decimal: " + hexNum);
        System.out.println("Underscore Number: " + readableNum);
    }
}
