package zoho2;

import java.util.Scanner;

public class AtrenativeSort {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	int n = sc.nextInt();
	int arr[]= new int[n];
	
	for(int i=0;i<n;i++) {
		arr[i]=sc.nextInt();
	}
//	// Bubble Sort
//    for(int i = 0; i < n - 1; i++) {
//        for(int j = 0; j < n - i - 1; j++) {
//            if(arr[j] > arr[j + 1]) {
//               int temp = arr[j];
//                arr[j] = arr[j + 1];
//                arr[j + 1] = temp;
//            }
//        }
//    }
	
	int left=0,right=n-1;
	
	while(left<=right) {
		if(left==right) {
			System.out.println(arr[left]);
			break;
		}
		System.out.print(arr[right] + " "+ arr[left]);
		left++;
		right--;
		
	}
	
}
}
