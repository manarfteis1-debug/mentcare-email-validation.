import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        EmailValidator validator = new EmailValidator();

        System.out.print("Enter your email: ");

        String email = input.nextLine();

        boolean result = validator.isValidEmail(email);

        System.out.println(result);

        input.close();
    }
}
