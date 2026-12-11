package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PrepareStatementDemo {
	static final String driver ="oracle.jdbc.OracleDriver";
	static final String  url ="jdbc:oracle:thin:@localhost:1521:FREE";
	static final String uname ="YOGRAJ";
	static final String  pass ="123";
	
	public Connection getCon() 
	{
		Connection con = null;
		
		try {
			Class.forName(driver);
			con =DriverManager.getConnection(url,uname,pass);
		} catch (ClassNotFoundException | SQLException e) {
			
			e.printStackTrace();
		}
		
		return con;
	}
	
	public void register() 
	{
		PrepareStatementDemo obj = new PrepareStatementDemo();
		Connection con = obj.getCon();
		try {
			PreparedStatement pstmt1 = con.prepareStatement("INSERT INTO PATIENT VALUES(?,?,?,?)");
			PreparedStatement pstmt2 = con.prepareStatement("SELECT * FROM PATIENT");
			PreparedStatement pstmt3 = con.prepareStatement("SELECT * FROM PATIENT WHERE pid = ?");
			PreparedStatement pstmt4 = con.prepareStatement("UPDATE PATIENT SET AGE=? WHERE pid=?");
			PreparedStatement pstmt5 = con.prepareStatement("Delete From PATIENT WHERE pid=?");
			
			boolean isTrue = true;
			
			IO.println("\n Welcome to Patient Database \n");
			while(isTrue)
			{
				IO.println("\n 1. Insert new petient \n 2.view all patient data \n 3.view using id \n 4.update patient age \n 5. Delete patient \n 6. exit \n");
				int choice = Integer.parseInt(IO.readln("Enter your choice : "));
				switch(choice) 
				{
				case 1 ->{
					String pid = IO.readln("Enter pid : ");
					String pname =IO.readln("Enter pname : ");
					int page = Integer.parseInt(IO.readln("Enter age : "));
					long contact = Long.parseLong(IO.readln("Enter Contact : "));
					
					pstmt1.setString(1, pid);
					pstmt1.setString(2, pname);
					pstmt1.setInt(3, page);
					pstmt1.setLong(4, contact);
					
					int rowCount = pstmt1.executeUpdate();
					if(rowCount>0) 
					{
						IO.println(pid +" new record inserted");
					}else 
					{
						IO.println("No row affected");
					}
					
				}
				
				case 2 ->{
					ResultSet rs = pstmt2.executeQuery();
					while(rs.next()) 
					{
						IO.println(rs.getString(1) +"\t"+ rs.getString(2)+"\t" + rs.getInt(3) +"\t"+ rs.getLong(4));
					}
					
				}
				
				case 3 ->
					{
						String pid = IO.readln("Enter pid : ");
						pstmt3.setString(1, pid);
						ResultSet rs = pstmt3.executeQuery();
						while(rs.next()) 
						{
							IO.println(rs.getString(1) +"\t"+ rs.getString(2)+"\t" + rs.getInt(3) +"\t"+ rs.getLong(4));
						}
					}
					
				case 4 -> 
					{
						int age = Integer.parseInt(IO.readln("Enter page : "));
						String pid = IO.readln("Enter pid : ");
						pstmt4.setInt(1, age);
						pstmt4.setString(2, pid);
						
						int rowcount = pstmt4.executeUpdate();
						
						if(rowcount >0) 
						{
							IO.println(age +" updated \n");
						}else {
							IO.println(rowcount +" updated \n");
						}
					}
					
				case 5 -> 
				{
					String pid = IO.readln("Enter pid : ");
					pstmt5.setString(1, pid);
					int rowcount = pstmt5.executeUpdate();
					
					IO.println(rowcount +" Deleted \n");
				}
				
				case 6 -> isTrue = false ;
				
				}	
								
			}
			
			IO.println(" \n Thank You..! \n");
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	

	public static void main(String[] args) 
	{
		PrepareStatementDemo obj = new PrepareStatementDemo();
		Connection con = obj.getCon();
		obj.register();
	}

}
