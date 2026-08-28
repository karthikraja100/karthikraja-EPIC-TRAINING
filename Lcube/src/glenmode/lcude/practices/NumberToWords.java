package glenmode.lcude.practices;

public class NumberToWords {

    public static void main(String[] args) {

        int num = 123;

        String[] words = {
                "Zero", "One", "Two", "Three", "Four",
                "Five", "Six", "Seven", "Eight", "Nine"
        };

        int rev = 0;

        // Reverse
        while (num > 0) {
            rev = rev * 10 + (num % 10);
            num = num / 10;
        }	
        while (rev > 0) {
            int digit = rev % 10;
            System.out.print(words[digit] + " ");
            rev = rev / 10;
        }
    }
}