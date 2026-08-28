package placementPrep;

public class IntPlai {
public static void main(String[] args) {
	int a=121;
	int b=a;
	int rev=0;
	if(a<0) {
		System.out.println("not palindrome");
	}else {
	while (a>0) {
		int digit =a%10;
		rev=(rev*10)+digit;
		a/=10;
	}
	if(b==rev) {
		System.out.println("Pali");
	}else {
		System.out.println("Not");
	}
	}
}
}
