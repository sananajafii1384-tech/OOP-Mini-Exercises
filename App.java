package com.example;

public class App {
    public static void main(String[] args) {
        System.out.println("=== BANK ACCOUNT MANAGEMENT SYSTEM ===\n");

        BankAccount a1 = new BankAccount("1001", "Ali Ahmadi", 1_000_000, "SAVINGS");
        BankAccount a2 = new BankAccount("1002", "Sara Mohammadi", 500_000, "CHECKING");

        System.out.println(a1.deposit(300_000));
        System.out.println(a1.withdraw(200_000));
        System.out.println(a1.transfer(a2, 400_000));

        System.out.println("\n" + a1.getAccountInfo());
        System.out.println(a2.getAccountInfo());

        System.out.println("\nTransaction History - Ali Ahmadi:");
        a1.getTransactionHistory().forEach(System.out::println);

        System.out.println("\nTransaction History - Sara Mohammadi:");
        a2.getTransactionHistory().forEach(System.out::println);
    }
}