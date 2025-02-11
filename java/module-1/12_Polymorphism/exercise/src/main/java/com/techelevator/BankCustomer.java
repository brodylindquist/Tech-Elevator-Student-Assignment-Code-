package com.techelevator;

import java.util.List;

public class BankCustomer {
    private String name;
    private String address;
    private String phoneNumber;
    private List<Accountable> accounts;

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void addAccount(Accountable newAccount){
        accounts.add(newAccount);
    }
    public Accountable[] getAccounts(){
        Accountable[] result = new Accountable[accounts.size()];
        for (int i = 0; i<accounts.size(); i++){
            result[i] = accounts.get(i);
        }
        return result;
    }
    public boolean isVip(){
        int totalCash = 0;
        for (Accountable account : this.getAccounts()){
            totalCash += account.getBalance();
        }
        return totalCash >= 25000;
    }
}
