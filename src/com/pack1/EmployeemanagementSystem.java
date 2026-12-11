package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class EmployeemanagementSystem {
	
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
	
	
	public void menu() 
	{	
		EmployeemanagementSystem obj = new EmployeemanagementSystem();
		Connection con = obj.getCon();
		try {
			PreparedStatement insert = con.prepareStatement("INSERT INTO EMPLOYEE VALUES(?,?,?,?,?)");
			PreparedStatement viewAll = con.prepareStatement("SELECT * FROM EMPLOYEE");
			PreparedStatement search = con.prepareStatement("SELECT * FROM EMPLOYEE WHERE eid = ?");
			PreparedStatement update = con.prepareStatement("UPDATE EMPLOYEE SET esal = ? WHERE eid = ?");
			PreparedStatement delete = con.prepareStatement("DELECT FROM EMPLOYEE WHERE eid = ?");
			PreparedStatement findHighestpaid = con.prepareStatement("INSERT INTO EMPLOYEE VALUES(?,?,?,?,?)");
			PreparedStatement findByDept = con.prepareStatement("SELECT * FROM EMPLOYEE WHERE DEPTID = ?");
			
			boolean isTrue = true;
			IO.println("WelCome to Employee Management Portal");
			while(isTrue) 
			{
				IO.println("1. Add Employee\r\n "
						+ "2. View All Employees\r\n"
						+ "3. Search Employee\r\n"
						+ "4. Update Employee\r\n"
						+ "5. Delete Employee\r\n"
						+ "6. Find Highest-Paid Employee\r\n"
						+ "7. Find Employees by Department\r\n"
						+ "8. Exit\r\n"
						);
				
				int choice = Integer.parseInt(IO.readln("Enter your choice : "));
				
				switch(choice) 
				{
				case 1 -> {
					String id = IO.readln("Enter your id : ");
					String Fname = IO.readln("Enter your Fname : ");
					String Lname = IO.readln("Enter your lname : ");
					String sal = IO.readln("Enter your age : ");
					String Address = IO.readln("Enter your address : ");
					
					insert.setString(1, id);
					insert.setString(2, Fname);
					insert.setString(3, Lname);
					insert.setString(4, sal);
					insert.setString(5, Address);
					
					int rowCount = insert.executeUpdate();
					IO.println(rowCount + " inserted \n ");
				}
				case 2 -> {
					ResultSet rs = viewAll.executeQuery();
					while(rs.next()) 
					{
						IO.println(rs.getString(1) +"\t"+ rs.getString(2)+"\t" + rs.getInt(3) +"\t"+ rs.getLong(4));
					}
				}
				case 3 -> {
					ResultSet rs = search.executeQuery();
					while(rs.next()) 
					{
						IO.println(rs.getString(1) +"\t"+ rs.getString(2)+"\t" + rs.getInt(3) +"\t"+ rs.getLong(4));
					}
				}
				case 4 -> {
					String id = IO.readln();
					int salary = Integer.parseInt(IO.readln());
					update.setString(1, id);
					update.setInt(2, salary);
				}
				case 5 -> {}
				case 6 -> {}
				case 7 -> {}
				case 8 -> isTrue= false;
				}
			}
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}	
		
	}
	
	

	public static void main(String[] args) {

	}

}
