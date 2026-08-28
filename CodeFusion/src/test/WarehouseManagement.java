package test;
import java.util.Scanner;
public class WarehouseManagement {
	  public static void main(String[] args) {
		  Scanner s = new Scanner (System.in);
		  int current_stock=0;
		  int restock_quantity=0;
		  System.out.println("Enter currentStock and Restock :");
		  current_stock=s.nextInt();
		  restock_quantity=s.nextInt();
		  if (current_stock<10) {
		  int qty =restock_quantity;
		  System.out.println("Restocking: "+qty);
		  }else {
			  System.out.println("Stock Sufficient");
		  }
		  s.close();
}
}