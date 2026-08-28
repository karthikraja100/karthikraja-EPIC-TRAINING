package placementPrep;

import java.util.*;
public class RemoveInvalidParanthesis {

	    public static String makeValid(String str) {

	        Stack<Integer> stack = new Stack<>();
	        Set<Integer> remove = new HashSet<>();

	        for (int i = 0; i < str.length(); i++) {

	            char c = str.charAt(i);

	            if (c == '(') {
	                stack.push(i);
	            }

	            else if (c == ')') {

	                if (!stack.isEmpty()) {
	                    stack.pop();
	                } else {
	                    remove.add(i);
	                }
	            }
	        }

	        while (!stack.isEmpty()) {
	            remove.add(stack.pop());
	        }

	        StringBuilder result = new StringBuilder();

	        for (int i = 0; i < str.length(); i++) {
	            if (!remove.contains(i)) {
	                result.append(str.charAt(i));
	            }
	        }

	        return result.toString();
	    }

	    public static void main(String[] args) {

	        String str = "a(b))c(";

	        System.out.println(makeValid(str));
	    }
	}

