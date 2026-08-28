package epic_class;

import java.util.Scanner;
public class LargestOfTwo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter two numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        if (a == b) {
            System.out.println("Both are Equal");
        } 
        else if(a>b){
        	System.out.println("Largest is a= " + a);
        }else {
        	System.out.println("Largest is b = " + b);
        }
            
        }

        
    }
