package glenmode.lcude.practices;

public class NumtoWords {
	

	    static String convertToWords(int n) {
	        if (n == 0)
	            return "Zero";

	        if (n < 0)
	            return "Minus " + convertToWords(-n);

	        String[] units = {
	            "", "One", "Two", "Three",
	            "Four", "Five", "Six", "Seven",
	            "Eight", "Nine", "Ten", "Eleven",
	            "Twelve", "Thirteen", "Fourteen", "Fifteen",
	            "Sixteen", "Seventeen", "Eighteen", "Nineteen"
	        };

	        String[] tens = {
	            "", "", "Twenty", "Thirty",
	            "Forty", "Fifty", "Sixty",
	            "Seventy", "Eighty", "Ninety"
	        };

	        String[] multiplier = {
	            "", "Thousand", "Million", "Billion"
	        };

	        String result = "";
	        int group = 0;

	        while (n > 0) {
	            if (n % 1000 != 0) {

	                int value = n % 1000;
	                String temp = "";

	                // Hundreds
	                if (value >= 100) {
	                    temp += units[value / 100] + " Hundred ";
	                    value %= 100;
	                }

	                // Tens
	                if (value >= 20) {
	                    temp += tens[value / 10] + " ";
	                    value %= 10;
	                }

	                // Units
	                if (value > 0) {
	                    temp += units[value] + " ";
	                }

	                // Add multiplier
	                if (!multiplier[group].isEmpty()) {
	                    temp += multiplier[group] + " ";
	                }

	                result = temp + result;
	            }

	            n /= 1000;
	            group++;
	        }

	        return result.trim();
	    }

	    public static void main(String[] args) {
	        int n = -2147483647;

	        System.out.println(convertToWords(n));
	    }
	
}
