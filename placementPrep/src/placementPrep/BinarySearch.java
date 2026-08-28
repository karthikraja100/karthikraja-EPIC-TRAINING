package placementPrep;
import java.util.Scanner;

public class BinarySearch {

    public static int binarySearch(int[] arr, int target) {

        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            if (arr[mid] == target)
                return mid;

            else if (target < arr[mid])
                right = mid - 1;

            else
                left = mid + 1;
        }

        return left;
    }

    public static void main(String[] args) {

        int[] arr = {10, 20, 40, 50};

        System.out.println(binarySearch(arr, 30));
    }
}