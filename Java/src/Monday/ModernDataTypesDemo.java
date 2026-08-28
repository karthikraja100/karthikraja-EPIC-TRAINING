package Monday;
import java.util.Optional;

public class ModernDataTypesDemo {

    // 1. THE RECORD TYPE (Java 14+)
    // A special, immutable data type used purely to hold data. 
    // Java automatically generates fields, constructor, getters, equals(), and hashCode()!
    public record Student(int id, String name) {}

    public static void main(String[] args) {
        
        // ==========================================
        // 1. WORKING WITH RECORDS
        // ==========================================
        System.out.println("--- 1. MODERN RECORD DATA TYPE ---");
        Student student1 = new Student(101, "Alice");
        
        // Automatically prints clean data instead of memory hash code
        System.out.println("Student Object: " + student1); 
        System.out.println("Accessing field directly via getter: " + student1.name());

        
        // ==========================================
        // 2. MULTI-LINE TEXT BLOCKS (Java 15+)
        // ==========================================
        System.out.println("\n--- 2. MULTI-LINE TEXT BLOCKS ---");
        
        // Uses triple quotes """. Preserves formatting, line breaks, and quotes without escape characters (\n or \")
        String jsonPayload = """
                {
                    "status": "Success",
                    "score": 100
                }
                """;
        System.out.println(jsonPayload);

        
        // ==========================================
        // 3. PATTERN MATCHING FOR INSTANCEOF (Java 16+)
        // ==========================================
        System.out.println("--- 3. PATTERN MATCHING INSTANCEOF ---");
        
        Object genericData = "Exam Champion";
        
        // Checks the type AND automatically casts it to a usable variable 'str' in one step
        if (genericData instanceof String str) {
            System.out.println("Data is a String of length: " + str.length());
        }

        
        // ==========================================
        // 4. THE OPTIONAL TYPE (Java 8+)
        // ==========================================
        System.out.println("\n--- 4. OPTIONAL CONTAINER DATA TYPE ---");
        
        // A container object that may or may not contain a non-null value to safely avoid NullPointerExceptions
        Optional<String> nullableGreeting = Optional.ofNullable(getDatabaseValue());
        
        // Provide a safe fallback value if the data is completely missing
        String safeOutput = nullableGreeting.orElse("Default Safe Value");
        System.out.println("Safe Output Result: " + safeOutput);
    }

    // Helper method that returns null simulating an empty database cell
    private static String getDatabaseValue() {
        return null; 
    }
}
