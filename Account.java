
package vu.accounts;

public abstract class Account implements Statement {

    protected String accountNumber;
    protected double balance;

    public Account(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void deposit(double amount) {

        if (amount > 0) {
            balance += amount;
        }

    }

    public abstract boolean withdraw(double amount);

    @Override
    public String generateStatement() {

        return "Account Number : " + accountNumber
                + "\nBalance : UGX " + balance;

    }

    public double getBalance() {
        return balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

}