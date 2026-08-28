package test;
import java.util.*;
public class TransactionChecker {
    public static void main(String[] args) {
        Scanner s1 = new Scanner(System.in);       
        System.out.println("Enter the transaction amount:");
        int transAmount = s1.nextInt();        
        System.out.println("Enter the transaction time (24-hour format):");
        int transTime = s1.nextInt();
        if (transAmount > 50000 || transTime <= 9 || transTime >= 21) {
            System.out.println("Transaction Flagged as Fraud");
        } else {
            System.out.println("Transaction Approved");
        }        
        s1.close();
    }
}
