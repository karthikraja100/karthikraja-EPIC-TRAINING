package placementPrep;
import java.util.Scanner;

public class PrimeExamples {

	public static boolean isPrime(int n) {
		if (n <= 1)
			return false;
		if (n == 2)
			return true;
		if (n % 2 == 0)
			return false;

		for (int i = 3; i * i <= n; i += 2) {
			if (n % i == 0)
				return false;
		}
		return true;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();

		int nxt=n+1;
		while(!isPrime(nxt)) {
			nxt++;
		}
		System.out.println(nxt);
		for (int i = 1; i <= 100; i+=2) {
            if (isPrime(i)) {
                System.out.print(i + " ");
            }
        }
	}
}
