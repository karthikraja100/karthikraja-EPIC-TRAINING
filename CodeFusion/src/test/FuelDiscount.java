package test;
import java.util.Scanner;

public class FuelDiscount {
    public static void main(String[] args) {
        Scanner s1 = new Scanner(System.in);
        System.out.println("Enter fuel type (Petrol/Diesel):");
        String fuelType = s1.next();
        System.out.println("Enter quantity in liters:");
        int quantity = s1.nextInt();
        int discount = 0;
        if (fuelType.equalsIgnoreCase("Petrol") && quantity > 20) {
            discount = 2 * quantity;
        } else if (fuelType.equalsIgnoreCase("Diesel") && quantity > 25) {
            discount = 3 * quantity;
        }
        if (discount > 0) {
            System.out.println("Discount Applied: ₹" + discount);
        } else {
            System.out.println("No Discount");
        }
        s1.close();
    }
}

