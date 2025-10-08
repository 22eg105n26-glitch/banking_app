import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BankingAppGUI {
    private BankAccount account;

    public BankingAppGUI() {
        // Create GUI components
        JFrame frame = new JFrame("Banking Application");
        frame.setSize(400, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridLayout(8, 1));

        JTextField accountNumberField = new JTextField("12345");
        JTextField holderNameField = new JTextField("Alice Smith");
        JTextField balanceField = new JTextField("1000");
        JTextField amountField = new JTextField();

        JButton createButton = new JButton("Create Account");
        JButton depositButton = new JButton("Deposit");
        JButton withdrawButton = new JButton("Withdraw");
        JButton displayButton = new JButton("Display Info");

        JTextArea outputArea = new JTextArea();
        outputArea.setEditable(false);

        // Add components to frame
        frame.add(new JLabel("Account Number:"));
        frame.add(accountNumberField);
        frame.add(new JLabel("Account Holder Name:"));
        frame.add(holderNameField);
        frame.add(new JLabel("Initial Balance:"));
        frame.add(balanceField);
        frame.add(new JLabel("Amount:"));
        frame.add(amountField);

        frame.add(createButton);
        frame.add(depositButton);
        frame.add(withdrawButton);
        frame.add(displayButton);
        frame.add(new JScrollPane(outputArea));

        // Action Listeners
        createButton.addActionListener(e -> {
            String accNum = accountNumberField.getText();
            String name = holderNameField.getText();
            double bal = Double.parseDouble(balanceField.getText());
            account = new BankAccount(accNum, name, bal);
            outputArea.setText("Account created successfully.");
        });

        depositButton.addActionListener(e -> {
            if (account != null) {
                double amt = Double.parseDouble(amountField.getText());
                account.deposit(amt);
                outputArea.setText("Deposit successful. New balance: " + account.getBalance());
            } else {
                outputArea.setText("Create an account first.");
            }
        });

        withdrawButton.addActionListener(e -> {
            if (account != null) {
                double amt = Double.parseDouble(amountField.getText());
                account.withdraw(amt);
                outputArea.setText("Withdrawal processed. New balance: " + account.getBalance());
            } else {
                outputArea.setText("Create an account first.");
            }
        });

        displayButton.addActionListener(e -> {
            if (account != null) {
                outputArea.setText("Account Number: " + account.getAccountNumber() + "\n" +
                        "Account Holder: " + account.getAccountHolderName() + "\n" +
                        "Balance: " + account.getBalance());
            } else {
                outputArea.setText("No account to display.");
            }
        });

        // Show GUI
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        new BankingAppGUI();
    }
}
