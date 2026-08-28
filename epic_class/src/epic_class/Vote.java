package epic_class;

import java.util.Scanner;

public class Vote {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter Your Age --> ");
	int age = sc.nextInt();
	if(age>18) {
		System.out.println("You Are Eligible To Vote :)");
	}else {
		System.out.println("You Are Not Eligible To Vote :(");
	}
}
}
