package org.example.bank;

import java.util.ArrayList;
import java.util.List;

public class TransactionHistory {

    private List<Transaction> transactions = new ArrayList<>();

    public void add(Transaction transaction) {
        transactions.add(transaction);
    }

    public void printHistory() {
        System.out.println("\n====================================");
        System.out.println("        ІСТОРІЯ ОПЕРАЦІЙ");
        System.out.println("====================================");

        if (transactions.isEmpty()) {
            System.out.println("Операції відсутні.");
            return;
        }

        for (Transaction t : transactions) {
            System.out.println("✔ " + t);
        }
    }
}

