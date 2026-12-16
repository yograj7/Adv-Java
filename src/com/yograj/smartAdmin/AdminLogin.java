package com.yograj.smartAdmin;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

import com.yograj.banking.Database;

public class AdminLogin 
{
	String loginSql = "SELECT password FROM ADMINS WHERE admin_id =?";
	
	public void adminLogin(Connection con,Scanner sc) 
	{
		try 
		{
			PreparedStatement pstmt = con.prepareStatement(loginSql);
			System.out.print(" Enter Admin Id : ");
			String adminId = sc.nextLine();
			System.out.print(" Enter password Id : ");
			String password = String.valueOf(sc.nextLine().trim().hashCode());		//Convert hashcode
			
			pstmt.setString(1, adminId);
			ResultSet rs = pstmt.executeQuery();
			
			if(rs.next()) 
			{
					if(rs.getString(1).equals(password)) 
					{
						new AdminDashboard().adminDashboard(con);       // error
					}else 
					{
						System.err.println("Invalid password");
					}	
			}else 
			{
				System.err.println("Admin NOT Exists");
			}
				
		}catch(Exception e) 
		{
			e.printStackTrace();
		}
		finally 
		{
			sc.close();
		}
	}
}
