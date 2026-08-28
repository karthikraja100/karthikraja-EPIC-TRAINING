package arrays;
import java.util.Arrays;

public class ArrayReversalDemo {
    public static void main(String[] args) {
        int[] dataset = {10, 20, 30, 40, 50};
        
        System.out.println("Original: " + Arrays.toString(dataset));
        reverseInPlace(dataset);
        System.out.println("Reversed: " + Arrays.toString(dataset));
    }

    public static void reverseInPlace(int[] arr) {
        // Handle edge cases: null or single-element arrays need no work
        if (arr == null || arr.length <= 1) return;

        int left = 0;
        int right = arr.length - 1;

        // Loop runs exactly length/2 times
        while (left < right) {
            // Standard XOR or Temporary Variable Swap
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            // March pointers toward the center axis
            left++;
            right--;
        }
    }
}
