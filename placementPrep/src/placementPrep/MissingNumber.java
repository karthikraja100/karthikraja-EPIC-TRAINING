package placementPrep;
import java.util.*;

public class MissingNumber {

	    public static void main(String[] args) {

	        int[] arr = {1, 2,3, 4, 6};
	        int n = 6;

	        int totalSum = n * (n + 1) / 2;

	        int arraySum = 0;
	        for (int num : arr) {
	            arraySum += num;
	        }

	        int missing = totalSum - arraySum;

	        System.out.println("Missing number = " + missing);
	        
	        int xor1 = 0;
	        int xor2 = 0;

	        for (int i = 1; i <= n; i++) {
	            xor1 ^= i;
	        }

	        for (int num : arr) {
	            xor2 ^= num;
	        }

	        int missing1 = xor1 ^ xor2;
	        
	        System.out.println(missing1);
	        
	        //TWO NUMs
	        int[] arr1 = {1, 2, 5, 6};
	        int N = 6;

	        Set<Integer> set = new HashSet<>();

	        for (int num : arr1) {
	            set.add(num);
	        }

	        for (int i = 1; i <= N; i++) {
	            if (!set.contains(i)) {
	                System.out.println(i);
	            }
	        }
	    }
	}

