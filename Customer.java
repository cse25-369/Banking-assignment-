package model;

import java.util.ArrayList;
import java.util.List;

public class Customer {
    private String customerId;
    private String firstname;
    private String surname;
    private String address;
    private List<Account> accounts;

    public Customer(String customerId, String firstname, String surname, String address) {
        this.customerId = customerId;
        this.firstname = firstname;
        this.surname = surname;
        this.address = address;
        this.accounts = new ArrayList<>();
    }

    public void addAccount(Account account) {
        if (account != null) {
            this.accounts.add(account);
        }
    }

    public List<Account> getAccounts() { return accounts; }
    public String getCustomerId() { return customerId; }
    public String getFirstname() { return firstname; }
    public String getSurname() { return surname; }
    public String getAddress() { return address; }
}
