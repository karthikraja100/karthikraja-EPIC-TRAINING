package test;

public class Triangle {
public static void main(String[] args) {
	int n=5,num=1;
	for(int i=1;i<=n;i++) {
		for(int j=1;j<=i;j++) {
			System.out.print(num++);
		}
		System.out.println();
	}
	System.out.println();
	//num
	for(int i=1;i<=n;i++) {
		for(int j=1;j<=i;j++) {
			System.out.print(i);
		}
		System.out.println();
	}
	System.out.println();
	//samenum
	for(int i=1;i<=n;i++) {
		for(int j=1;j<=i;j++) {
			System.out.print(j);
		}
		System.out.println();
	}
	System.out.println();
	//reverse
	for(int i=n;i>=1;i--) {
		for(int j=1;j<=i;j++) {
			System.out.print('*');
		}
		System.out.println(" ");
	}
	//floyd 
	for(int i=1;i<=n;i++) {
		for(int j=1;j<=i;j++) {
			System.out.print(num+" ");
			num++;
		}
		System.out.println();
	}
	System.out.println();
	//char
	for(int i=0;i<=n;i++) {
		for(char c='A';c<'A'+i;c++) {
			System.out.print(c);
		}System.out.println();
	}
}
}
