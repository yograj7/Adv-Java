package com.yograj.banking;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Savepoint;
import java.util.Scanner;

public class FundTransfer 
{
	Scanner sc = new Scanner(System.in);
	String verifyReceiver = "select customer_id from ACCOUNTS WHERE CUSTOMER_ID = ?";
	void fundTransfer(Connection con,String id) 
	{
		
		System.out.println("\t === FUND TRANSFER ===");
		System.out.print("\n receiver customer id : ");
		String receiver = sc.nextLine();
		String status = "SUCCESS";
		if(id.equals(receiver))
			throw new RuntimeException("Sender and receiver cannot be same");
		
		
		// VERIFY RECEIVER EXISTS OR NOT
		try {
			PreparedStatement pstmt = con.prepareStatement(verifyReceiver);
			pstmt.setString(1, receiver);
			ResultSet rs = pstmt.executeQuery();
			
			if(!rs.next()) 
			{
				throw new RuntimeException(" Receiver is NOT found... ");
			}
		} catch (SQLException e) 
		{
			e.printStackTrace();
		}
		
		System.out.print("\n receiver amount : ");
		double amount = Double.parseDouble(sc.nextLine());
				
		
		try
		{
//			CallableStatement cs = con.prepareCall("{call TRANSFER_MONEY(?,?,?)}"); // procedure
//			cs.setString(1, id);
//			cs.setString(2, receiver);
//			cs.setDouble(3, amount);
//			boolean execute = cs.execute();
			
			con.setAutoCommit(false);
			Savepoint sp = con.setSavepoint();
			if(new WithdrawMoney().withdraw(con,id,amount) == new DepositeMoney().deposit(con,receiver,amount))
			{
				con.commit();
				System.out.println("\n Transaction Completed...");
			}else 
			{
				con.rollback(sp);
				con.commit();
				status = "FAIL";
				System.out.println("\n Transaction failed...");
			}
			con.setAutoCommit(true);
			PreparedStatement pstmt = con.prepareStatement("INSERT INTO TRANSACTIONS VALUES('TRS@'||TRANS_SEQ.NEXTVAL,SYSDATE,?,?,?,?)");
			
			pstmt.setString(1, receiver); 	//customer id
			pstmt.setString(2, "D");		 //type
			pstmt.setDouble(3, amount);		 //amount
			pstmt.setString(4, status); 	 //status
			int rc = pstmt.executeUpdate();
			
			if(rc==0)
				throw new RuntimeException("Transaction Insertion failed");
			pstmt.setString(1, id);      	 //customer id
			pstmt.setString(2, "W"); 		 //type
			pstmt.setDouble(3, amount);  	 //amount
			pstmt.setString(4, status);  	 //status
			int rc1 = pstmt.executeUpdate();
			
			if(rc1==0)
				throw new RuntimeException("Transaction Insertion failed");
			
		}catch(Exception e) 
		{
			e.printStackTrace();
		}
		
		
	}
}
