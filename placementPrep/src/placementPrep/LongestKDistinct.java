package placementPrep;

import java.util.HashMap;

public class LongestKDistinct {

    public static int atMostK(String s, int k) {

        if (k == 0) return 0;

        HashMap<Character, Integer> map = new HashMap<>();

        int left = 0;
        int maxLen = 0;

        for (int right = 0; right < s.length(); right++) {

            char c = s.charAt(right);
            map.put(c, map.getOrDefault(c, 0) + 1);

            while (map.size() > k) {
                char leftChar = s.charAt(left);

                map.put(leftChar, map.get(leftChar) - 1);

                if (map.get(leftChar) == 0) {
                    map.remove(leftChar);
                }

                left++;
            }

            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }

    public static int exactlyK(String s, int k) {
        return atMostK(s, k) - atMostK(s, k - 1);
    }

    public static void main(String[] args) {

        String s = "aaabbcc";
        int k = 3;

        System.out.println(atMostK(s, k));  
        System.out.println(exactlyK(s, k));
    }
}

//Problem Type	Method
//Count subarrays	atMost(K) - atMost(K-1)
//Longest substring	Direct sliding window