package glenmode.lcude.practices;

import java.util.Scanner;

public class PrimeNumber {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	int num=sc.nextInt();
	if(num<=1) {
		 System.out.println(false);
         return;
	}
	
	for(int i =2;i*i<=num;i++) {
		if(num%i==0) {
			System.out.println(false);
	         return;
		}
	}
	System.out.println(true);
}
}
