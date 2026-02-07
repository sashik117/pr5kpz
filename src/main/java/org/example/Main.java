package org.example;

import org.example.bank.AccountService;
import org.example.bank.BankAccount;

public class Main {

    public static void main(String[] args) {

        System.out.println("====================================");
        System.out.println("      БАНКІВСЬКА СИСТЕМА");
        System.out.println("====================================");

        BankAccount acc1 = new BankAccount(1, "Іван Петренко", 1000);
        BankAccount acc2 = new BankAccount(2, "Олена Коваль", 500);

        System.out.println("\nСтворено рахунки:");
        acc1.printInfo();
        System.out.println();
        acc2.printInfo();

        AccountService service = new AccountService();

        service.deposit(acc1, 200);
        service.withdraw(acc2, 100);
        service.transferMoney(acc1, acc2, 300);
        service.transferMoney(acc2, acc1, 2000); // rollback

        service.showHistory();

        System.out.println("\n====================================");
        System.out.println("Роботу програми завершено");
        System.out.println("====================================");
    }
}

