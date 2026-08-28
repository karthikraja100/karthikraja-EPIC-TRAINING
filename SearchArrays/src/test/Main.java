package test;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter element to search: ");
        int key = sc.nextInt();

        // Menu
        System.out.println("\n1. Linear Search");
        System.out.println("2. Binary Search");
        System.out.print("Choose option: ");
        int choice = sc.nextInt();

        int result = -1;

        if (choice == 1) {
            result = LinearSearch.search(arr, key);
        } 
        else if (choice == 2) {
            result = BinarySearch.search(arr, key);
        } 
        else {
            System.out.println("Invalid choice");
            return;
        }

        // Output
        if (result != -1) {
            System.out.println("Element found at index: " + result);
        } else {
            System.out.println("Element not found");
        }

        sc.close();
    }
}