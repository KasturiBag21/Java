import java.util.Scanner;

class PasswordException extends Exception {
    public PasswordException(String msg) { super(msg); }
}

public class PasswordValidator {
    public static void validate(String pass) throws PasswordException {
        if (pass.length() < 6 || !pass.matches(".*[a-zA-Z].*") || !pass.matches(".*\\d.*"))
            throw new PasswordException("Password must be at least 6 chars, contain letters & numbers.");
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter password: ");
            validate(sc.next());
            System.out.println("Valid password.");
        } catch (PasswordException e) {
            System.out.println(e.getMessage());
        }
    }
}
