package com.yograj.smartAdmin;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AdminViewOperation 
{
	
	void viewCustomer(Connection con) 
	{
		String sql = "SELECT * FROM CUSTOMERS";
		try 
		{
			PreparedStatement pstmt = con.prepareStatement(sql);
			ResultSet rs = pstmt.executeQuery();
			
			while(rs.next()) 
			{
				System.out.println(" "+rs.getString(1)+"\t"+rs.getString(2)+"\t"+rs.getString(3)+"\t"+rs.getString(4)+"\t"+rs.getString(5)+"\t"+rs.getString(6)+"\t"+rs.getString(7)+"\t"+rs.getString(8)+"\t"+rs.getString(9));
			}
		}
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
	}
	
	
	void viewAllAccounts(Connection con) 
	{
		String sql = "SELECT * FROM ACCOUNTS";
		try 
		{
			PreparedStatement pstmt = con.prepareStatement(sql);
			ResultSet rs = pstmt.executeQuery();
			
			while(rs.next()) 
			{
				System.out.println(" "+rs.getString(1)+"\t"+rs.getString(2)+"\t"+rs.getString(3)+"\t"+rs.getString(4)+"\t"+rs.getString(5));
			}
		}
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		
	}
	
	
	
	
	void viewAllTransaction(Connection con) 
	{
		String sql = "SELECT * FROM TRANSACTIONS";
		try 
		{
			PreparedStatement pstmt = con.prepareStatement(sql);
			ResultSet rs = pstmt.executeQuery();
			
			while(rs.next()) 
			{
				System.out.println(" "+rs.getString(1)+"\t"+rs.getString(2)+"\t"+rs.getString(3)+"\t"+rs.getString(4)+"\t"+rs.getString(5)+"\t"+rs.getString(6));
			}
		}
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		
	}
	
	void dailyTransactionSummary(Connection con) 
	{
		String Totalsql = "select sum(balance)";    // incomplete
		String TDsql = "select sum(balance)";    // incomplete
		String TWsql = "select sum(balance)";    // incomplete
		String TTsql = "select sum(balance)";    // incomplete
		String Successsql = "select sum(balance)";    // incomplete
		String failsql = "select sum(balance)";    // incomplete
		try {
			PreparedStatement totalTran = con.prepareStatement(Totalsql);
			PreparedStatement Tdep = con.prepareStatement(Totalsql);
			PreparedStatement Twith = con.prepareStatement(Totalsql);
			PreparedStatement TTran = con.prepareStatement(Totalsql);
			PreparedStatement succ = con.prepareStatement(Totalsql);
			PreparedStatement fail = con.prepareStatement(Totalsql);
			
			ResultSet Trs = totalTran.executeQuery();
			ResultSet drs = Tdep.executeQuery();
			ResultSet wrs = Twith.executeQuery();
			ResultSet trs = TTran.executeQuery();
			ResultSet s = TTran.executeQuery();
			ResultSet f = TTran.executeQuery();
			
			
			
			
			if(Trs.next()) 
			{
				System.out.println(" Daily Transaction Summary ");
				Trs.previous();
				while(Trs.next()) 
				{
					System.out.println("\nTotal Transaction : "
							+ "\nTotal Deposits : "
							+ "\nTotal Withdraw : "
							+ "\nTotal Transfer : "
							+ "\nSuccessFul : "
							+ "\nFailed : "
							);
				}
			}
			
			
		} catch (SQLException e) 
		{
			e.printStackTrace();
		}
	}
}
