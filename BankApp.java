public class BankApp {
    public static void main(String[] args) {
        // Create a basic bank account
        BankAccount account1 = new BankAccount("12345", "Alice Smith", 1000.0);
        account1.displayAccountInfo();
        account1.deposit(500);
        account1.withdraw(200);
        account1.displayAccountInfo();

        System.out.println("\n--- Savings Account ---");

        // Create a savings account
        SavingsAccount savingsAccount = new SavingsAccount("67890", "Bob Johnson", 2000.0, 0.05);
        savingsAccount.displayAccountInfo();
        savingsAccount.applyInterest();
        savingsAccount.withdraw(100);
        savingsAccount.displayAccountInfo();
    }
}