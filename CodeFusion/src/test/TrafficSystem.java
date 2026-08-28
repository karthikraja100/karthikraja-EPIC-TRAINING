package test;
import java.util.Scanner;
public class TrafficSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the maximum capacity of the road:");
        int maxCapacity = scanner.nextInt();
        System.out.println("Enter the current number of vehicles:");
        int currentVehicles = scanner.nextInt();

        double vehicleDensity = (double) currentVehicles / maxCapacity * 100;

        int signal;
        if (vehicleDensity > 80) {
            signal = 60;
        } else if (vehicleDensity > 50) {
            signal = 40;
        } else {
            signal = 20;
        }

        System.out.println(signal);

        scanner.close();
    }
}

