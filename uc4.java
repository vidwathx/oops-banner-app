public class UC4_Banner {
    public static void main(String[] args) {

        // Step 1: Store banner lines in array
        String[] banner = new String[7];

        banner[0] = String.join("", " OOO   ", " OOO   ", " PPPP   ", " SSSS ");
        banner[1] = String.join("", "O   O ", "O   O  ", "P   P ", "S     ");
        banner[2] = String.join("", "O   O ", "O   O  ", "P   P ", "S     ");
        banner[3] = String.join("", "O   O ", "O   O  ", "PPPP  ", " SSS  ");
        banner[4] = String.join("", "O   O ", "O   O  ", "P     ", "    S ");
        banner[5] = String.join("", "O   O ", "O   O  ", "P     ", "    S ");
        banner[6] = String.join("", " OOO   ", " OOO   ", "P     ", " SSS  ");

        // Step 2: Print using loop
        for (String line : banner) {
            System.out.println(line);
        }
    }
}