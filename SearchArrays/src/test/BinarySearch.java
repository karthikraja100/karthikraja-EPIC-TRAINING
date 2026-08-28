package test;

import java.util.Arrays;

public class BinarySearch {

    public static int search(int arr[], int key) {
        Arrays.sort(arr); // sort first

        int left = 0, right = arr.length - 1;

        while (left <= right) {
            int mid = (left + right) / 2;

            if (arr[mid] == key) {
                return mid;
            } else if (arr[mid] < key) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return -1;
    }
}