package com.example.giftcard;

public class Transaction {
	int transactionId;
	int giftCardId;
	float amount;

	Transaction(int transactionId, int giftCardId, float amount) {
		this.transactionId = transactionId;
		this.giftCardId = giftCardId;
		this.amount = amount;
	}

	void displayTransaction() {

		System.out.println("Transaction ID: " + transactionId);
		System.out.println("Gift Card ID: " + giftCardId);
		System.out.println("Purchase Amount: " + amount);
		System.out.println("----------------------");
	}
}
