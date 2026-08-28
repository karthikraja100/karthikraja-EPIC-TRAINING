package sample;
import java.util.*;
public class Extraction {
public static void main(String args[]) {
	Scanner s = new Scanner(System.in);
	System.out.println("Enter : ");
	String s1 = s.next();
	System.out.println("Enter si and ei : ");
	int si = s.nextInt();
	int ei = s.nextInt();
	if(si<0||ei>s1.length()||si>ei) {
		System.out.println("error");
	}
	else {
		String og=s1.substring(si, ei);
		System.out.println(og);
	}
}
}
