package epic_phase_II;

import java.util.Arrays;

public class Sort {
	public static void main(String[] args) {
		int[] arr = {1,3,2,4,6,5};
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr.length;j++) {
				if(arr[j]>arr[i]) {
					int tmp=arr[j];
					arr[j]=arr[i];
					arr[i]=tmp;
					
				}
			}
		}
	System.out.print(Arrays.toString(arr));
	}

}
