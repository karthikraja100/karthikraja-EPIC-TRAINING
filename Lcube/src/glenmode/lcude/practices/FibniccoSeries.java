package glenmode.lcude.practices;

public class FibniccoSeries {
public static void main(String[] args) {
	int num=10;
	int n1=0,n2=1;
	for(int i=0;i<num;i++) {
		System.out.println(n1);
		int nxt=n1+n2;
		n1=n2;
		n2=nxt;
		
	}
}
}
