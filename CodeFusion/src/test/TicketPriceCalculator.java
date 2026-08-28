package test;

public class TicketPriceCalculator {
    private int tp; 
    private int age; 
    public TicketPriceCalculator(int tp, int age) {
        this.tp = tp;
        this.age = age;
    }
    public void calculateFinalPrice() {
        int finalPrice;
        if (age <= 12) {
            finalPrice = tp / 2;
        } else if (age >= 60) {
            finalPrice = (int) (tp * 0.7); 
        } else {
            finalPrice = tp; 
        }

       System.out.println("The final ticket price is: " + finalPrice);
    }

    
    public static void main(String[] args) {
        TicketPriceCalculator c1 = new TicketPriceCalculator(2000, 10);
        c1.calculateFinalPrice();
        TicketPriceCalculator c2 = new TicketPriceCalculator(3000, 65);
        c2.calculateFinalPrice();
    }
}
