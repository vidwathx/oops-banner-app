import java.util.HashMap;
import java.util.Map;

public class UC7_Banner {

    // Static Inner Class
    static class CharacterPattern {
        private char character;
        private String[] pattern;

        public CharacterPattern(char character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }

        public char getCharacter() {
            return character;
        }

        public String[] getPattern() {
            return pattern;
        }
    }

    public static void main(String[] args) {

        // Step 1: Create map to store patterns
        Map<Character, CharacterPattern> map = new HashMap<>();

        map.put('O', new CharacterPattern('O', new String[]{
                " OOO ",
                "O   O",
                "O   O",
                "O   O",
                "O   O",
                "O   O",
                " OOO "
        }));

        map.put('P', new CharacterPattern('P', new String[]{
                "PPPP ",
                "P   P",
                "P   P",
                "PPPP ",
                "P    ",
                "P    ",
                "P    "
        }));

        map.put('S', new CharacterPattern('S', new String[]{
                " SSSS",
                "S    ",
                "S    ",
                " SSS ",
                "    S",
                "    S",
                " SSS "
        }));

        // Step 2: Word to print
        String word = "OOPS";

        // Step 3: Print banner
        for (int i = 0; i < 7; i++) {
            StringBuilder line = new StringBuilder();

            for (char ch : word.toCharArray()) {
                CharacterPattern cp = map.get(ch);
                line.append(cp.getPattern()[i]).append("   ");
            }

            System.out.println(line);
        }
    }
}