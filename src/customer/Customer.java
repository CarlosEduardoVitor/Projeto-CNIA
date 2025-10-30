package customer;

import java.util.ArrayList;
import java.util.List;

public class Customer {
    private String name;
    private String cpf;
    private String email;
    private List<String> accounts = new ArrayList<>();

    public Customer(String name, String cpf, String email) {
        this.name = name;
        this.cpf = cpf;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public String getCpf() {
        return cpf;
    }

    public String getEmail() {
        return email;
    }

    public List<String> getAccounts() {
        return accounts;
    }

    public void addAccount(String accountInfo) {
        accounts.add(accountInfo);
    }

    public void showCustomerInfo() {
        System.out.println("Nome: " + name);
        System.out.println("CPF: " + cpf);
        System.out.println("Email: " + email);
        System.out.println("Contas:");
        for (String account : accounts) {
            System.out.println(" - " + account);
        }
    }
}
