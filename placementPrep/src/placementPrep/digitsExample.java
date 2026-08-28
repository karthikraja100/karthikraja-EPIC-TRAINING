package placementPrep;

public class digitsExample {
	public static void main(String[] args) {

	int num= 223 , sum=0;
	while(num>0) {
		int digit = num % 10; 
		sum +=digit; // Modify the program to calculate the product of digits. use res=1 and res*=digit
		num/=10;
		
	}
	System.out.println(sum);
	//Modify the program to count the number of digits in the integer.
	int num2=123 , count=0;
	while(num2>0) {
		int digit1 = num2 % 10;
		System.out.print(digit1);//to reverse the digits of an integer.
		count++;
		num2/=10;
	}
	System.out.println("\n"+count);
	
	//program to check whether a number is an Armstrong number.
	int number=153; 
	int og=number,res=0;
	int numOfDigits = String.valueOf(num).length();
	while(og!=0) {
		int digit=og%10;
		res+=Math.pow(digit, numOfDigits);
		og/=10;
	}if(res==number) {
	System.out.println("true");
	}else {
		System.out.println("false");
	}
	}

}
