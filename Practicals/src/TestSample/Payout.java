package TestSample;
import java.io.*;
import java.util.*;
class PayException extends Exception{
	PayException(String msg){
		super(msg);
	}
}
class Process{
	void m() throws PayException{
		int eno ,bp;
		float da,hra,pf,np;
		Scanner s = new Scanner(System.in);
		System.out.println("Eno&Bp");
		eno=s.nextInt();
		bp=s.nextInt();
		if(bp<25000) {
			throw new PayException("bp is less");
		}else {
			da=bp*2/100;
			hra=bp*2/100;
			pf=bp*2/100;
			np=da+hra+bp-pf;
			System.out.println("netPay :"+np);
		}
	}
}
public class Payout {
	public static void main(String[]a) {
		Process p = new Process();
		try {
			p.m();
		}catch(PayException e) {
			System.out.println(e.getMessage());
		}finally {
			System.out.println("from finally");
		}
	
}
}

