package com.yograj.smartAdmin;

import java.sql.Connection;
import java.util.Scanner;

import com.yograj.banking.SmartBanking;

public class AdminDashboard 
{
	Scanner sc = new Scanner(System.in);
	public void adminDashboard(Connection con) 
	{
		System.out.println("\t Login Successfully !");
		boolean isTrue = true;
		while(isTrue) 
		{
			System.out.print("\n 1.View All Customer \n 2.Search customer \n 3.View All Accounts \n 4.View All Transactions \n 5.search Transaction \n 6.Freeze Account \n 7.Unfreez Account \n 8.Close Customer Account \n 9.Daily Transaction Summary \n 10.Logout \n Enter your Choice : ");
			int choice = Integer.parseInt(sc.nextLine());
			String status = "ACTIVE";
			
			switch(choice) 
			{
				case 1 -> new AdminViewOperation().viewCustomer(con);
				case 2 -> new AdminSearches().search(con);
				case 3 -> new AdminViewOperation().viewAllAccounts(con); 
				case 4 -> new AdminViewOperation().viewAllTransaction(con);
				case 5 -> new AdminSearches().search(con);
				case 6 ->{
							status = "FREEZ";
							new FreezAndUnfreez().freeAndUnfreez(con, status,sc);
						 }
				case 7 ->{
							status = "ACTIVE";
							new FreezAndUnfreez().freeAndUnfreez(con, status,sc);
						 }
				case 8 ->{
							status = "CLOSED";
							new FreezAndUnfreez().freeAndUnfreez(con, status,sc);
						 }
				case 9 -> new AdminViewOperation().dailyTransactionSummary(con);
				case 10 -> isTrue=false;    
				default -> System.out.println("Invalid Choice ");
			}
			
		}
		
		sc.close();
	}
}
