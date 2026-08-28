package placementPrep;
import java.util.HashMap;

public class WordCount {

	    public static void main(String[] args) {

	        String str = "java is easy java is fun";

	        HashMap<String, Integer> map = new HashMap<>();

	        String[] words = str.toLowerCase().split("\\s+");

	        for (String word : words) {
	            map.put(word, map.getOrDefault(word, 0) + 1);
	        }

	        System.out.println(map);
	    }
	
}
