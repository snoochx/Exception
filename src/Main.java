import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите баланс: ");
        int balance = scanner.nextInt();

        try {
            BankAccount.checkBalance(balance);
            System.out.println("Операция разрешена");
        } catch (LowBalanceException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
