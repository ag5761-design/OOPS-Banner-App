/**
 * OOPSBannerUC7 - OOPS Banner using CharacterPattern Class
 */

import java.util.HashMap;

public class OOPSBannerUC7 {

    // Inner class to store character patterns
    static class CharacterPattern {
        String[] pattern;

        CharacterPattern(String[] pattern) {
            this.pattern = pattern;
        }

        public String[] getPattern() {
            return pattern;
        }
    }

    public static void main(String[] args) {

        // Store patterns in map
        HashMap<Character, CharacterPattern> map = new HashMap<>();

        map.put('O', new CharacterPattern(new String[]{
                " *** ",
                "*   *",
                "*   *",
                "*   *",
                "*   *",
                "*   *",
                " *** "
        }));

        map.put('P', new CharacterPattern(new String[]{
                "*****",
                "*   *",
                "*   *",
                "*****",
                "*    ",
                "*    ",
                "*    "
        }));

        map.put('S', new CharacterPattern(new String[]{
                "*****",
                "*    ",
                "*    ",
                "*****",
                "    *",
                "    *",
                "*****"
        }));

        String word = "OOPS";

        for (int i = 0; i < 7; i++) {
            for (char ch : word.toCharArray()) {
                System.out.print(map.get(ch).getPattern()[i] + "   ");
            }
            System.out.println();
        }
    }
}