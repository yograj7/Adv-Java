package com.yograj.banking;

import java.sql.Connection;
import java.util.Scanner;

public class CustomerDashboard 
{
	Scanner sc = new Scanner(System.in);
	void dashboard(Connection con ,String customerId) 
	{
		System.out.println("\n --- CUSTOMER DASHBOARD ----");
		boolean isTrue = true;
		while(isTrue) 
		{
			System.out.print("\n 1.Check account balance \n 2.Deposite Money \n 3.Withdraw \n 4.Transfer money \n 5.Mini statement \n 6.Change pin \n 7.Update profile (SKIP) \n 8.Close Account(SKIP) \n 9.Logout \n Enter your Choice : ");
			int choice = Integer.parseInt(sc.nextLine());
			switch(choice)
			{
				case 1->new CheckBalance().getCurrentBalance(con, customerId);
				case 2->
				{
					System.out.println("\n Deposit MONEY \n");
					System.out.println(" Enter amount to deposite : ");
					double amount = Double.parseDouble(sc.nextLine());
					new DepositeMoney().deposit(con,customerId, amount);
				}
				case 3->
				{
					System.out.println("\t WITHDRAW MONEY");
					System.out.println(" Enter amount to withdraw : ");
					double amount = Double.parseDouble(sc.nextLine());
					new WithdrawMoney().withdraw(con,customerId, amount);
				}
				case 4-> new FundTransfer().fundTransfer(con,customerId);
				case 5-> new MiniStatement().miniStatement(con,customerId);
				case 6-> new ChangePin().changePin(con,customerId);
				case 7->{}
				case 8->{}
				case 9-> isTrue = false;
				default -> System.err.println(" Invalid choice ");
			}
		}
	}
}
