package com.yograj.smartAdmin;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class FreezAndUnfreez 
{
	void freeAndUnfreez(Connection con, String status,Scanner sc) 
	{
		String sql = "UPDATE ACCOUNTS SET account_status = ? where customer_id = ? ";
		System.out.print("\n Enter customer_id to "+status+" Account : ");
		String customer_id =sc.nextLine().trim();
		try 
		{
			PreparedStatement pstmt = con.prepareStatement(sql);
			pstmt.setString(1, status);
			pstmt.setString(2, customer_id);
			int rc = pstmt.executeUpdate();
			if(rc==0) 
			{				
				System.out.println(customer_id + "Account NOT found");
			}else 
			{
				System.out.println(" Account updated status: "+status);
			}
		} catch (SQLException e) 
		{
			e.printStackTrace();
		}
	}
}
