package com.nit;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.Blob;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class EmployeeProfile 
{
	static final String driver ="oracle.jdbc.OracleDriver";
	static final String url ="jdbc:oracle:thin:@localhost:1521:FREE";
	static final String uname = "YOGRAJ";
	static final String pass = "123";
	
	public  Connection getcon() 
	{	Connection con = null;
		try {
			Class.forName(driver);
			con = DriverManager.getConnection(url, uname, pass);
			
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		return con;
	}
	
	void insert() 
	{
		Connection con = getcon();
		try {
			PreparedStatement pstmt = con.prepareStatement("Insert into employeeprofile values(?,?,?)");
			pstmt.setString(1, IO.readln("Enter id : "));
			pstmt.setString(2, IO.readln("Enter name : "));
			FileInputStream fis = new FileInputStream(IO.readln("Enter image path : "));
			pstmt.setBlob(3, fis);
			int rc = pstmt.executeUpdate();
			if(rc==0)
				throw new RuntimeException("Image not Inserted");
			else
				IO.println("Image inserted Successfully");
			
			fis.close();
			
		} catch (SQLException | IOException e) {
			e.printStackTrace();
		}
	}
	
	void update() 
	{
		try 
		{
			Connection con = getcon();
			PreparedStatement pstmt = con.prepareStatement("Update employeeProfile set profilePhoto = ? where employeeId =?");
			pstmt.setString(1, IO.readln("Enter empid : "));
			FileInputStream fis = new FileInputStream("Enter new Image path : ");
			pstmt.setBlob(2, fis);
			int rc = pstmt.executeUpdate();
			if(rc==0)
				throw new RuntimeException("Image Updation fails ");
			else
				IO.println("Image updated Successfully");
			
			fis.close();
			
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	void retrieve() 
	{
		Connection con = getcon();
		PreparedStatement pstmt;
		try {
			pstmt = con.prepareStatement("Select profilePhoto employeeProfile where employeeId =?");
			pstmt.setString(1, IO.readln("Enter empid : "));
			ResultSet rs = pstmt.executeQuery();
			
			if(rs.next())
			{
				FileOutputStream fos = new FileOutputStream(IO.readln("Enter image path to store : "));
				Blob blob = rs.getBlob(1);
				byte[] bytes = blob.getBytes(1, (int)blob.length());
				fos.write(bytes);
				fos.close();
				IO.println("profile photo retrived");
			}else {
				IO.println("profile photo not found");
			}
			
		} catch (SQLException | IOException e) 
		{
			e.printStackTrace();
		}
	}
	
	void delete() 
	{
		
	}
	
	
	public static void main(String[] args) 
	{

		IO.println("\n WELCOME TO EMPLOYEE PROFILE \n");
		IO.println("\n 1. insert emp data \n 2. update data \n 3. delete \n 4. retrieve \n 5. exit");
		
		EmployeeProfile emp = new EmployeeProfile();
		
			while(true) 
			{
				int choice = Integer.parseInt(IO.readln("Enter your choice : "));
				switch(choice) 
				{
				case 1-> emp.insert();
				case 2-> emp.update();
				case 3-> emp.delete();
				case 4-> emp.retrieve();
				default -> IO.println(" invalid choice ");
				}
			}
		
	}

}
