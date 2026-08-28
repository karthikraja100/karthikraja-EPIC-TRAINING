package placementPrep;


import java.util.Arrays;

public class MergeDescending {

    public static int[] mergeDesc(int[] arr1, int[] arr2) {

        int n = arr1.length;
        int m = arr2.length;

        int[] result = new int[n + m];

        int i = n - 1;
        int j = m - 1;
        int k = 0;

        while (i >= 0 && j >= 0) {

            if (arr1[i] > arr2[j]) {
                result[k++] = arr1[i--];
            } else {
                result[k++] = arr2[j--];
            }
        }

        while (i >= 0) {
            result[k++] = arr1[i--];
        }

        while (j >= 0) {
            result[k++] = arr2[j--];
        }

        return result;
    }

    public static void main(String[] args) {

        int[] arr1 = {1, 3, 5, 7};
        int[] arr2 = {2, 4, 6, 8};

        System.out.println(Arrays.toString(mergeDesc(arr1, arr2)));
    }
}
