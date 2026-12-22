import java.util.Scanner;

public class ScannerUtils {
    public static int readInt(Scanner scanner) {
        while (true) {
            String input = scanner.nextLine().strip();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Введите целое число!");
            }
        }
    }
}
