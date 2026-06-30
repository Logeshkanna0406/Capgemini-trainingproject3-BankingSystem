package Bankingapp;
import java.util.*;

import Exception.Dailylimitexceed;
import Exception.Insufficentbalance;
import Exception.InvalidAccount;
import Exception.Invalidamount;
public class Bankapp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner in = new Scanner(System.in);
		Bank bank=new Bank();
		bank.addAccount(new BankAccount(101,"Logesh",100000));
		bank.addAccount(new BankAccount(102,"Kanna",128000));
		
		try {
			System.out.println("Enter sender account number:");
			int sender = in.nextInt();
			System.out.println("Enter receiver account number:");
			int r = in.nextInt();
			System.out.println("Enter Transfer amount:");
			double amount=in.nextDouble();
			System.out.println("Enter the amount to withdraw :");
			double amt=in.nextDouble();
			
			BankAccount senderobj=bank.searchAccount(sender);
			BankAccount receiverobj=bank.searchAccount(r);
			senderobj.transfer(receiverobj,amount);
			senderobj.withdraw(amt);
			senderobj.display();
			receiverobj.display();
			
			
		}
		catch(Invalidamount i) {
			System.out.println(i.getMessage());
		}
		catch(InvalidAccount ic) {
			System.out.println(ic.getMessage());
		}
		catch(Insufficentbalance ib) {
			System.out.println(ib.getMessage());
		}
		catch(Dailylimitexceed dl) {
			System.out.println(dl.getMessage());
		}
		

	}

}
