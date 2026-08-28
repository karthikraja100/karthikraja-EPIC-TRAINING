package com.example.giftcard;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Customer cus = new Customer();
		GiftCard gc = new GiftCard();
		while (true) {
			System.out.println("1. Create Customer");
			System.out.println("2. Display Customer");
			System.out.println("3. Create Gift Card");
			System.out.println("4. Gift Card Top-Up");
			System.out.println("5.Purchase");
			System.out.println("6.Transaction");
			System.out.println("Enter your Choice:");
			int choice = sc.nextInt();
			switch (choice) {
			case 1 -> cus.createCust();
			case 2 -> cus.displayCus(gc);
			case 3 -> gc.createCard(cus);
			case 4 -> gc.topUp(cus);
			case 5 -> gc.purchase();
			case 6 -> gc.displayTransactions();
			default -> System.out.println("Invalid Choice :<");
			}
		}
	}
}
