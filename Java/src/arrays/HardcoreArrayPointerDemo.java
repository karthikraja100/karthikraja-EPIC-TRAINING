package arrays;
import java.util.Arrays;

public class HardcoreArrayPointerDemo {

    public static void main(String[] args) {
        
        // ==========================================
        // TRAP 1: THE COVARIANT RUNTIME ARRAY FAULT
        // ==========================================
        System.out.println("--- 1. ARRAY COVARIANCE BLOWUP ---");
        
        // We declare an Object array but point it directly to a String array instance
        Object[] genericStorage = new String[3];
        genericStorage[0] = "Valid Text";
        
        try {
            // The compiler thinks this is completely legal (Integer IS an Object).
            // But at runtime, the real memory on the heap knows it is a String array!
            genericStorage[1] = 42; 
        } catch (ArrayStoreException e) {
            System.out.println("Caught Runtime Error: Cannot inject an Integer into a underlying String Array!");
        }

        
        // ==========================================
        // TRAP 2: THE POINTER SHADOW DUPLICATION MYSTERY
        // ==========================================
        System.out.println("\n--- 2. SHALLOW POINTER REFERENCE COPIES ---");
        int[] originalData = {1, 2, 3, 4, 5};
        
        // This DOES NOT clone the array. It just copies the stack memory address!
        int[] shadowPointer = originalData; 
        
        // Modifying the shadow array instantly alters the original array!
        shadowPointer[0] = 999;
        System.out.println("Original array at index 0 after shadow change: " + originalData[0]); // Prints 999!

        
        // ==========================================
        // TRAP 3: THE TWO-POINTER ELEMENT COMPACTION TRAP
        // ==========================================
        System.out.println("\n--- 3. TWO-POINTER IN-PLACE COMPACTION ---");
        int[] streamData = {0, 1, 0, 3, 12}; // Goal: Move all zeroes to the end in-place
        
        // Fast-pointer explores data, slow-pointer marks the boundary track placement
        int slow = 0;
        for (int fast = 0; fast < streamData.length; fast++) {
            if (streamData[fast] != 0) {
                // In-place value collection shift
                int temp = streamData[slow];
                streamData[slow] = streamData[fast];
                streamData[fast] = temp;
                slow++;
            }
        }
        System.out.println("Zeroes shifted optimally: " + Arrays.toString(streamData)); // [1, 3, 12, 0, 0]

        
        // ==========================================
        // TRAP 4: THE LARGE K MODULUS ROTATION CRASH
        // ==========================================
        System.out.println("\n--- 4. THE K-ROTATION OUT-OF-BOUNDS TRAP ---");
        int[] smallArray = {10, 20, 30};
        int rotationSteps = 14; // Massive rotation steps relative to an array size of 3
        
        // Without this vital check, the pointer logic below will instantly throw an OutOfBounds Exception!
        int effectiveSteps = rotationSteps % smallArray.length; 
        System.out.println("A rotation of 14 on size 3 simplifies down to: " + effectiveSteps + " steps");
        
        // Execute a simulated single shift check safely using our modulus anchor
        int[] targetTrack = new int[smallArray.length];
        for (int i = 0; i < smallArray.length; i++) {
            // Rotates elements forward to their correct wrapped index
            targetTrack[(i + effectiveSteps) % smallArray.length] = smallArray[i];
        }
        System.out.println("Safely wrapped rotation array output: " + Arrays.toString(targetTrack));
    }
}
