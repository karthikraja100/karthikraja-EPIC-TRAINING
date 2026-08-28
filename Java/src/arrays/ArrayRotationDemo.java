package arrays;
import java.util.Arrays;

public class ArrayRotationDemo {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5, 6, 7};
        int k = 3; // Shift right by 3 spaces

        System.out.println("Before Rotation: " + Arrays.toString(numbers));
        rotateRight(numbers, k);
        System.out.println("After Rotation:  " + Arrays.toString(numbers));
    }

    public static void rotateRight(int[] arr, int k) {
        if (arr == null || arr.length <= 1) return;

        // TRAP PREVENTER: If k is larger than the array length, use modulo!
        // e.g., Rotating an array of size 5 by 12 steps is identical to rotating it by 2 steps.
        k = k % arr.length; 

        // Step 1: Reverse the entire macro array
        reverseRange(arr, 0, arr.length - 1); // Changes to: {7, 6, 5, 4, 3, 2, 1}

        // Step 2: Reverse the first 'k' element block
        reverseRange(arr, 0, k - 1);          // Changes to: {5, 6, 7, 4, 3, 2, 1}

        // Step 3: Reverse the remaining trailing element block
        reverseRange(arr, k, arr.length - 1); // Changes to: {5, 6, 7, 1, 2, 3, 4}
    }

    // Helper method to execute a targeted two-pointer reversal bounded by index variables
    private static void reverseRange(int[] arr, int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }
}
