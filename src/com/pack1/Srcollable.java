package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Srcollable {
	
	String driver = "oracle.jdbc.OracleDriver";
	String url = "jdbc:oracle:thin:@localhost:1521:FREE";
	String uname = "YOGRAJ";
	String pass = "123";
	
	public Connection getCon() 
	{	Connection con = null;
		try {
			Class.forName(driver);
			try {
				con = DriverManager.getConnection(url, uname, pass);
			} catch (SQLException e) {
				
				e.printStackTrace();
			}
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		return con;
	}
	
	public void reverse() {
		
		try {
			Statement stmt = getCon().createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_READ_ONLY);
			ResultSet rs = stmt.executeQuery("SELECT * FROM EMPLOYEE");
			
		
			IO.println("Reverse \n");
			
			rs.afterLast();
			
			while(rs.previous()) 
			{
				IO.println(rs.getString(1)+"\t"+ rs.getString(2)+"\t"+rs.getString(3)+"\t"+rs.getInt(4)+"\t"+rs.getString(5));
			}
			
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}
	
	
	public void retrive() 
	{
		
		try {
			Statement stmt = getCon().createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_READ_ONLY);
			ResultSet rs = stmt.executeQuery("SELECT * FROM EMPLOYEE");
			
			IO.println("retriving ...\n");
			rs.beforeFirst();
			
			while(rs.next()) 
			{
				IO.println(rs.getString(1)+"\t"+ rs.getString(2)+"\t"+rs.getString(3)+"\t"+rs.getInt(4)+"\t"+rs.getString(5));
			}
			
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
	}
	
	public void update() 
	{

		try {
			Statement stmt = getCon().createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_UPDATABLE);
			ResultSet rs = stmt.executeQuery("SELECT eid,efname,esal FROM EMPLOYEE");
			
			String id = IO.readln("Enter your id : ");
			String sal = IO.readln("Enter you new sal : ");
			
			rs.beforeFirst();
			
			while(rs.next()) {
				if(rs.getString(1).equals(id)) 
				{
					IO.println("Old sal : "+rs.getString(1)+" "+ rs.getString(3));
					rs.updateString("esal", sal);
					rs.updateRow();
					IO.println("row updated \n");
					
					IO.println("New sal : "+rs.getString(1)+" "+ rs.getString(3));
					break;
				}
			}
			
			try
			{
				System.out.println("waiting for 15s");
				Thread.sleep(15000);
			}
			catch(Exception e)
			{
				e.printStackTrace();
			}
			
			
		} catch (SQLException e) 
		{
			e.printStackTrace();
		}
	
	}
	
	public void menu() {
		Srcollable obj =new Srcollable();
		
		boolean isTrue = true;
		while(isTrue) {
		IO.println("\n 1. retrive data forward \n 2. retrive reverse \n 3. update \n 4. exit \n");
		int choice = Integer.parseInt(IO.readln("Enter your choice : "));
		
		switch(choice) {
		case 1-> obj.retrive();
		case 2 -> obj.reverse();
		case 3 -> obj.update();
		case 4 -> isTrue= false;
		default -> IO.println(" invalid choice \n");
		}
		}
		
		IO.println("Exit done...");
	}
	
	public static void main(String[] args) {
		
		Srcollable obj =new Srcollable();
		obj.menu();
	}

}
