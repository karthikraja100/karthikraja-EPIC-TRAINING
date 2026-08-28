package epic_phase_II;

import java.util.Scanner;

public class MergeRemoveDuplicatesonSort {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of first array: ");
        int n = sc.nextInt();

        int[] arr1 = new int[n];

        System.out.println("Enter first array:");
        for (int i = 0; i < n; i++) {
            arr1[i] = sc.nextInt();
        }

        System.out.print("Enter size of second array: ");
        int m = sc.nextInt();

        int[] arr2 = new int[m];

        System.out.println("Enter second array:");
        for (int i = 0; i < m; i++) {
            arr2[i] = sc.nextInt();
        }

        int i = 0, j = 0;

        System.out.println("Merged Array Without Duplicates:");

        while (i < n && j < m) {

            if (arr1[i] < arr2[j]) {
                System.out.print(arr1[i] + " ");
                int temp = arr1[i];
                while (i < n && arr1[i] == temp) {
                    i++;
                }

            } else if (arr1[i] > arr2[j]) {
                System.out.print(arr2[j] + " ");
                int temp = arr2[j];
                while (j < m && arr2[j] == temp) {
                    j++;
                }

            } else {
                System.out.print(arr1[i] + " ");
                int temp = arr1[i];
                while (i < n && arr1[i] == temp) {
                    i++;
                }
                while (j < m && arr2[j] == temp) {
                    j++;
                }
            }
        }

        while (i < n) {
            System.out.print(arr1[i] + " ");
            int temp = arr1[i];
            while (i < n && arr1[i] == temp) {
                i++;
            }
        }

        while (j < m) {
            System.out.print(arr2[j] + " ");
            int temp = arr2[j];
            while (j < m && arr2[j] == temp) {
                j++;
            }
        }

        sc.close();
    }
}