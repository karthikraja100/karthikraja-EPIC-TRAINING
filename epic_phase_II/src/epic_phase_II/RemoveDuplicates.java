package epic_phase_II;

import java.util.Iterator;
import java.util.Scanner;

public class RemoveDuplicates {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Size : ");
		int n = sc.nextInt();

		int[] arr = new int[n];

		System.out.println("Enter Array Elements:");

		for (int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
		}// int k=0 *two_pointer
		for (int i = 0; i < n; i++) {
			boolean found = false; // brute force
			for (int j = 0; j < i; j++) { //j<k
				if(arr[i]==arr[j]) {
					found=true;
					break;
				}
			}
			if(!found) {
				System.out.print(arr[i] + " ");
				//k++
				
				//for(int i=0; i<k; i++) sysout(arr[i])
			}
		}

	}

}
