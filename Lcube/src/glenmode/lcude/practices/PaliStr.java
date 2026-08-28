package glenmode.lcude.practices;

public class PaliStr {
public static void main(String[] args) {
	String s="Rac ecar";

	s=s.replaceAll("\\s+", "").toLowerCase();
	
	// StringBuilder
	String str = new StringBuilder(s).reverse().toString(); 
	System.out.println(s.equals(str));
	
	// two pointer
	int left=0;
	int right=s.length()-1;
	while(left<right) {
		if(s.charAt(left)!=s.charAt(right)) {
			System.out.println(false);
			return;
		}
		left++;
		right--;
	}
	System.out.println(true);
}
}
