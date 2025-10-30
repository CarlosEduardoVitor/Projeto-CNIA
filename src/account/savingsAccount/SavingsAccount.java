        package account.savingsAccount;

        import account.Account;
        import enums.TransactionType;
        import transaction.Transaction;

        public class SavingsAccount extends Account {
            public SavingsAccount(int numberAccount, int holder) {
                super(numberAccount, holder);
            }


            @Override
            public void deposit(double value) {
                if (value > 0) {
                    balance += value;
                    this.getTransactions().add(new Transaction(TransactionType.DEPOSIT, value));
                } else {
                    System.out.println("Valor inválido para depósito!");
                }
            }

        }
