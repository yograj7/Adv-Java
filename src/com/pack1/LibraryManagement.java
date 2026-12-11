package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LibraryManagement {
	String driver = "oracle.jdbc.OracleDriver";
	String url = "jdbc:oracle:thin:@localhost:1521:FREE";
	String uname = "YOGRAJ";
	String pass = "123";
	
	public Connection getCon() 
	{	Connection con = null;
		try 
		{
			Class.forName(driver);
			try 
			{
				con = DriverManager.getConnection(url, uname, pass);
			} catch (SQLException e) {
				
				e.printStackTrace();
			}
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
		return con;
	}
	
	
	public void addBook(PreparedStatement insert) 
	{
		String id = IO.readln("Enter book id : ");
		String name = IO.readln("Enter book Name : ");
		String auther = IO.readln("Enter book Auther : ");
		String genere = IO.readln("Enter book Genere : ");
		String cost = IO.readln("Enter book Cost : ");
		
		try {
			insert.setString(1, id);
		
		insert.setString(2, name);
		insert.setString(3, auther);
		insert.setString(4, genere);
		insert.setString(5, cost);
		int rowCount = insert.executeUpdate();
		
		IO.println(rowCount +" row inserted");
		
		} catch (SQLException e) {
			e.printStackTrace();
		}
	
	}
	
	public void viewAll(PreparedStatement viewAll) 
	{
		ResultSet rs;
		try {
			rs = viewAll.executeQuery();
		
		
		while(rs.next()) {
			IO.println(rs.getString(1) +"\t"+ rs.getString(2)+"\t" + rs.getString(3) +"\t"+rs.getString(4) +"\t"+ rs.getString(5));
		}
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public void delete(PreparedStatement delete) 
	{
		String id = IO.readln("Enter id for delele record : ");
		try {
			delete.setString(1, id);
		
		int rowCount =delete.executeUpdate();
		IO.println(id + " is deleted");
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public void menu() 
	{
		LibraryManagement obj = new LibraryManagement();
		Connection con = obj.getCon();
		
		try {
			PreparedStatement insert = con.prepareStatement("INSERT INTO LIBRAY VALUES(?,?,?,?,?);");
			PreparedStatement viewAll = con.prepareStatement("Select * from libray;");
			PreparedStatement delete = con.prepareStatement("DELETE FROM LIBRAY WHERE BOOKID = ?;");
		
			boolean isTrue= true;
			
			IO.println("Welcome to Library \n");
			
			while(isTrue) 
			{
				IO.println("\n 1.insert new record \n 2.view all record \n 3. delete a record \n 4.exit");
				int choice = Integer.parseInt(IO.readln("Enter your choice : "));
				
				switch(choice) 
				{
				case 1 ->
				{
					addBook(insert);	
				}
				case 2 ->{
					viewAll(viewAll);					
				}
				case 3 ->{
					delete(delete);	
				}
				case 4 ->{
					isTrue = false;
				}
				}
			}
			IO.println("Thank you..!");
		
		
		
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public static void main(String[] args) {
		LibraryManagement obj = new LibraryManagement();
		obj.menu();
	}

}
