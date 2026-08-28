package zoho2;
import java.util.Scanner;

public class ZellersCongruence {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter date (dd/mm/yyyy): ");
        String input = sc.nextLine();

        String[] date = input.split("/");

        int d = Integer.parseInt(date[0]);
        int m = Integer.parseInt(date[1]);
        int y = Integer.parseInt(date[2]);

        // January and February are treated as months 13 and 14
        if (m == 1) {
            m = 13;
            y--;
        } else if (m == 2) {
            m = 14;
            y--;
        }

        int K = y % 100;   // Year of the century
        int J = y / 100;   // Zero-based century

        int h = (d + (13 * (m + 1)) / 5 + K + K / 4 + J / 4 + (5 * J)) % 7;

        String[] day = {
                "Saturday",
                "Sunday",
                "Monday",
                "Tuesday",
                "Wednesday",
                "Thursday",
                "Friday"
        };

        System.out.println("Day: " + day[h]);

        sc.close();
    }
}