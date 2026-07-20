package service;

import java.util.ArrayList;

import model.Account;
import model.CurrentAccount;
import model.Customer;
import model.SavingsAccount;

public class Bank {

    private ArrayList<Customer> customers = new ArrayList<>();

    public void addCustomer(Customer customer) {

        customers.add(customer);

        System.out.println("Customer Added Successfully!");

    }

    public Customer findCustomer(int accountNumber) {

        for (Customer customer : customers) {

            if (customer.getAccount().getAccountNumber() == accountNumber) {

                return customer;

            }

        }

        return null;

    }

    public void deposit(int accountNumber, double amount) {

        Customer customer = findCustomer(accountNumber);

        if (customer != null) {

            customer.getAccount().deposit(amount);

        } else {

            System.out.println("Account Not Found!");

        }

    }

    public void withdraw(int accountNumber, double amount) {

        Customer customer = findCustomer(accountNumber);

        if (customer != null) {

            customer.getAccount().withdraw(amount);

        } else {

            System.out.println("Account Not Found!");

        }

    }

    public void displayBalance(int accountNumber) {

        Customer customer = findCustomer(accountNumber);

        if (customer != null) {

            customer.getAccount().displayBalance();

        } else {

            System.out.println("Account Not Found!");

        }

    }

    public void displayAllCustomers() {

        if (customers.isEmpty()) {

            System.out.println("No Customers Available.");

            return;

        }

        for (Customer customer : customers) {

            customer.displayCustomer();

        }

    }
}
