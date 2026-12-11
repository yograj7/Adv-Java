package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class RegisterAndLogin {
	
	private static final String driver ="oracle.jdbc.OracleDriver";
	private static final String  url ="jdbc:oracle:thin:@localhost:1521:FREE";
	private static final String uname ="YOGRAJ";
	private static final String  pass ="123";
	
	
	public Connection getcon() 
	{
		Connection con =null;
		try {
			Class.forName(driver);
			con = DriverManager.getConnection(url,uname,pass);
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		
		return con;
	}
	
	public void register() 
	{
		RegisterAndLogin obj = new RegisterAndLogin();
		Connection con = obj.getcon();
		try {
			Statement stmt = con.createStatement();
			
			IO.println("register new User \n");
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
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	public void login() 
	{
		RegisterAndLogin obj = new RegisterAndLogin();
		Connection con =obj.getcon();
		try {
			Statement stmt = con.createStatement();
			ResultSet rs = stmt.executeQuery("select eid,efname from employee");
			
			IO.println("Login here \n");
			String eid = IO.readln("Enter user id : ");
			String EFname = IO.readln("Enter user name : ");
			
			boolean isTrue = false;
			while(rs.next()) 
			{
				if(rs.getString(1).equalsIgnoreCase(eid) && rs.getString(2).equalsIgnoreCase(EFname)) 
				{
					IO.println("Login Successfully");
					isTrue = true;
					//menu();
				}
			}
			
			if(!isTrue) 
			{
				IO.println("\n Invalid Credentials \n");
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	
	private void showAllEmp()
	{
		RegisterAndLogin obj = new RegisterAndLogin();
		Connection con = obj.getcon();
		try {
			Statement stmt = con.createStatement();
			ResultSet rs = stmt.executeQuery("SELECT * FROM EMPLOYEE");
			
			while(rs.next()) 
			{
				IO.println(rs.getString(1)+"  "+ rs.getString(2) +"     "+ rs.getString(3)+"     "+rs.getInt(4)+"     "+ rs.getString(5));
			}
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	
	private void UpdateSal()
	{
		RegisterAndLogin obj = new RegisterAndLogin();
		Connection con = obj.getcon();
		try {
			Statement stmt = con.createStatement();
			
			String eid = IO.readln("Enter eid : ");
			int sal = Integer.parseInt(IO.readln("Enter new salary : "));
			int rowCount = stmt.executeUpdate("UPDATE EMPLOYEE SET SALARY = '"+sal+"' where eid='"+eid+"'");
			
			if(rowCount>0) 
			{
				IO.println(eid +" updated ");
			}else {
				IO.println(rowCount +" record Updated \n");
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	private void deleteEmp() 
	{
		RegisterAndLogin obj = new RegisterAndLogin();
		Connection con = obj.getcon();
		try {
			Statement stmt = con.createStatement();
			String eid = IO.readln("Enter Eid to delete employee :");
			int rowCount  =stmt.executeUpdate("DELETE FROM EMPLOYEE eid = '"+eid+"'");
			
			if(rowCount>0) 
			{
				IO.println(eid +" Deleted ");
			}else {
				IO.println(rowCount +" record Deleted \n");
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	private void menu()
	{
		RegisterAndLogin obj = new RegisterAndLogin();
		Connection con = obj.getcon();
		try {
			Statement stmt = con.createStatement();
			int choice = Integer.parseInt(IO.readln("\n Enter you Choice : \n"));
			
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public static void main(String[] args) {

	}

}
