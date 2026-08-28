package placementPrep;
import java.util.Arrays;
import java.util.List;
public class OneTraversal {
	

	
	    public static void main(String[] args) {

	        List<Integer> list = Arrays.asList(5, 2, 9, 1, 7);

	        int max = list.get(0);
	        int min = list.get(0);

	        for (int i = 1; i < list.size(); i++) {
	            int val = list.get(i);

	            if (val > max) {
	                max = val;
	            }

	            if (val < min) {
	                min = val;
	            }
	        }

	        System.out.println("Max = " + max);
	        System.out.println("Min = " + min);
	    }
	}

