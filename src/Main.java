import java.util.Scanner;

import model.Account;
import model.CurrentAccount;
import model.Customer;
import model.SavingsAccount;
import service.Bank;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Bank bank = new Bank();

        while (true) {

            System.out.println("\n============================");
            System.out.println("      BANKING SYSTEM");
            System.out.println("============================");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. View Balance");
            System.out.println("5. Display All Customers");
            System.out.println("6. Exit");

            System.out.print("Enter Choice : ");

            int choice = sc.nextInt();

            switch (choice) {


                case 1:

                    System.out.print("Enter Customer ID : ");
                    int customerId = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Customer Name : ");
                    String customerName = sc.nextLine();

                    System.out.print("Enter Phone Number : ");
                    String phone = sc.nextLine();

                    System.out.print("Enter Account Number : ");
                    int accountNumber = sc.nextInt();

                    System.out.print("Enter Initial Balance : ");
                    double balance = sc.nextDouble();

                    System.out.println("Select Account Type");
                    System.out.println("1. Savings");
                    System.out.println("2. Current");

                    int type = sc.nextInt();

                    Account account;

                    if (type == 1) {

                        account = new SavingsAccount(accountNumber, customerName, balance);

                    } else {

                        account = new CurrentAccount(accountNumber, customerName, balance);

                    }

                    Customer customer = new Customer(
                            customerId,
                            customerName,
                            phone,
                            account
                    );

                    bank.addCustomer(customer);

                    break;

                case 2:
                    System.out.print("Enter Account Number : ");
                    int depositAccount = sc.nextInt();

                    System.out.print("Enter Amount : ");
                    double depositAmount = sc.nextDouble();

                    bank.deposit(depositAccount, depositAmount);

                    break;

                case 3:
                    System.out.print("Enter Account Number : ");
                    int withdrawAccount = sc.nextInt();

                    System.out.print("Enter Amount : ");
                    double withdrawAmount = sc.nextDouble();

                    bank.withdraw(withdrawAccount, withdrawAmount);

                    break;

                case 4:
                    System.out.print("Enter Account Number : ");
                    int balanceAccount = sc.nextInt();

                    bank.displayBalance(balanceAccount);

                    break;

                case 5:
                    bank.displayAllCustomers();

                    break;

                case 6:
                    System.out.println("Thank You!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice!");

            }

        }


    }
}
