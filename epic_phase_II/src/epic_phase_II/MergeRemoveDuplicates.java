package epic_phase_II;

import java.util.Arrays;
import java.util.Scanner;
import java.util.stream.IntStream;

public class MergeRemoveDuplicates {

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

	        int[] result =IntStream.concat(Arrays.stream(arr1), Arrays.stream(arr2)).toArray();
	        
	        
	        for (int i = 0; i < result.length; i++) {
	            boolean found = false;

	            for (int j = 0; j < i; j++) {
	                if (result[i] == result[j]) {
	                    found = true;
	                    break;
	                }
	            }

	            if (!found) {
	                System.out.print(result[i] + " ");
	            }
	        }
	   
	    }
	
}
