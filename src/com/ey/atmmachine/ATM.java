package com.ey.atmmachine;

public class ATM {
    private Double balance=0.0;
    private Double depositAmount=0.0;
    private Double WithdrawAmount=0.0;
    // Default Constructor
    public ATM(){

    }
    // getters and setters

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
       this.balance = balance;
    }

    public Double getDepositAmount() {
        return depositAmount;
    }

    public void setDepositAmount(Double depositAmount) {
        this.depositAmount = depositAmount;
    }

    public Double getWithdrawAmount() {
        return WithdrawAmount;
    }

    public void setWithdrawAmount(Double withdrawAmount) {
        WithdrawAmount = withdrawAmount;
    }
}
