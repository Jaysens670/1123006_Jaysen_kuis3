import java.util.Scanner;

public class CLIUtil {
    private static Scanner scanner = new Scanner(System.in);
    
    public static Number getNumber() throws InvalidInputException {
        String input = scanner.nextLine().trim();
        try {
            if (input.contains(".")) {
                return Double.parseDouble(input);
            } else {
                return Integer.parseInt(input);
            }
        } catch (NumberFormatException e) {
            throw new InvalidInputException("Input bukan angka valid");
        }
    }
}
