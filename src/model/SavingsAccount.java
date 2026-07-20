package model;

public class SavingsAccount extends Account{

    public SavingsAccount(int accountNumber,
                          String holderName,
                          double balance) {

        super(accountNumber, holderName, balance);

    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {

            System.out.println("Invalid Amount!");

        }else if (getBalance() - amount >= 500) {

            setBalance(getBalance() - amount);

            System.out.println("Withdrawal Successful!");

            System.out.println("Current Balance : " + getBalance());

        }else {

            System.out.println("Minimum balance of ₹500 must be maintained.");

        }
    }
}
