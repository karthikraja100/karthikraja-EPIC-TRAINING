package arrays;
import java.util.Arrays;

public class AdvancedArrayDynamicDemo {

    public static void main(String[] args) {
        
        // ==========================================
        // 1. VARIABLE-LENGTH SLIDING WINDOW (Two-Pointer Track)
        // ==========================================
        System.out.println("--- 1. DYNAMIC SLIDING WINDOW ---");
        int[] inventory = {2, 3, 1, 2, 4, 3};
        int targetSum = 7; // Goal: Find the MINIMAL length of a contiguous subarray whose sum >= targetSum
        
        int minWindowLength = Integer.MAX_VALUE;
        int runningSum = 0;
        int leftPointer = 0;

        // The right pointer expands the window dynamically across the sequence
        for (int rightPointer = 0; rightPointer < inventory.length; rightPointer++) {
            runningSum += inventory[rightPointer];

            // Contract the window from the left as long as the condition is satisfied
            while (runningSum >= targetSum) {
                int currentWindowSize = rightPointer - leftPointer + 1;
                minWindowLength = Math.min(minWindowLength, currentWindowSize);
                
                runningSum -= inventory[leftPointer]; // Shrink window from the left
                leftPointer++;
            }
        }
        
        int finalResult = (minWindowLength == Integer.MAX_VALUE) ? 0 : minWindowLength;
        System.out.println("Minimal length of subarray matching target: " + finalResult); // Prints 2 ({4, 3})

        
        // ==========================================
        // 2. TWO-POINTER TWO-SUM PATTERN (Sorted Array Scan)
        // ==========================================
        System.out.println("\n--- 2. TWO-POINTER SORTED MATCHING ---");
        int[] sortedNumbers = {2, 7, 11, 15}; // Array MUST be pre-sorted for this pattern to work
        int searchTarget = 9;
        
        int low = 0;
        int high = sortedNumbers.length - 1;
        
        while (low < high) {
            int currentSum = sortedNumbers[low] + sortedNumbers[high];
            if (currentSum == searchTarget) {
                System.out.println("Match found at indices: " + low + " and " + high); // Prints 0 and 1
                break;
            } else if (currentSum < searchTarget) {
                low++;  // Sum is too small, move the low pointer up to grab a larger value
            } else {
                high--; // Sum is too large, move the high pointer down to grab a smaller value
            }
        }

        
        // ==========================================
        // 3. ARRAY SHALLOW CLONE DATA CORRUPTION TRAP
        // ==========================================
        System.out.println("\n--- 3. CLONING REF BOUNDARIES ---");
        int[] sourceArray = {100, 200, 300};
        
        // Using .clone() creates a safe, independent primitive data copy block on the heap
        int[] clonedArray = sourceArray.clone();
        clonedArray[0] = 999;
        
        System.out.println("Source Index 0: " + sourceArray[0]); // Prints 100! (Safely isolated)
        System.out.println("Cloned Index 0: " + clonedArray[0]); // Prints 999
    }
}

