package transaction;
import enums.TransactionType;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import account.Account;

public class Transaction {
    private TransactionType type;
    private double value;
    private LocalDateTime dateTime;

    public Transaction(TransactionType type, double value) {
        this.type = type;
        this.value = value;
        this.dateTime = LocalDateTime.now();
    }

    public TransactionType getType() { return type; }
    public double getValue() { return value; }
    public LocalDateTime getDatetime() { return dateTime; }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return type + ": " + value + " | " + dateTime.format(formatter);
    }

    public static void showTransactions(Account account) {
        System.out.println("Transações da conta " + account.getNumberAccount() + ":");
        if (account.getTransactions().isEmpty()) {
            System.out.println("Nenhuma transação registrada.");
        } else {
            for (Transaction t : account.getTransactions()) {
                System.out.println(" - " + t);
            }
        }
    }

}
