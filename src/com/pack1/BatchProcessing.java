package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.Scanner;

public class BatchProcessing {
	
	static final String driver = "oracle.jdbc.OracleDriver";
    static final String url    = "jdbc:oracle:thin:@localhost:1521:FREE";
    static final String uname  = "YOGRAJ";
    static final String pass   = "123";
    
    String sql ="insert into emp11 values(?,?)";
    
    Scanner sc = new Scanner(System.in);

	public Connection getCon() throws Exception 
    {
        Class.forName(driver);
        Connection con = DriverManager.getConnection(url, uname, pass);
        System.out.println("Connection created");
        return con;
    }
	
	void meth1()
	{
		try {
			Connection con = getCon();
			//Statement stmt = con.createStatement();	
			PreparedStatement pstmt = con.prepareStatement(sql);
			IO.println("enter no : ");
			int noq = Integer.parseInt(sc.nextLine());
			
			for(int i=1;i<= noq;i++) 
			{
				String id = IO.readln("Enter id : ");
				String name = IO.readln("Enter name : ");
				pstmt.setString(1, id);
				pstmt.setString(2, name);
				pstmt.addBatch();
				
				//stmt.addBatch(sc.nextLine());
				
			}
			
			IO.println("All no "+noq +" added to batch");
			int[] arr = pstmt.executeBatch();
			
			for(int x:arr)
				IO.println("******"+x+"***************");
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	void meth2()
	{
		try {
			Connection con = getCon();
			Statement stmt = con.createStatement();	
			//PreparedStatement pstmt = con.prepareStatement(sql);
			IO.println("enter no : ");
			int noq = Integer.parseInt(sc.nextLine());
			
			for(int i=1;i<= noq;i++) 
			{				
				stmt.addBatch(sc.nextLine());	
			}
			
			IO.println("All no "+noq +" added to batch");
			int[] arr = stmt.executeBatch();
			
			for(int x:arr)
				IO.println("******"+x+"***************");
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void main(String[] args) {
		new BatchProcessing().meth1();

	}

}
