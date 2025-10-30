import java.util.Scanner;
import account.currentAccount.CurrentAccount;
import account.savingsAccount.SavingsAccount;
import transaction.Transaction;
import customer.Customer;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int numberChoice;
        CurrentAccount current = new CurrentAccount(1001, 1);
        SavingsAccount savings = new SavingsAccount(1002, 1);



        System.out.println("Saldo corrente: " + current.getBalance());
        System.out.println("Saldo poupança: " + savings.getBalance());
        Customer customerData = new Customer("Carlos Eduardo", "123.456.789-00", "carloseduardovitorso@gmail.com");
        customerData.showCustomerInfo();

        do {
            System.out.println("1 - Depositar\n2 - Sacar\n3 - Transferir\n4 - Consultar Transições\n5 - Consultar saldo\n0 - Sair\n");
            numberChoice = input.nextInt();

            switch (numberChoice) {
                case 1:

                    int numberAccount;
                    do {
                        System.out.println(
                                "1 - Depositar para conta corrente\n2 - Depositar para cona poupança\n3 - Voltar\n");
                        numberAccount = input.nextInt();

                        if (numberAccount == 1) {
                            System.out.println("Quanto deseja depositar?\n");
                            double depositCurrent = input.nextDouble();
                            current.deposit(depositCurrent);

                        } else if (numberAccount == 2) {
                            System.out.println("Quanto deseja depositar?\n");
                            double depositSavings = input.nextDouble();
                            savings.deposit(depositSavings);
                        } else if (numberAccount == 3) {
                            System.out.println("Voltando...\n");
                        } else {
                            System.out.println("Número inválido, tente novamente\n");
                        }
                        System.out.println("Saldo corrente: " + current.getBalance());
                        System.out.println("Saldo poupança: " + savings.getBalance() + "\n");
                    } while (numberAccount != 3);
                    break;

                case 2:
                    int numberAccount2;
                    do {
                        System.out.println("1 - Sacar da conta corrente\n2 - Sacar da conta poupança\n3 - Voltar\n(Lembre que tem a taxa de 10% para a conta corrente)\n");
                        numberAccount2 = input.nextInt();

                        if (numberAccount2 == 1) {
                            System.out.println("Quanto deseja sacar?\n");
                            double withdrawCurrent = input.nextDouble();
                            current.withdraw(withdrawCurrent);
                        } else if (numberAccount2 == 2) {
                            System.out.println("Quanto deseja sacar?\n");
                            double withdrawSaving = input.nextDouble();
                            savings.withdraw(withdrawSaving);
                        } else if (numberAccount2 == 3) {
                            System.out.println("Voltando...\n");
                        } else {
                            System.out.println("Número inválido, tente novamente\n");
                        }
                        System.out.println("Saldo corrente: " + current.getBalance());
                        System.out.println("Saldo poupança: " + savings.getBalance() + "\n");
                    } while (numberAccount2 != 3);


                    break;

                case 3:
                    int numberAccount4;
                    do {
                        System.out.println("Transferir\n1 - De conta Corrente para Poupança\n2 - De conta Poupança para Corrente\n3 - Voltar\n");
                        numberAccount4 = input.nextInt();

                        if (numberAccount4 == 1){
                            System.out.println("Quanto deseja transferir?\n");
                            double value = input.nextDouble();
                            current.transfer(current, savings, value);
                        } else if (numberAccount4 == 2){
                            System.out.println("Quanto deseja transferir?\n");
                            double value = input.nextDouble();
                            savings.transfer(savings, current, value);
                        } else if (numberAccount4 == 3){
                            System.out.println("Voltando...\n");
                        } else {
                            System.out.println("Número inválido, tente novamente\n");
                        }
                    } while (numberAccount4 != 3);
                    break;

                case 4:
                    int accountChoice;
                    do {
                        System.out.println("Consultar transações:\n1 - Corrente\n2 - Poupança\n3 - Voltar");
                        accountChoice = input.nextInt();

                        if (accountChoice == 1){
                            Transaction.showTransactions(current);
                        } else if (accountChoice == 2){
                            Transaction.showTransactions(savings);
                        } else if (accountChoice == 3){
                            System.out.println("Voltando...\n");
                        } else {
                            System.out.println("Número inválido, tente novamente\n");
                        }
                    } while (accountChoice != 3);
                    break;

                case 5:
                    int numberAccount3;
                    do {
                        System.out.println("\nQual conta deseja consultar o saldo?\n1 - Corrente\n2 - Poupança\n3 - Voltar\n");
                        numberAccount3 = input.nextInt();

                        if (numberAccount3 == 1) {
                            current.checkBalance();
                        } else if (numberAccount3 == 2) {
                            savings.checkBalance();
                        } else if (numberAccount3 == 3) {
                            System.out.println("Voltando...\n");
                        } else {
                            System.out.println("Número inválido, tente novamente\n");
                        }
                    } while (numberAccount3 != 3);
                    break;

                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida, tente novamente.");

            }
        } while (numberChoice!= 0);
    }

}
