package com.example.arraysbased;
import java.util.*;

public class LeaderBoard {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] ranked = new int[n];
        for (int i = 0; i < n; i++) {
            ranked[i] = sc.nextInt();
        }

        int m = sc.nextInt();
        int[] player = new int[m];
        for (int i = 0; i < m; i++) {
            player[i] = sc.nextInt();
        }

        // Step 1: Build ranks array (dense ranking)
        int[] ranks = new int[n];
        ranks[0] = 1; 
        for (int i = 1; i < n; i++) {
            if (ranked[i] == ranked[i - 1]) {
                ranks[i] = ranks[i - 1]; // same rank for duplicate
            } else {
                ranks[i] = ranks[i - 1] + 1; // next rank
            }
        }

        // Step 2: Traverse from the end for efficiency
        int j = n - 1;
        for (int i = 0; i < m; i++) {
            int score = player[i];

            while (j >= 0 && score >= ranked[j]) {
                j--; // move up leaderboard
            }

            if (j < 0) {
                System.out.println(1); // higher than all
            } else {
                System.out.println(ranks[j] + 1); // rank just below ranked[j]
            }
        }

        sc.close();
    }
}

