package epic_phase_II;

public class ChangingNegatives {
public static void main(String[] args) {
	int arr[]= {4,7,-2,5,-7,1,8,-3};
	int n=arr.length;
	
	for(int i=0;i<n;i++) {
		if(arr[i]<0) {
			System.out.print(arr[i]+" ");
		}
	}
	for(int i=0;i<n;i++) {
		if(arr[i]>0) {
			System.out.print(arr[i]+" ");
		}
	}
}
}
