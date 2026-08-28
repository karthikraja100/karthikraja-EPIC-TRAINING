package test;

import java.util.Scanner;
public class Ecommerce {
	 public static int CostCalc(int weight) {
	        if (weight <= 5) {
	            return 50;
	        } else if (weight >= 5 && weight <= 20) {
	            return 100;
	        } else {
	            return 200;
	        }
	    }
public static void main(String[]args) {
	Scanner s1 = new Scanner(System.in);
	System.out.println("Enter Weight in Kg :");
	int weight=s1.nextInt();
	System.out.println("Shipping Cost : "+ CostCalc(weight));
	s1.close();
}
}
