package zoho2;
import java.util.*;
public class Xword {
public static void main(String args[]) {
	System.out.println("enter word");
	Scanner s=new Scanner(System.in);
	String word=s.next();
	
	int l=word.length();
	for(int i=0;i<l;i++) {//outer loop row
	for(int j=0;j<l;j++) {//inner loop column
		if(i==j || i+j==l-1) {//left to right diagnol check same row and col print letter
							  //right to left diagnol if sum of row col less than l-1
			System.out.print(word.charAt(j));
		}
		else {
			System.out.print(" ");
		}
	}
	System.out.println();
	}
}
}
