package glenmode.lcude.practices;

public class PaliNum {
public static void main(String[] args) {
	int num=121,res=0;
	int og=num;
	while(num>0) {
		int digit = num%10;
		res=(res*10)+digit;
		num/=10;
		
	}
	if(res==og)
	System.out.println("true");
}
}
