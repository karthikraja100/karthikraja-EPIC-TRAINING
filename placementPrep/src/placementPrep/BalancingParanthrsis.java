package placementPrep;

import java.util.Scanner;
import java.util.Stack;

public class BalancingParanthrsis {

	public static boolean isBalanced(String str) {
		Stack<Character> stack = new Stack<>();

		for(int i = 0; i < str.length(); i++) {
		    char c = str.charAt(i);

			if (c == '(' || c == '{' || c == '[') {
				
				stack.push(c);
			}

			else if (c == ')' || c == '}' || c == ']') {

				if (stack.isEmpty()) {
					System.out.println("Mismatch at index " + i);				    
					return false;
				}

				char top = stack.pop();

				// matching logic here
				if(c == ')' && top != '(') {
					System.out.println("Mismatch at index " + i);	
				    return false;
				}
				if(c == '}' && top != '{') {
					System.out.println("Mismatch at index " + i);	
				    return false;
				}
				if(c == ']' && top != '[') {
					System.out.println("Mismatch at index " + i);	
					return false;
				}
				    
				
			}

		}
		return stack.isEmpty();
	}


	public static boolean isBalanced1(String str) {

	    int count = 0;

	    for(char c : str.toCharArray()) {

	        if(c == '(') {
	            count++;
	        }
	        else if(c == ')') {
	            count--;

	            if(count < 0) {
	                return false;
	            }
	        }
	    }

	    return count == 0;
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str = sc.nextLine();

		System.out.println(isBalanced(str));
		System.out.println(isBalanced1(str));
	}
}
