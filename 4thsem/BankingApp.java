import java.util.Scanner;

class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String msg) { super(msg); }
}

class Bank {
    private double balance = 500000;
    void withdraw(double amount) throws InsufficientFundsException {
        if (amount > balance) throw new InsufficientFundsException("Insufficient funds! Balance: " + balance);
        System.out.println("Withdrawal successful.Remaining: " + (balance -= amount));
    }
}

public class BankingApp {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter withdrawal amount: ");
            new Bank().withdraw(sc.nextDouble());
        } catch (InsufficientFundsException e) {
            System.out.println(e.getMessage());
        }
    }
}
