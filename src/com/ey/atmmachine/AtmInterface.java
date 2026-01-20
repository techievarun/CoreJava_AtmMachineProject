package com.ey.atmmachine;

public interface AtmInterface {
    public void viewBalance();
    public void depositAmount(Double depositAmount);
    public void withdrawAmount(Double withdrawAmount);
    public void miniStatement();
}
