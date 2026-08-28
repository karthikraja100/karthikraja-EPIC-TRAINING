package com.example.giftcard;

import java.util.Scanner;

public class Customer {
 int custId;
 String cusName;
 float accBalance;
 Customer[] cusArr = new Customer[100];
 int index=0;
 Customer(){ }
 Customer(int id, String name, float bal) {
	    this.custId = id;
	    this.cusName = name;
	    this.accBalance = bal;
	}
 
 void createCust() {
	 Scanner sc = new Scanner (System.in);
	 System.out.println("Enter the Customer Name : ");
	 String name=sc.nextLine();
	 System.out.println("Enter the Customer Balance :");
	 float bal = sc.nextFloat();
	 Customer cus=new Customer(index,name,bal);
	 cusArr[index] = cus;
	 index++;
	 System.out.println("Customer created");
	 System.out.println("Customer ID: " + cus.custId);
 }
 
 void displayCus(GiftCard gc) {

	    for (int i = 0; i < index; i++) {

	        System.out.println("Customer ID: " + cusArr[i].custId);
	        System.out.println("Customer Name: " + cusArr[i].cusName);
	        System.out.println("Account Balance: " + cusArr[i].accBalance);

	        // Display gift card details
	        for (int j = 0; j < gc.index; j++) {

	            if (gc.giftCardArr[j].cusId == cusArr[i].custId) {

	                System.out.println("Gift Card Number: "
	                        + gc.giftCardArr[j].giftCardId);

	                System.out.println("Gift Card Balance: "
	                        + gc.giftCardArr[j].cardBalance);
	            }
	        }

	        System.out.println("----------------------");
	    }
	
 }
 
}
