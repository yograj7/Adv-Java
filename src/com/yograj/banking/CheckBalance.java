package com.yograj.banking;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class CheckBalance 
{
	double checkBalance(Connection con,String id) 
	{
		double balance = 0;
		try
		{
			PreparedStatement pstmt = con.prepareStatement("SELECT balance FROM ACCOUNTS WHERE customer_id =?");
			pstmt.setString(1, id);
			ResultSet rs = pstmt.executeQuery();
			
			if(rs.next()) 
			{
				 balance = rs.getDouble(1);
				 
				 return balance;
			}else 
			{
				throw new RuntimeException(" Customer NOT found to access Check balance...");
			}
		} catch (Exception e) 
		{
			
			e.printStackTrace();
		}
		
		return balance;
	}
	
	void getCurrentBalance(Connection con,String id)
	{
		System.out.println(" Your Current Balance : "+checkBalance(con, id));
	}
}
