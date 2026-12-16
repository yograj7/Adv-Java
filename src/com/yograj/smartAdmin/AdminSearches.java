package com.yograj.smartAdmin;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

import com.yograj.banking.Database;

public class AdminSearches 
{
	Scanner sc = new Scanner(System.in);
	//String result = " SELECT c.Customer_id, c.customer_name, c.mobile, c.email, a.account_number, a.balance, a.account_status FROM customers c JOIN ACCOUNTS a ON c.customer_id = a.customer_id where customer_id = ? OR MOBILE = ? OR EMAIL = ? OR AADHAAR= ? OR PAN = ?";
	String result = "SELECT C.CUSTOMER_ID, C.CUSTOMER_NAME, C.MOBILE, C.EMAIL, A.ACCOUNT_NUMBER, A.BALANCE, A.ACCOUNT_STATUS"
			+ " FROM CUSTOMERS C "
			+ " JOIN ACCOUNTS A "
			+ " ON C.CUSTOMER_ID = A.CUSTOMER_ID "
			+ " WHERE C.CUSTOMER_ID = ? OR C.MOBILE = ? OR C.EMAIL = ? OR C.AADHAAR = ? OR C.PAN = ?";
	void search(Connection con) 
	{
		boolean isTrue = true;
		
//		System.out.println("Enter customer_id : ");
//		String customerId = sc.nextLine();
		
		
		while(isTrue) 
		{	
			System.out.print("\n Search By \n 1.Customer ID \n 2.Mobile Number \n 3.Email \n 4.Aadhar number \n 5.PAN \n Enter your choice : ");
			int choice = Integer.parseInt(sc.nextLine());
			System.out.print("Enter Searchable Input : ");
			String search = sc.nextLine().trim();
			
			try
			{
				PreparedStatement pstmt = con.prepareStatement(result);
				pstmt.setString(1, search);
				pstmt.setString(2, search);
				pstmt.setString(3, search);
				pstmt.setString(4, search);
				pstmt.setString(5, search);
				ResultSet rs = pstmt.executeQuery();
				
				boolean found = false;
				while(rs.next()) 
				{
					found = true;
					System.out.println
					(
							"\n Customer Id : \t"+rs.getString(1)+
							"\n Name    : \t"+rs.getString(2)+
							"\n Mobile  : \t"+rs.getString(3)+
							"\n Email   : \t"+rs.getString(4)+
							"\n Account : \t"+rs.getString(5)+
							"\n Balance : \t"+rs.getString(6)+
							"\n Status  : \t"+rs.getString(7)
				
							
					);
				}
					
				if(!found) 
				{
					throw new RuntimeException(" Customer NOT found");					
				}
				
			}catch(Exception e) 
			{
				e.printStackTrace();
			}
			
//			switch(choice)
//			{
//			    case 1 -> searchByCustomerId(con, search);
//			    case 2 -> searchByMobile(con, search);
//			    case 3 -> searchByEmail(con, search);
//			    case 4 -> searchByAadhaar(con, search);
//			    case 5 -> searchByPan(con, search);
//			    default -> System.out.println("Invalid choice");
//			}
		}
	}
	
	
//	void searchByCustomerId(String id) 
//	{
//		
//	}
//	void searchByAccountNo(String id) 
//	{
//		
//	}
//	void searchByMobileNo(String id) 
//	{
//		
//	}
//	void searchByEmail(String id) 
//	{
//		
//	}
//	void searchByPAN(String id) 
//	{
//		
//	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
