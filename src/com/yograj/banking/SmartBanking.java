package com.yograj.banking;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;

import com.yograj.smartAdmin.AdminLogin;

public class SmartBanking 
{
	public static void main(String[] args) 
	{
		try (Scanner sc = new Scanner(System.in);
				Connection con =new Database().getCon();	
			)
		{
			System.out.println("\n ===== Welcome To Smart Banking ==== \n");
			boolean isTrue = true;
			
			while(isTrue) 
			{	
				System.out.print("\n 1.Customer Login \n 2.Customer registration\n 3.Admin Login \n 4.exit \n Enter your choice : ");
				int choice = Integer.parseInt(sc.nextLine());
				switch(choice) 
				{
					case 1 -> new CustomerLogin().login(con);
					case 2 -> new Registration().registerCustomer(con,sc);
					case 3 -> new AdminLogin().adminLogin(con,sc);
					case 4 -> isTrue = false;
					default -> System.err.println(" Invalid choice");
				}
			}
		} catch (SQLException e) 
		{	
			e.printStackTrace();
		}
	}

}
