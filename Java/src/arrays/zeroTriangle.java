package arrays;

import java.util.Scanner;

public class zeroTriangle {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = in.nextInt();

        int[][] arr = new int[n][n];

        System.out.println("Enter matrix:");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = in.nextInt();
            }
        }

        boolean lower = true;
        boolean upper = true;

        // Check lower triangular
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                // Elements above diagonal should be 0
                if (i < j && arr[i][j] != 0) {
                    lower = false;
                }

                // Elements below diagonal should be 0
                if (i > j && arr[i][j] != 0) {
                    upper = false;
                }
            }
        }

        if (lower) {
            System.out.println("Lower triangular matrix");
        } 
        else if (upper) {
            System.out.println("Upper triangular matrix");
        } 
        else {
            System.out.println("No triangular matrix");
        }

        in.close();
    }
}
