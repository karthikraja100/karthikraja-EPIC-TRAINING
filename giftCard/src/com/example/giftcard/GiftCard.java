package com.example.giftcard;

import java.util.Scanner;

public class GiftCard {
	Scanner in = new Scanner(System.in);
	int giftCardId;
	int cusId;
	int pin;
	float cardBalance;
	String cardStatus;
	String cardLevel;
	int rewardPoints;

	GiftCard[] giftCardArr = new GiftCard[100];
	int index = 0;
	Transaction[] transactionArr = new Transaction[100];

	int transactionIndex = 0;

	GiftCard() {}

	GiftCard(int id, int cusId, int pin, float bal,
	         String status, int rewardPoints, String level) {

	    this.giftCardId = id;
	    this.cusId = cusId;
	    this.pin = pin;
	    this.cardBalance = bal;
	    this.cardStatus = status;
	    this.rewardPoints = rewardPoints;
	    this.cardLevel = level;
	}

	void createCard(Customer cus) {

	    

	    System.out.println("Enter the customer id:");
	    int cusId = in.nextInt();

	    // Check whether customer exists
	    if (cusId < 0 || cusId >= cus.index || cus.cusArr[cusId] == null) {
	        System.out.println("Customer not found");
	        return;
	    }

	    System.out.println("Enter the customer pin:");
	    int pin = in.nextInt();

	    System.out.println("Enter the customer cardBal:");
	    float cardBal = in.nextFloat();

	    // Check customer balance
	    if (cus.cusArr[cusId].accBalance < cardBal) {
	        System.out.println("Insufficient customer balance");
	        return;
	    }

	    // Deduct money from customer account
	    cus.cusArr[cusId].accBalance -= cardBal;

	    // Create gift card
	    GiftCard gc = new GiftCard(
	        index,
	        cusId,
	        pin,
	        cardBal,
	        "ACTIVE",
	        0,
	        "BEGINNER"
	    );

	    // Store gift card
	    giftCardArr[index] = gc;

	    System.out.println("Gift Card Created");
	    System.out.println("Card Number: " + gc.giftCardId);

	    index++;
	}
	void topUp(Customer cus) {

	    System.out.println("Enter Gift Card Number:");
	    int cardId = in.nextInt();

	    // Find card
	    GiftCard card = null;

	    for (int i = 0; i < index; i++) {

	        if (giftCardArr[i].giftCardId == cardId) {
	            card = giftCardArr[i];
	            break;
	        }
	    }

	    // Card not found
	    if (card == null) {
	        System.out.println("Gift Card not found");
	        return;
	    }

	    System.out.println("Enter PIN:");
	    int pin = in.nextInt();

	    // Validate PIN
	    if (card.pin != pin) {
	        System.out.println("Invalid PIN");
	        return;
	    }

	    // Check card status
	    if (card.cardStatus.equals("BLOCKED") ||
	        card.cardStatus.equals("CLOSED")) {

	        System.out.println("Card cannot be used for top-up");
	        return;
	    }

	    System.out.println("Enter Top-Up Amount:");
	    float amount = in.nextFloat();

	    // Find customer
	    Customer customer = cus.cusArr[card.cusId];

	    // Check customer balance
	    if (customer.accBalance < amount) {
	        System.out.println("Insufficient customer account balance");
	        return;
	    }

	    // Deduct from customer account
	    customer.accBalance -= amount;

	    // Add to gift card
	    card.cardBalance += amount;

	    System.out.println("Top-Up Successful");
	    System.out.println("Gift Card Balance: " + card.cardBalance);
	    System.out.println("Customer Account Balance: " + customer.accBalance);
	}
	void purchase() {

	    Scanner in = new Scanner(System.in);

	    System.out.println("Enter Gift Card Number:");
	    int cardId = in.nextInt();

	    GiftCard card = null;

	    for (int i = 0; i < index; i++) {

	        if (giftCardArr[i].giftCardId == cardId) {
	            card = giftCardArr[i];
	            break;
	        }
	    }

	    if (card == null) {
	        System.out.println("Gift Card not found");
	        return;
	    }

	    System.out.println("Enter PIN:");
	    int pin = in.nextInt();

	    if (card.pin != pin) {
	        System.out.println("Invalid PIN");
	        return;
	    }

	    if (!card.cardStatus.equals("ACTIVE")) {
	        System.out.println("Card is not active");
	        return;
	    }

	    System.out.println("Enter Purchase Amount:");
	    float amount = in.nextFloat();

	    if (card.cardBalance < amount) {
	        System.out.println("Insufficient Gift Card Balance");
	        return;
	    }

	    card.cardBalance -= amount;

	    // Create transaction
	    Transaction t = new Transaction(
	            transactionIndex,
	            card.giftCardId,
	            amount
	    );

	    // Store transaction
	    transactionArr[transactionIndex] = t;

	    // IMPORTANT
	    transactionIndex++;

	    System.out.println("Purchase Successful");
	    System.out.println("Transaction ID: " + t.transactionId);
	    System.out.println("Remaining Gift Card Balance: "
	            + card.cardBalance);
	}
	void displayTransactions() {

	    if (transactionIndex == 0) {
	        System.out.println("No transactions found");
	        return;
	    }

	    System.out.println("===== Transaction History =====");

	    for (int i = 0; i < transactionIndex; i++) {

	        transactionArr[i].displayTransaction();
	    }
	}
}
