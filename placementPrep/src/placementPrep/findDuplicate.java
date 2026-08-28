package placementPrep;
import java.util.*;

public class findDuplicate {

	    public static void main(String[] args) {

	        List<Integer> list = Arrays.asList(1, 2, 2, 3, 3, 4, 5, 6, 6);

	        Set<Integer> seen = new HashSet<>();
	        Set<Integer> duplicates = new HashSet<>();

	        for (int num : list) {

	            if (!seen.add(num)) {
	                duplicates.add(num);
	            }
	        }

	        System.out.println(duplicates);
	    }
	}

