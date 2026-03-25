public class UC5_Banner {
    public static void main(String[] args) {

        // Step 1: Declare + initialize array in one shot
        String[] banner = {
            String.join("", " OOO   ", " OOO   ", " PPPP   ", " SSSS "),
            String.join("", "O   O ", "O   O  ", "P   P ", "S     "),
            String.join("", "O   O ", "O   O  ", "P   P ", "S     "),
            String.join("", "O   O ", "O   O  ", "PPPP  ", " SSS  "),
            String.join("", "O   O ", "O   O  ", "P     ", "    S "),
            String.join("", "O   O ", "O   O  ", "P     ", "    S "),
            String.join("", " OOO   ", " OOO   ", "P     ", " SSS  ")
        };

        // Step 2: Print using loop
        for (String line : banner) {
            System.out.println(line);
        }
    }
}