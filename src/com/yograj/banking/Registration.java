package com.yograj.banking;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Registration 
{	
	//String register = "INSERT INTO CUSTOMERS (customer_Id,customer_name,DOB,MOBILE,EMAIL,ADDRESS,AADHAAR,PAN,RDATE) VALUES('CUST@'||custSque.nextval,?,?,?,?,?,?,?,SYSDATE)";	
	String register =
			"INSERT INTO CUSTOMERS " +
			"(customer_Id,customer_name,DOB,MOBILE,EMAIL,ADDRESS,AADHAAR,PAN,RDATE) " +
			"VALUES('CUST@'||CUSTSQUE.NEXTVAL,?,TO_DATE(?, 'YYYY-MM-DD'),?,?,?,?,?,SYSDATE)";
	
	String accountsInsert = "INSERT INTO ACCOUNTS (account_number,customer_id,password,balance,ACCOUNT_STATUS ) VALUES ('SBI@'||AccSqu.nextVal,?,?,?,'ACTIVE')";
	//String getCustomerId = "SELECT customer_id FROM ACCOUNTS WHERE MOBILE=?";
	//String dublicateMobile = "SELECT customer_id FROM ACCOUNTS WHERE MOBILE=?";
	//String dublicateEmail =  "SELECT customer_id FROM ACCOUNTS WHERE EMAIL=?";
	String getCustomerId = "SELECT customer_id FROM CUSTOMERS WHERE MOBILE=?";
	String dublicateMobile = "SELECT customer_id FROM CUSTOMERS WHERE MOBILE=?";
	String dublicateEmail  = "SELECT customer_id FROM CUSTOMERS WHERE EMAIL=?";
	
	void registerCustomer(Connection con, Scanner sc) 
	{	
		try
		{
			PreparedStatement pstmt = con.prepareStatement(register);
			PreparedStatement inAcc = con.prepareStatement(accountsInsert);
			PreparedStatement getCid = con.prepareStatement(getCustomerId);
			PreparedStatement dubMobile = con.prepareStatement(dublicateMobile);
			PreparedStatement dubEmail = con.prepareStatement(dublicateEmail);
			
			
			
			// basic details

			System.out.println("\n === Registration ===\n ");
			System.out.print(" Enter your basic details here .... ");
			
			System.out.print("\n Enter customer name : ");
			String customer_name  = sc.nextLine();
			
			System.out.println(" Enter DOB");
			System.out.print(" Enter Day [xx]: ");
			String day  = sc.nextLine().trim();
			System.out.print(" Enter Month [xx]: ");
			String month  = sc.nextLine().trim();
			System.out.print(" Enter Year [xxxx]: ");
			String year  = sc.nextLine().trim();
			
			System.out.print(" Enter mobile : ");
			String mobile  = sc.nextLine();
			if(mobile.length()!=10)
				throw new RuntimeException(" Mobile : 10 digit Required ");
			dubMobile.setString(1, mobile);
			ResultSet Dm = dubMobile.executeQuery();
			if(Dm.next()) 
			{
				throw new RuntimeException(" Mobile number already Exist");
			}
			
			System.out.print(" Enter email : ");
			String email  = sc.nextLine();
			if(!email.contains("@"))
				throw new RuntimeException(" Invalid email ");
			dubEmail.setString(1, email);
			ResultSet DE =dubEmail.executeQuery();
			if(DE.next()) 
			{
				throw new RuntimeException(" Email already Exist");	
			}
		
			
			System.out.print(" Enter address : ");
			String address  = sc.nextLine();
			
			System.out.print(" Enter Aadhaar : ");
			String adhaar  = sc.nextLine();
			if(adhaar.length()!=12)
				throw new RuntimeException(" 12 digit  Required ");
			
			System.out.print(" Enter PAN : ");
			String pan  = sc.nextLine();
			if(pan.length()!=10)
				throw new RuntimeException(" 10 digit Required ");
			
			
			
			//pstmt.setString(1, "'CUST@'||custSque.nextval");
			pstmt.setString(1, customer_name);
			pstmt.setString(2, year+"-"+month+"-"+day);
			pstmt.setString(3, mobile);
			pstmt.setString(4, email);
			pstmt.setString(5, address);
			pstmt.setString(6, adhaar);
			pstmt.setString(7, pan);
			//CREATED_AT   TIMESTAMP DEFAULT SYSTIMESTAMP
			
			int rowCount = pstmt.executeUpdate();
			
			if(rowCount>0) 
			{
				System.out.println("\t Customer Basic Information Submited !");
			}else 
			{
				throw new RuntimeException(" Customer basic info submission failed");
			}
			
			
			
			// get customer_id
			
			getCid.setString(1,mobile);
			ResultSet executeQuery = getCid.executeQuery();
			
			String Customer_id = null;
			if(executeQuery.next()) 
			{
				Customer_id = executeQuery.getString(1);
			}else 
			{
				throw new RuntimeException(" Customer id not found in Customer table");
			}
			
			
			
			//  Account Details
			
			System.out.print("\n Enter Account detals here ...\n");
			
			System.out.print(" Enter Password : ");
			String password = String.valueOf(sc.nextLine().trim().hashCode());		//Convert hashcode
			
			System.out.print(" Enter Initial balance : ");
			double balance = Double.parseDouble(sc.nextLine());
			
			inAcc.setString(1, Customer_id);
			inAcc.setString(2, password);
			inAcc.setDouble(3, balance);
			//ACCOUNT_STATUS VARCHAR2(10) DEFAULT 'ACTIVE',
			int rowCount1 = inAcc.executeUpdate();
			
			if(rowCount1>0) 
			{
				System.out.println(" Cutomer registered successfully !");
			}else 
			{
				throw new RuntimeException("Customer registration fail");
			}
			
		}catch(Exception e) 
		{
			e.printStackTrace();
		}
		
	}
}
