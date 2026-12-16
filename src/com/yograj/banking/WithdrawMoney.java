package com.yograj.banking;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class WithdrawMoney 
{
	Scanner sc = new Scanner(System.in);
	int withdraw(Connection con,String id,double amount) 
	{		
		double balance = new CheckBalance().checkBalance(con,id);
		
		//System.out.println("\t WITHDRAW MONEY");
		//System.out.println("Enter amount to withdraw : ");
		//double amount = Double.parseDouble(sc.nextLine());
		if(amount>balance) 
		{
			throw new RuntimeException("Insuffiecient Balance");
		}else 
		{
			try
			{
				PreparedStatement checkStatus = con.prepareStatement("SELECT account_status from Accounts where customer_id =?");
				checkStatus.setString(1, id);
				ResultSet rs = checkStatus.executeQuery();
				String status = "NOT ACTIVE";
				if(rs.next()) 
				{
					status = rs.getString(1);
				}else 
				{
					System.out.println(id+" Account Status is : "+ status);
				}
				
				if(status.equalsIgnoreCase("ACTIVE"))
				{
				
					PreparedStatement pstmt = con.prepareStatement("UPDATE ACCOUNTS SET BALANCE = BALANCE - ? WHERE CUSTOMER_ID= ? and Account_status != 'ACTIVE'");
					pstmt.setDouble(1, amount);
					pstmt.setString(2, id);
					int rc = pstmt.executeUpdate();
					if(rc>0) 
					{
						System.out.println(" Withdraw SuccessFul ");
						return 1;
					}else 
					{
						throw new RuntimeException(" Withdraw failed ");
					}
				}
				
			}catch(Exception e) 
			{
				e.printStackTrace();
			}
		}
		
		sc.close();
		return 0;
	}
}
