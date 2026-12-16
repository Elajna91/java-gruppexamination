
import java.util.Scanner;

public class Inmatning {

    private final Scanner scanner = new Scanner(System.in);

    public String lasText(String meddelande) {
        System.out.println(meddelande);
        return scanner.nextLine();
    }

    public int lasHeltal(String meddelande) {

        while (true) {
            System.out.println(meddelande);

            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Du måste skriva ett heltal. Försök igen.");
            }
        }
    }
}
