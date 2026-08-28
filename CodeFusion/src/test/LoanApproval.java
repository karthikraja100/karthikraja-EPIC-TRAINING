package test;
import java.util.Scanner;
public class LoanApproval {

    public static void main(String[] args) {
        Scanner s1 = new Scanner(System.in);

        System.out.print("Enter Credit Score: ");
        int creditScore = s1.nextInt();
        System.out.print("Enter Monthly Income (₹): ");
        int monthlyIncome = s1.nextInt();
        System.out.print("Enter Existing Loan EMI (₹): ");
        int existingLoanEMI = s1.nextInt();
        double emiPercentage = (double) existingLoanEMI / monthlyIncome * 100;
        
        if (creditScore >= 700 && monthlyIncome >= 25000 && emiPercentage <= 40) {
            System.out.println("Loan Approved");
        } else {
            System.out.println("Loan Rejected");
        }

        s1.close();
    }
}
