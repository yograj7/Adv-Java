package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLSyntaxErrorException;
import java.sql.Statement;

public class JDBCApp3 {
	
	static String driver ="oracle.jdbc.OracleDriver";
	static String url ="jdbc:oracle:thin:@localhost:1521:FREE";
	static String uname ="YOGRAJ";
	static String pass ="123";
	
	static Connection getcon() 
	{
		Connection con = null;
		
		try {
			Class.forName(driver);
			con = DriverManager.getConnection(url,uname,pass);
		}catch(Exception e) 
		{
			e.printStackTrace();
		}
		
		return con;
	}
	
	public void meth1() 
	{
		IO.println("\n Retriving data from Employee... \n");
		try {
			Connection con = JDBCApp3.getcon();
			Statement stmt = con.createStatement();
			ResultSet rs = stmt.executeQuery("SELECT * FROM EMPLOYEE");
			
			while(rs.next())
			{	
				IO.println(" " + rs.getString(1)+"\t"+ rs.getString(2) +"\t"+ rs.getString(3)+"\t"+rs.getInt(4)+"\t"+ rs.getString(5));
			}
			
		}catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public void meth2() 
	{
		IO.println("\n Insert data in Employee \n");
		try {
			Connection con = JDBCApp3.getcon();
			Statement stmt =con.createStatement();
			
			String eid = IO.readln("Enter eid : ");
			String fname = IO.readln("Enter fname : ");
			String lname = IO.readln("Enter Lname : ");
			int sal = Integer.parseInt(IO.readln("Enter sal : "));
			String address = IO.readln("Enter Address : ");
			
			int rowCount = stmt.executeUpdate("insert into employee values('"+eid+"','"+fname+"','"+lname+"', '"+sal+"', '"+address+"')");
			if(rowCount>0) 
			{
				IO.println(eid +" new record inserted");
			}else 
			{
				IO.println("No row affected");
			}
			
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		
	}
	
	
	
	public void meth3() 
	{
		IO.println("\n retrive using id \n");
		
		try {
			
			Connection con = JDBCApp3.getcon();
			Statement stmt =con.createStatement();
			
			String eid = IO.readln("Enter eid : ");			
			ResultSet rs = stmt.executeQuery("select * from employee where eid='"+eid+"'");
			
			boolean isfound = false;
			while(rs.next()) 
			{
				if(rs.getString(1).equalsIgnoreCase(eid)) 
				{
					IO.println(rs.getString(1)+"  "+ rs.getString(2) +"     "+ rs.getString(3)+"     "+rs.getInt(4)+"     "+ rs.getString(5));
					isfound = true;
				}
			}
			
			if(!isfound) 
			{
				IO.println(eid + " is not found");
			}
			
		}catch (SQLSyntaxErrorException e) 
		{
			e.printStackTrace();
			
		}catch(Exception e) 
		{
			e.printStackTrace();
		}
	}
	
	
	
	public void meth4() 
	{
		IO.println("\n Update Employee salary using Id \n");
		try {
			Connection con = JDBCApp3.getcon();
			Statement stmt = con.createStatement();
			
			String eid = IO.readln("Enter eid : ");
			int sal = Integer.parseInt(IO.readln("Enter new sal : "));
			
			int rowCount = stmt.executeUpdate("UPDATE employee SET esal = '"+sal+"' WHERE eid ='"+eid+"'");
			if(rowCount>0) 
			{
				IO.println(eid +" Updated");
			}else 
			{
				IO.println(eid + "is not found ");
			}
			
			
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		
	}
	
	public void meth5() 
	{
		IO.println("\n delete specific record using eid \n");
		try {
			Connection con = JDBCApp3.getcon();
			Statement stmt = con.createStatement();
			
			String eid = IO.readln("Enter eid : ");
			int rowCount =stmt.executeUpdate("delete from employee where eid ='"+eid+"'");
			
			if(rowCount>0) 
			{
				IO.println(eid +" Deleted");
			}else 
			{
				IO.println("No record Deleted");
			}
			
		}catch(Exception e) 
		{
			e.printStackTrace();
		}
		
	}
	

	public static void main(String[] args)
	{	boolean isTrue = true;
		JDBCApp3 obj = new JDBCApp3();
		while(isTrue) 
		{
			int choice = Integer.parseInt(IO.readln("\n 1. retrive data \n 2. Insert data \n 3. retrive specific using eid \n 4. update using eid \n 5. delete using eid \n 6. Exit \n \n Enter your choice : "));
			
			switch(choice) 
			{
			case 1 -> obj.meth1();
			case 2 -> obj.meth2();
			case 3 -> obj.meth3();
			case 4 -> obj.meth4();
			case 5 -> obj.meth5();
			case 6 -> isTrue = false;
			default -> System.err.println("Invalid choice : ");
			}
		}
		
		IO.println("\n Exit , Thank you for visiting ...");
	}

}
