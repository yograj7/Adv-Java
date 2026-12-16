package com.yograj.banking;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class DepositeMoney 
{
	Scanner sc = new Scanner(System.in);
	int deposit(Connection con,String id,double amount)
	{
		
		//System.out.println("\n WITHDRAW MONEY \n");
		//System.out.println(" Enter amount to withdraw : ");
		//double amount = Double.parseDouble(sc.nextLine());
		if(amount<=0) 
		{
			throw new RuntimeException("Amount must be +ve Number");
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
				
					PreparedStatement pstmt = con.prepareStatement("UPDATE ACCOUNTS SET balance = BALANCE + ? WHERE customer_id = ? and Account_status = 'ACTIVE'");
					pstmt.setDouble(1, amount);
					pstmt.setString(2, id);
					int rc = pstmt.executeUpdate();
					
					if(rc>0) 
					{
						System.out.println(amount+" Withdraw Sucessfully");
						return 1;
					}else 
					{
						throw new RuntimeException(" Withdraw Failed");
					}
				}
				
				
			}catch(Exception e) 
			{
				e.printStackTrace();
			}
		}
		return 0;
		
		
		
	}
}
