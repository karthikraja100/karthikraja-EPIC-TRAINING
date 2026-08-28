package epic_phase_II;

import java.util.Scanner;

public class Frequency {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter Size : ");
		int n = sc.nextInt();

		int[] arr = new int[n];

		System.out.println("Enter Array Elements:");

		for (int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
		}

		for (int i = 0; i < n; i++) {
			boolean alreadyCounted = false;

			for (int j = 0; j < i; j++) {
				if (arr[i] == arr[j]) {
					alreadyCounted = true;
					break;
				}
				if (alreadyCounted) {
					continue;
				}

			}
			int count = 0;
			for (int j = 0; j < n; j++) {

				if (arr[i] == arr[j]) {
					count++;
				}

			}System.out.println(arr[i] + " " + count);
			
		}

	}

}
