public class UC6_Banner {

    // Method for letter O
    public static String[] getO() {
        return new String[]{
            " OOO ",
            "O   O",
            "O   O",
            "O   O",
            "O   O",
            "O   O",
            " OOO "
        };
    }

    // Method for letter P
    public static String[] getP() {
        return new String[]{
            "PPPP ",
            "P   P",
            "P   P",
            "PPPP ",
            "P    ",
            "P    ",
            "P    "
        };
    }

    // Method for letter S
    public static String[] getS() {
        return new String[]{
            " SSSS",
            "S    ",
            "S    ",
            " SSS ",
            "    S",
            "    S",
            " SSS "
        };
    }

    public static void main(String[] args) {

        String[] O = getO();
        String[] P = getP();
        String[] S = getS();

        // Combine and print
        for (int i = 0; i < 7; i++) {
            System.out.println(
                String.join("   ", O[i], O[i], P[i], S[i])
            );
        }
    }
}