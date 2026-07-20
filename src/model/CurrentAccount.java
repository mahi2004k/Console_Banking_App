package model;

public class CurrentAccount extends Account{

    public CurrentAccount(int accountNumber,
                          String holderName,
                          double balance) {

        super(accountNumber, holderName, balance);

    }

    @Override
    public void withdraw(double amount){
        if (amount <= 0) {

            System.out.println("Invalid Amount!");

        }else if (getBalance() - amount >= -1000) {

            setBalance(getBalance() - amount);

            System.out.println("Withdrawal Successful!");

            System.out.println("Current Balance : " + getBalance());

        }else {

            System.out.println("Overdraft Limit Exceeded!");

        }
    }

}
