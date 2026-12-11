package com.nit;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

record Employee(String eid,String fname,String lname,String sal,String address) {}


public class TestEmployeeManagement {
	
	String driver = "oracle.jdbc.OracleDriver";
	String url = "jdbc:oracle:thin:@localhost:1521:FREE";
	String uname = "YOGRAJ";
	String pass = "123";
	
	ArrayList<Employee> emp = new ArrayList<>();
	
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
	
	public void insert(PreparedStatement insert) 
	{
		
		try {
			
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
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public void retrive() 
	{
		IO.println("retriving from ArrayList...\n");
		for(Employee e: emp) 
		{
			IO.println(e);
		}
	}
	
	public void retrivefromDB(PreparedStatement retrive)
	{
		ResultSet rs;
		try {
			rs = retrive.executeQuery();
			
			IO.println("retriving from DB \n");
		
		while(rs.next()) 
		{
			IO.println(rs.getString(1)+"\t"+rs.getString(2)+"\t"+rs.getString(3)+"\t"+rs.getString(4)+"\t"+rs.getString(5));
		}
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
	}
	
	public void update(PreparedStatement update) 
	{
		
		try {
			String id = IO.readln("Enter eid : ");
			String sal = IO.readln("Enter new sal : ");
			
			update.setString(2, id);
			update.setString(1, sal);
			
			int Rc = update.executeUpdate();
			IO.println(Rc +" record updated \n");
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
	}
	
	public void delete(PreparedStatement delete) 
	{
		try {
			String id = IO.readln("Enter eid : ");
			
			delete.setString(1, id);
			
			int Rc = delete.executeUpdate();
			IO.println(Rc +" record deleted \n");
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		
	}
	
	
	
	public void menu() 
	{
		IO.println("   Welcome to Employee Management  \n");
		TestEmployeeManagement obj = new TestEmployeeManagement();
		Connection con = obj.getCon();
		try {
			
			PreparedStatement retrive = con.prepareStatement("Select * from Employee ");
			PreparedStatement insert = con.prepareStatement("insert into employee values (?,?,?,?,?)");
			PreparedStatement update = con.prepareStatement("update Employee set esal=? where eid=?");
			PreparedStatement delete = con.prepareStatement("Delele from employee where eid = ?");
			
			ResultSet rs = retrive.executeQuery();
			
			while(rs.next()) 
			{
				emp.add(new Employee(rs.getString(1),rs.getString(2),rs.getString(3),rs.getString(4),rs.getString(5)));
			}
			
			boolean isTrue = true;
			while(isTrue) 
			{	
				IO.println("\n 1. Insert employee.\r\n"
						+ " 2. Retrieve all employees from the database.\r\n"
					//	+ "3. Store retrieved employees in an ArrayList.\r\n"
						+ " 3. Display employees from the collection.\r\n"
						+ " 4. Update employee salary.\r\n"
						+ " 5. Delete employee."+" \n 6. Exit \n"
						);
				
				int choice = Integer.parseInt(IO.readln(" Enter your choice : "));
				switch(choice) 
				{
				case 1 -> insert(insert);
				case 2 -> retrivefromDB(retrive);
				case 3 -> retrive(); 
				case 4 -> update(update);
				case 5 -> delete(delete);
				case 6 -> isTrue = false;
				}
			}
			
			IO.println("Thank you ..!");
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		
	}
	
	
	
	

	public static void main(String[] args) {
		TestEmployeeManagement obj = new TestEmployeeManagement();
		obj.menu();
	}

}
