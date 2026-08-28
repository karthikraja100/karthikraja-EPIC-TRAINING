package glenmode.lcude.practices;
public class NextAlphabetInString {
    public static void main(String[] args) {
        String input = "HEL 12LO";  // Example string
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);

            // Only process alphabets
            if (Character.isLetter(ch)) {
                // Wrap around 'Z' → 'A' and 'z' → 'a'
                if (ch == 'Z') {
                    result.append('A');
                } else if (ch == 'z') {
                    result.append('a');
                } else {
                    result.append((char)(ch + 1));
                }
            } else {
                // Keep non-alphabet characters unchanged
                result.append(ch);
            }
        }

        System.out.println("Original String: " + input);
        System.out.println("Next Alphabet String: " + result.toString());
    }
}
