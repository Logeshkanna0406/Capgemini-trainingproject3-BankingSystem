package Bankingapp;

import Exception.Insufficentbalance;
import Exception.Dailylimitexceed;
import Exception.Invalidamount;
public class BankAccount {
      private int accountNumber;
      private String accountHolder;
      private double balance;
 
      static final double Daily_Limit = 1000000;
     
	  public BankAccount(int accountNumber, String accountHolder, double balance) {
		super();
		this.accountNumber = accountNumber;
		this.accountHolder = accountHolder;
		this.balance = balance;
	  }

	  public int getAccountNumber() {
		  return accountNumber;
	  }

	  
	  public String getAccountHolder() {
		  return accountHolder;
	  }

	 

	  public double getBalance() {
		  return balance;
	  }
public void deposit(double amount) throws Invalidamount
{
	
	if(amount <=0) throw new Invalidamount("Deposit amount must be greater than zero");
		balance += amount;
		System.out.println("deposit succesful");
		System.out.println("Current Balance "+ balance);
	}

public void withdraw(double amount) throws Invalidamount,Dailylimitexceed,Insufficentbalance{
	if(amount <=0) {
		throw new Invalidamount("Deposit amount must be greater than zero");
	}
	if(amount >Daily_Limit) {
		throw new Dailylimitexceed("Daliy limit Exceed");
	}
	if(amount > balance) {
		throw new Insufficentbalance("Insufficent balance");
	}
	balance-=amount;
	System.out.println("Withdraw of Rs"+amount+" successful");
	System.out.println("Current Balance "+ balance);
	
}
public void transfer(BankAccount r,double amount) throws Invalidamount,Dailylimitexceed,Insufficentbalance{
	withdraw(amount);
	r.balance += amount;
	System.out.println("Transfer Successful");
}
public void display() {
	System.out.println("___________________________________________________________");
	System.out.println("Account Number: "+ this.accountNumber);
	System.out.println("Account Holder Name: "+this.accountHolder);
	System.out.println("Balane: "+this.getBalance());
	System.out.println();
	System.out.println("___________________________________________________________");
}
	
}
