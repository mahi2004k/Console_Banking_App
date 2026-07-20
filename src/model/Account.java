package model;

public abstract class Account {
    private int accountNumber;
    private String holderName;
    private double balance;

    public Account(int accountNumber, String holderName, double balance){
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    public int getAccountNumber(){
        return accountNumber;
    }

    public String getHolderName(){
        return holderName;
    }

    public double getBalance(){
        return balance;
    }

    public void setBalance(double balance){
        this.balance = balance;
    }

    public void deposit(double amount){
        if(amount > 0){
            balance = balance + amount;
            System.out.println("Deposit successful");
            System.out.println("Current Balance: "+ balance);
        }else {
            System.out.println("Invalid Amount");
        }
    }

    public abstract void withdraw(double amount);

    public void displayBalance(){
        System.out.println("Account Number: "+ accountNumber);
        System.out.println("Holder Name: "+ holderName);
        System.out.println("Current Balance: "+ balance);
    }
}
