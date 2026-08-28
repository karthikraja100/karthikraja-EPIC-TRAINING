package test;

import java.util.Scanner;

public class TollBooth {
    public static void main(String[] args) {
    	Scanner s1 = new Scanner(System.in);
    	System.out.println("Vehicle Type : ");
        String vehicleType = s1.next();
        System.out.println("Toll Fee: ₹" + calculateToll(vehicleType));
        s1.close();
    }

    public static int calculateToll(String vehicleType) {
        switch (vehicleType.toLowerCase()) {
            case "car":
                return 50;
            case "truck":
                return 100;
            case "bike":
                return 20;
            default:
                return 0; 
        }                
    }
}


