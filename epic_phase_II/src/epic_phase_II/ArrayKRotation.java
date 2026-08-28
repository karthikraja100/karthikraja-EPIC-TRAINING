package epic_phase_II;

import java.util.Scanner;

public class ArrayKRotation {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println(" size of array : ");
	int n =sc.nextInt();
	int[] arr = new int[n];
	for(int i=0;i<n;i++) {
		arr[i]=sc.nextInt();
	}
	System.out.println("Key : ");
	int k=sc.nextInt();
	k=k%n;
	for(int i=0;i<k;i++){
		int first = arr[0]; // last = arr[n-1]
		
		for(int j=0; j<n-1;j++) {//i = n-1;i>=0;i--
			arr[j]=arr[j+1];//arr[i] = arr[i-1]
		}
		arr[n-1]=first;//arr[0]=last
		
	}
	for(int num : arr) {
		System.out.print(num+" ");
	}
	
}
}
