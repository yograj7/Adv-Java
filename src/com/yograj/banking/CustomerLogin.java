package com.yograj.banking;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class CustomerLogin 
{
	Scanner sc = new Scanner(System.in);
	String loginSql = "SELECT password FROM ACCOUNTS WHERE customer_id =?";
	void login(Connection con) 
	{
		try 
		{
			PreparedStatement pstmt = con.prepareStatement(loginSql);
			System.out.print(" Enter customer Id : ");
			String customerId = sc.nextLine();
			System.out.print(" Enter password : ");
			String password = String.valueOf(sc.nextLine().trim().hashCode());		//Convert hashcode
			
			pstmt.setString(1, customerId);
			ResultSet rs = pstmt.executeQuery();
			
			if(rs.next()) 
			{
					if(rs.getString(1).equals(password)) 
					{
						System.out.println("\t Login Successfully !");
						new CustomerDashboard().dashboard(con,customerId);
					}else 
					{
						System.err.println(" Invalid password");
					}	
			}else 
			{
				System.err.println(" Customer NOT Exists");
			}
				
		}catch(Exception e) 
		{
			e.printStackTrace();
		}
		
	}
}
