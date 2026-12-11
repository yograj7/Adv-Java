package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Savepoint;

public class TMbanking {
	
	 	static final String driver = "oracle.jdbc.OracleDriver";
	    static final String url = "jdbc:oracle:thin:@localhost:1521:FREE";
	    static final String uname = "YOGRAJ";
	    static final String pass = "123";
	    
	    String sql1 = "SELECT BALANCE FROM bank_account WHERE ACC_NO = ?";
	    String sql2 = "UPDATE bank_account SET BALANCE = ? WHERE ACC_NO = ?";
	    
	    
	    
	   public static Connection getCon() throws Exception 
	    {
	        Class.forName(driver);
	        Connection con = DriverManager.getConnection(url, uname, pass);
	        System.out.println("Connection created");
	        return con;
	    }
	   
	   
	  void banking() 
	  {
		  try(Connection con = TMbanking.getCon())
		  {
			  	System.out.println("Auto commit on : " + con.getAutoCommit());
	            con.setAutoCommit(false);
	            System.out.println("Auto commit on : " + con.getAutoCommit());

	            Savepoint sp = con.setSavepoint();
	            
	            
	            PreparedStatement stmt = con.prepareStatement(sql1);
	            
	            int accNosender = Integer.parseInt(IO.readln("Enter acc no from : "));
	            int accNoreceiver = Integer.parseInt(IO.readln("Enter acc no to : "));
	            int amount = Integer.parseInt(IO.readln("Enter amount : "));
	            
	            if (amount <= 0 || accNosender == accNoreceiver) {

	                IO.println("Invalid transaction details");
	                return;
	            }
	            
	            stmt.setInt(1, accNosender);
	            ResultSet rs = stmt.executeQuery();
	            int cbal = 0;
	            if(rs.next()) 
	            {
	            	 cbal =rs.getInt(1);
	            }else 
	            {

	                IO.println("Sender account not found");
	                return;
	            }
	            
	            stmt.setInt(1, accNoreceiver);

	            ResultSet rs2 = stmt.executeQuery();

	            int rbal;

	            if (rs2.next()) {

	                rbal = rs2.getInt(1);

	            } else {

	                IO.println("Receiver account not found");
	                return;
	            }
	            
	            if(cbal<amount)
	            {
	            	IO.println("insufficient balance");
	            	return;
	            }else 
	            {
	            	PreparedStatement pstmt = con.prepareStatement(sql2);
	            	PreparedStatement pstmt2 = con.prepareStatement(sql2);
	            	
	            	pstmt.setInt(1, cbal-amount);
	            	pstmt.setInt(2, accNosender);
	            	int rc = pstmt.executeUpdate();
	            	
	            	pstmt2.setInt(1, rbal+amount);
	            	pstmt2.setInt(2, accNoreceiver);
	            	
	            	int rc2 = pstmt2.executeUpdate();
	            	
	            	if(rc > 0 && rc2 > 0 ) 
	            	{
	            		con.commit();
	            		IO.println(" transaction done...");
	            	}else {
	            		con.rollback(sp);
	            		IO.println(" transaction fail...");
	            	}
	            	
	            	stmt.close();
	            	pstmt.close();
	            	pstmt2.close();
	            }
	            }
		  
		  catch(Exception e) 
		  {
			  e.printStackTrace();
		  }
	  }
	    
	    

	public static void main(String[] args) {
		new TMbanking().banking();

	}

}
