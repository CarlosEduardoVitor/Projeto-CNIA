    package account.currentAccount;
    import account.Account;
    import enums.TransactionType;
    import transaction.Transaction;

    public class CurrentAccount extends Account{
        public CurrentAccount(int numberAccount, int holder) {
            super(numberAccount, holder);
        }



        @Override
        public void deposit(double value) {
            if (value > 0) {
                balance += value;
                this.getTransactions().add(new Transaction(TransactionType.DEPOSIT, value));
            };
        };

        @Override
        public void withdraw(double value) {
            double totalDebit = value + (value * 0.10);

            if (value > 0 && totalDebit <= balance) {
                balance -= totalDebit;
                this.getTransactions().add(new Transaction(TransactionType.WITHDRAWAL, -totalDebit));
                System.out.println("Saque de R$" + value + " realizado com sucesso. Taxa de R$" + (value * 0.10) + " aplicada.");
            } else if (value > 0 && totalDebit > balance) {
                System.out.println("Saldo insuficiente! O valor total do saque (incluindo taxa de 10%) excede seu saldo.");
            } else {
                System.out.println("Valor inválido para saque.");
            }
        }
    }
