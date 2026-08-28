package placementPrep;

import java.util.HashSet;

public class LongestDistinctSubarray {

    public static int longestDistinct(int[] arr) {

        HashSet<Integer> set = new HashSet<>();

        int left = 0;
        int maxLen = 0;

        for (int right = 0; right < arr.length; right++) {

            while (set.contains(arr[right])) {
                set.remove(arr[left]);
                left++;
            }

            set.add(arr[right]);

            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 1, 2, 3, 4, 5};

        System.out.println(longestDistinct(arr));
    }
}