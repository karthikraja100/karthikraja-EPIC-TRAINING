package com.example.javaclass;

public class Methods {
	
	public static int sum(int a , int b) {
		return a+b;
		
	}
	public static int sum(int a , int b,int c) {
		return a+b+c;
		
	}
	public static double sum(double a , double b) {
		return a+b;
		
	}
	public static void main(String[] args) {
		
		System.out.println(sum(5,10));// 2 int vals
		System.out.println(sum(6,30));// 3 int vals
		System.out.println(sum(6.5,3.5));//2 double vals

	}

}
