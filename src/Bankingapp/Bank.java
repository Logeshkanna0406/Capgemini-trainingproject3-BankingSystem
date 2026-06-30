package Bankingapp;

import Exception.InvalidAccount;

public class Bank {
      private BankAccount[] accounts;
      private int c;
      public Bank() {
    	  accounts = new BankAccount[10];
    	  c=0;
      }
      public void addAccount(BankAccount account) {
    	  accounts[c++]=account;
      }
      public BankAccount searchAccount(int accountNumber) throws InvalidAccount{
    	  for(int i=0;i<c;i++) {
    		  if(accounts[i].getAccountNumber()==accountNumber) return accounts[i];
    	  }
    	  throw new InvalidAccount("Account Not found");
      }
}
