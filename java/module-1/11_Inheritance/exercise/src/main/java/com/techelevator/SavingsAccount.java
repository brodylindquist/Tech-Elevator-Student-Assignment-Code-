package com.techelevator;

public class SavingsAccount extends BankAccount{

    public SavingsAccount(String accountHolderName, String accountNumber) {
        super(accountHolderName, accountNumber);
    }
    public SavingsAccount(String accountHolderName, String accountNumber, int balance) {
        super(accountHolderName, accountNumber, balance);
    }

    public int withdraw(int amountToWithdraw){
        if (this.getBalance() - amountToWithdraw >= 2) {
            super.withdraw(this.getBalance() - amountToWithdraw < 150 ? amountToWithdraw + 2 : amountToWithdraw);
        }
        return this.getBalance();
    }
}
