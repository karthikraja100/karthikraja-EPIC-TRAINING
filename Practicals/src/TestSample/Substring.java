package TestSample;
import java.util.*;
public class Substring {
public static void main (String[]a) {
	Scanner s=new Scanner(System.in);
	System.out.println("Enter the String ");
	String OG =s.next();
	System.out.println("SI ");
	int si = s.nextInt();
	System.out.println("EI ");
	int ei = s.nextInt();
	if(si<0||ei>OG.length()) {
		System.out.println("Invalid Indices");
	}else {
		String ES =OG.substring(si, ei);
		System.out.println("Extracted Portion of String :"+ES);
	 }	
    }
  }
