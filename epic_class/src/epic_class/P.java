package epic_class;

import java.util.Scanner;

public class P {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Num -->");
	int n = sc.nextInt();
	 for (int i = 1; i <= n; i++) {

         // Print spaces
         for (int j = 1; j <= n - i; j++) {
             System.out.print(" ");
         }

         // Print stars
         for (int j = 1; j <= (2 * i - 1); j++) {
             System.out.print("*");
         }

         System.out.println();
     
	}
	sc.close();
}
}
