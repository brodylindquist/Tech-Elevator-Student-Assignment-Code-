package com.techelevator;

public class CreditCardAccount implements Accountable{

    private String accountHolderName;
    private String cardNumber;
    private int debt;

    public String getAccountHolderName() {
        return accountHolderName;
    }
    public String getCardNumber() {
        return cardNumber;
    }
    public int getDebt(){
        return debt;
    }
    public int getBalance() {
        return debt*-1;
    }

    public CreditCardAccount(String accountHolderName, String cardNumber){
        this.accountHolderName = accountHolderName;
        this.cardNumber = cardNumber;
    }

    public int pay(int amountToPay){
        debt -= Math.max(amountToPay, 0);
        return debt;
    }
    public int charge(int amountToCharge){
        debt += Math.max(amountToCharge, 0);
        return debt;
    }
}
