package com.ey.atmmachine;

import java.util.HashMap;
import java.util.Map;

public class AtmOperationsImp implements AtmInterface{
    ATM atm=new ATM();
    Map<Double, String> map= new HashMap<Double,String>();
    @Override
    public void viewBalance() {

       System.out.println("your current Balance is: "+atm.getBalance());

    }

    @Override
    public void depositAmount(Double depositAmount) {
        map.put( depositAmount,"Deposited Amount");
        System.out.println(depositAmount+"Amount succesfully Deposited !!!");
        atm.setBalance(atm.getBalance()+depositAmount);
      viewBalance();
    }

    @Override
    public void withdrawAmount(Double withdrawAmount) {
        if(withdrawAmount%500==0) {
            if (withdrawAmount <= atm.getBalance()) {
                map.put(withdrawAmount, "Withdraw Amount");
                System.out.println("collect the cash " + withdrawAmount + "!!!");
                atm.setBalance(atm.getBalance() - withdrawAmount);
            } else {
                System.out.println("insufficient of funds !!!");

            }
        }else{
            System.out.println("enter a multiples of 500");
        }
        viewBalance();
    }

    @Override
    public void miniStatement() {
        for(Map.Entry<Double, String> map:map.entrySet()){
            System.out.println(map.getKey()+" "+map.getValue());
        }

    }
}
