package model;

public class Customer {

    private int customerId;
    private String customerName;
    private String phoneNumber;
    private Account account;

    public Customer(int customerId,
                    String customerName,
                    String phoneNumber,
                    Account account) {

        this.customerId = customerId;
        this.customerName = customerName;
        this.phoneNumber = phoneNumber;
        this.account = account;

    }

    public int getCustomerId() {
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public Account getAccount() {
        return account;
    }

    public void displayCustomer() {

        System.out.println("---------------------------");

        System.out.println("Customer ID : " + customerId);

        System.out.println("Customer Name : " + customerName);

        System.out.println("Phone Number : " + phoneNumber);

        account.displayBalance();

    }
}
