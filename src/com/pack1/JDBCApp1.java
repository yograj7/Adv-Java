package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;

public class JDBCApp1 {
	
	String driver = "oracle.jdbc.OracleDriver";
	String DBurl = "jdbc:oracle:thin:@localhost:1521:FREE";
	String uname = "YOGRAJ";
	String pwd = "123";
	
	void connect() 
	{
		System.out.println("Connecting to database");
		try {
			Class.forName(driver);
			Connection con = DriverManager.getConnection(DBurl, uname, pwd);
			System.out.println("connection created !");
			con.createStatement();
			con.close();
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}
		
	public static void main(String [] arg) {
		 JDBCApp1 obj=new JDBCApp1();
		 obj.connect();
		 
	}

}
