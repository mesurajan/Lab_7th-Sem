import java.util.Scanner;

public class BankException {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter balance: ");
        int balance = sc.nextInt();

        System.out.print("Enter withdraw amount: ");
        int withdraw = sc.nextInt();

        try {
            if (withdraw > balance) {
                throw new ArithmeticException("Insufficient Balance");
            }
            balance -= withdraw;
            System.out.println("Remaining Balance: " + balance);
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}