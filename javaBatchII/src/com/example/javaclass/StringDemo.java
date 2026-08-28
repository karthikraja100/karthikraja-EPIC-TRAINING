package com.example.javaclass;

public class StringDemo {
public static void main(String[] args) {
	StringBuilder sb = new StringBuilder("Hello");
	//append() - add at end 
	sb.append(" Java");
	
	System.out.println(sb);
	
	//replace() - replaces Chars
	System.out.println(sb.replace(0, 5, "HI"));
	StringBuilder ss = new StringBuilder("9876543210");
	System.out.println(ss.replace(2, 7, "******"));
	
	//reverse() - reverse string      
	System.out.println(sb.reverse());
	
	//delete() - remove characters
	System.out.println(sb.delete(0, 3));
	System.out.println(sb.deleteCharAt(0));
	
	//length() - get length
	System.out.println(sb.length());
	
	StringBuffer s = new StringBuffer("Hello");
	System.out.println(s.append(" World"));
	System.out.println(s.delete(3, 5));
	
}
}
