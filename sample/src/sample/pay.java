package sample;
import java.io.*;
import java.util.*;

class PayException extends Exception {
    PayException(String message) {
        super(message);
    }
}

class Payout {
    void processPayout() throws PayException {
        int eno, bp;
        float da;
        Scanner s = new Scanner(System.in);
        System.out.println("Enter Employee Number and Basic Pay: ");
        eno = s.nextInt();
        bp = s.nextInt();
        if(bp < 25000) {
            throw new PayException("Basic Pay is below the required threshold.");
        } else {
            da = bp * 2 / 100.0f;
            System.out.printf("DA: %.2f%n", da);
        }
    }
}

public class pay {
    public static void main(String[] args) {
        Payout payout = new Payout();
        try {
            payout.processPayout();
        } catch(PayException e) {
            System.out.println(e.getMessage());
        }
    }
}
