package org.example.bank;

public class AccountService {

    private TransactionHistory history = new TransactionHistory();

    public void deposit(BankAccount account, double amount) {
        System.out.println("\n------------------------------------");
        System.out.println("Операція: Поповнення рахунку");

        account.deposit(amount);

        System.out.printf("Рахунок №%d поповнено на %.2f грн%n",
                account.getId(), amount);
        System.out.printf("Новий баланс: %.2f грн%n", account.getBalance());

        history.add(new Transaction(
                "Поповнення рахунку №" + account.getId() + " на " + amount + " грн"
        ));
    }

    public void withdraw(BankAccount account, double amount) {
        System.out.println("\n------------------------------------");
        System.out.println("Операція: Зняття коштів");

        if (account.getBalance() < amount) {
            System.out.println("❌ Помилка: недостатньо коштів");
            return;
        }

        account.withdraw(amount);

        System.out.printf("З рахунку №%d знято %.2f грн%n",
                account.getId(), amount);
        System.out.printf("Новий баланс: %.2f грн%n", account.getBalance());

        history.add(new Transaction(
                "Зняття коштів з рахунку №" + account.getId() + " на " + amount + " грн"
        ));
    }

    public void transferMoney(BankAccount from, BankAccount to, double amount) {
        System.out.println("\n------------------------------------");
        System.out.println("Операція: Переказ коштів");
        System.out.printf("Сума переказу: %.2f грн%n", amount);
        System.out.printf("З рахунку №%d → на рахунок №%d%n",
                from.getId(), to.getId());

        double fromBackup = from.getBalance();
        double toBackup = to.getBalance();

        if (from.getBalance() < amount) {
            System.out.println("❌ Помилка: недостатньо коштів");
            System.out.println("🔁 Транзакцію скасовано. Баланс не змінено.");
            return;
        }

        from.withdraw(amount);
        to.deposit(amount);

        System.out.println("Операцію виконано успішно ✅");

        history.add(new Transaction(
                "Переказ " + amount + " грн з рахунку №" +
                        from.getId() + " на рахунок №" + to.getId()
        ));
    }

    public void showHistory() {
        history.printHistory();
    }
}
