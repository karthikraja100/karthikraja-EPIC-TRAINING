package arrays;
import java.util.Arrays;

public class SlidingWindowAndCycleDemo {

    public static void main(String[] args) {
        
        // ==========================================
        // 1. THE SLIDING WINDOW PATTERN (Fixed Window)
        // ==========================================
        System.out.println("--- 1. OPTIMAL SLIDING WINDOW ---");
        int[] scores = {2, 1, 5, 1, 3, 2};
        int windowSize = 3; // Goal: Find the maximum sum of 3 consecutive elements
        
        // Naive approach uses nested loops: O(n * k). 
        // Sliding Window updates the sum by subtracting the element leaving and adding the one entering: O(n).
        int currentWindowSum = 0;
        for (int i = 0; i < windowSize; i++) {
            currentWindowSum += scores[i]; // First window sum: 2 + 1 + 5 = 8
        }
        
        int maxWindowSum = currentWindowSum;
        
        // Slide the window across the remaining elements of the array
        for (int i = windowSize; i < scores.length; i++) {
            // Subtract the element falling out of the left side, add the element entering the right side
            currentWindowSum += scores[i] - scores[i - windowSize];
            maxWindowSum = Math.max(maxWindowSum, currentWindowSum);
        }
        System.out.println("Maximum contiguous subarray sum: " + maxWindowSum); // Prints 9 (5+1+3)

        
        // ==========================================
        // 2. FAST & SLOW POINTER PATTERN (Floyd's Cycle Detection)
        // ==========================================
        System.out.println("\n--- 2. TORTOISE AND HARE DUPLICATE TRACKING ---");
        // An array of size n containing numbers from 1 to n-1 (guarantees exactly one duplicate)
        int[] indexChain = {1, 3, 3, 2, 2}; 
        
        // Step 1: Use array indices as memory node pointers to find an intersection cycle
        int slowPointer = indexChain[0];
        int fastPointer = indexChain[0];
        
        do {
            slowPointer = indexChain[slowPointer];               // Moves 1 node forward
            fastPointer = indexChain[indexChain[fastPointer]];   // Moves 2 nodes forward
        } while (slowPointer != fastPointer);
        
        // Step 2: Find the entrance to the cycle (the exact duplicate number)
        int entranceTracker = indexChain[0];
        while (entranceTracker != slowPointer) {
            entranceTracker = indexChain[entranceTracker];
            slowPointer = indexChain[slowPointer];
        }
        System.out.println("Found duplicate value using O(1) space: " + entranceTracker); // Prints 2
    }
}
