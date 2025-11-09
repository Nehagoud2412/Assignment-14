package com.codegnan.assignment14;

public class BankApp {
    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount();
        BankAccount acc2 = new BankAccount();

        // Creating accounts
        acc1.createAccount("Alice", "ACC1001", 5000);
        acc2.createAccount("Bob", "ACC1002", 3000);

        // Perform transactions on acc1
        acc1.deposit(1500);
        acc1.withdraw(2000);
        acc1.displayAccountInfo();

        // Perform transactions on acc2
        acc2.deposit(1000);
        acc2.withdraw(5000);  // should show insufficient balance
        acc2.displayAccountInfo();
    }
}
