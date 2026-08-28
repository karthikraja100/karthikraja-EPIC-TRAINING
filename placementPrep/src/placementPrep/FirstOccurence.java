package placementPrep;

public class FirstOccurence {
	public static int firstOccurrence(int[] arr, int target) {

	    int left = 0;
	    int right = arr.length - 1;
	    int ans = -1;

	    while(left <= right) {

	        int mid = left + (right - left) / 2;

	        if(arr[mid] == target) {
	            ans = mid;
	            right = mid - 1; // First Occurrence
	            // left = mid +1; Last Occurence
	        }

	        else if(target < arr[mid]) {
	            right = mid - 1;
	        }

	        else {
	            left = mid + 1;
	        }
	    }

	    return ans;
	}
	
	public static void main(String[] args) {
		  int[] arr = {10, 20, 20,30, 40, 50};

	        System.out.println(firstOccurrence(arr, 20));
	}
}
