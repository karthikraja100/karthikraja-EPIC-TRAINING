package placementPrep;

public class a {
public static void main(String[] args) {
	int num=121 ,b=num,res=0;
	if(num<0)
		System.out.println("m");
	while(num>0) {
		int digit=num%10;
		res=(res*10)+digit;
		num/=10;
	}
	if(b==res)
	System.out.println("S");
}
}
