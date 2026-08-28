package placementPrep;

import java.util.HashMap;

public class Test {
    public static void main(String[] args) {

        String str = "Automation".toLowerCase();

        HashMap<Character, Integer> map = new HashMap<>();

        for(char c : str.toCharArray()) {

            if("aeiou".indexOf(c) != -1) {

                if(map.containsKey(c)) {
                    map.put(c, map.get(c) + 1);
                } else {
                    map.put(c, 1);
                }
            }
        }

        System.out.println(map);
    }
}