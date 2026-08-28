package Monday;
public class DataTypesDemo {

    public static void main(String[] args) {
        
        // ==========================================
        // 1. PRIMITIVE DATA TYPES (Stored on Stack)
        // ==========================================
        
        // Integer types
        byte smallNumber = 125;                  // 1 byte: Range -128 to 127
        short mediumNumber = 32000;              // 2 bytes: Range -32,768 to 32,767
        int standardInteger = 2147483640;        // 4 bytes: Standard whole number
        long largeInteger = 9223372036854775807L;// 8 bytes: Note the 'L' suffix at the end

        // Floating-point types (Decimals)
        float singlePrecision = 3.14159f;        // 4 bytes: Note the 'f' suffix
        double doublePrecision = 3.141592653589; // 8 bytes: Default for decimals

        // Evaluation types
        boolean isJavaFun = true;                // 1 bit: true or false
        char letterGrade = 'A';                  // 2 bytes: Single character in single quotes

        
        // ==========================================
        // 2. NON-PRIMITIVE DATA TYPES (Stored on Heap)
        // ==========================================
        
        // String Type
        String textMessage = "Hello, Java Programmer!";

        // Array Type (Collection of integers)
        int[] luckyNumbers = {7, 11, 21};

        
        // ==========================================
        // 3. OUTPUT - PRINTING THE VALUES
        // ==========================================
        System.out.println("--- PRIMITIVE TYPES ---");
        System.out.println("Byte Value: " + smallNumber);
        System.out.println("Short Value: " + mediumNumber);
        System.out.println("Int Value: " + standardInteger);
        System.out.println("Long Value: " + largeInteger);
        System.out.println("Float Value: " + singlePrecision);
        System.out.println("Double Value: " + doublePrecision);
        System.out.println("Boolean Value: " + isJavaFun);
        System.out.println("Char Value: " + letterGrade);

        System.out.println("\n--- NON-PRIMITIVE TYPES ---");
        System.out.println("String Value: " + textMessage);
        System.out.println("Array First Element: " + luckyNumbers[0]);
    }
}

