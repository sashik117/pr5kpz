package org.example.bank;

public class BankAccount {

    private int id;
    private String holderName;
    private double balance;

    public BankAccount(int id, String holderName, double balance) {
        this.id = id;
        this.holderName = holderName;
        this.balance = balance;
    }

    public int getId() {
        return id;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {
        balance -= amount;
    }

    public void printInfo() {
        System.out.println("Рахунок №" + id);
        System.out.println("Власник: " + holderName);
        System.out.printf("Баланс: %.2f грн%n", balance);
    }
}
