package sample;
import java.io.*;
import java.util.*;

class PayExcep extends Exception{
	PayExcep(String msg){
		super(msg);
	}
}

class Payou{
	void processpay() throws PayExcep{
		 int eno, bp;
	        float da;
	        Scanner a =new Scanner(System.in);
	        System.out.println("Enter Employee Number and Basic Pay: ");
	        eno = a.nextInt();
	        bp = a.nextInt();
	        if(bp<25000) {
	        	throw new PayExcep("Basic pay is low");
	        }else {
	        	da= bp*2/100.0f;
	        	System.out.printf("DA: %.2f%n", da);
	        } 	
	 }
}
public class Paye {

	public static void main(String[] a) {
		Payou p = new Payou();
		try {
			p.processpay();
		}catch(PayExcep e) {
			System.out.println(e.getMessage());
		}
	}
}
