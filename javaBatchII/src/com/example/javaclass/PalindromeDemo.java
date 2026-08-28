package com.example.javaclass;

public class PalindromeDemo {
public static void main(String[] args) {
	String str = "DoG";
	String sb = new StringBuilder(str).reverse().toString();	
System.out.println(str.equals(sb)?"Palindrome" : "Not Palindrome");
}
}
