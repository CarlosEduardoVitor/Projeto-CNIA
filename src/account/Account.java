package account;
import enums.TransactionType;
import transaction.Transaction;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public abstract class Account {
    protected int numberAccount;
    protected double balance;
    protected int holder;
    LocalDateTime currentDateTime = LocalDateTime.now();
    List<Transaction> transactions = new ArrayList<>();

    public Account(int numberAccount, int holder) {
        this.numberAccount = numberAccount;
        this.holder = holder;
        this.balance = 0.0;
    };

    public void deposit(double value) {
        if (value > 0) {
            balance += value;
            transactions.add(new Transaction(TransactionType.DEPOSIT, value));
        };
    };

    public void withdraw(double value) {
        if (value > 0 && value <= balance) {
            balance -= value;
            transactions.add(new Transaction(TransactionType.WITHDRAWAL, -value));
            System.out.println("Saque de R$" + value + " realizado com sucesso.");
        } else if (value > balance) {
            System.out.println("Saldo insuficiente!");
        } else {
            System.out.println("Valor inválido para saque.");
        }
    }

    public double getBalance() {
        return balance;
    };

    public int getNumberAccount(){
        return numberAccount;
    };

    public int getHolder() {
        return holder;
    };

    public void checkBalance (){
        System.out.println("Saldo atual na conta: " + numberAccount + ": " + balance);
    };

    public void setTransactions(List<Transaction> transactions) {
        this.transactions = transactions;
    };

    protected void recordTransaction(TransactionType type, double value){
        transactions.add(new Transaction(type, value));

    };

    public List<Transaction> getTransactions() {
        return transactions;
    };

    public static void transfer(Account from, Account to, double value) {
        if (value <= 0) {
            System.out.println("Valor inválido!");
            return;
        }

        if (to instanceof account.savingsAccount.SavingsAccount && value > 500) {
            System.out.println("Não é possível transferir mais de R$500 para a poupança.");
            return;
        }

        double debitValue = value;
        if (from instanceof account.currentAccount.CurrentAccount) {
        }

        if (from.getBalance() < value) {
            System.out.println("Saldo insuficiente na conta de origem!");
            return;
        }
        from.balance -= value;
        to.balance += value;

        from.transactions.add(new Transaction(TransactionType.TRANSFERENCE, -value));

        to.transactions.add(new Transaction(TransactionType.TRANSFERENCE, value));

        System.out.println("Transferência de R$" + value + " realizada com sucesso da conta " + from.getNumberAccount() + " para a conta " + to.getNumberAccount() + "!");
    }



}
