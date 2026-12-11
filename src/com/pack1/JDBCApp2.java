package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

record Employee(String id,String name,Integer sal) {}

public class JDBCApp2 {
	
	
	public void connect() 
	{
		try{
			
			String driver ="oracle.jdbc.OracleDriver";
			String url ="jdbc:oracle:thin:@localhost:1521:FREE";
			String uname ="YOGRAJ";
			String pass ="123";
			
			Class.forName(driver);
			IO.println("Creating connetion ....");
			Connection con = DriverManager.getConnection(url,uname,pass);
			Statement stmt = con.createStatement();
			IO.println("connected successfully");
			ResultSet rs = stmt.executeQuery("Select * from employee");
			
			ArrayList<Employee> emp = new ArrayList<>();
			
			
			while(rs.next())
			{	
				emp.add(new Employee(rs.getString(1),rs.getString(2),rs.getInt(4)));
				//IO.println(rs.getString(1)+"  "+ rs.getString(2) +"     "+ rs.getString(3)+"     "+rs.getString(4)+"     "+ rs.getString(5));
			}
			
			emp.forEach(IO::println);
			
			
			String name = IO.readln("Enter name : ");
			
			boolean found = false;
			
			for(Employee e : emp) 
			{
				if(e.name().equals(name)) {
					found = true;
					IO.println("found");
					break;
				}
			}
			
			if(!found){
				IO.println("not found");
			}
			
			
			
//			emp.sort((s1,s2) -> s1.sal().compareTo(s2.sal()));
//			emp.forEach(IO::println);
//			
//			IO.println(" reverse ---------------------");
//			
//			emp.sort((s1,s2) -> s2.sal().compareTo(s1.sal()));
//			emp.forEach(IO::println);
			
			con.close();
			
			
		}
		catch(Exception e) 
		{
			e.printStackTrace();
		}
	}
	
		

	public static void main(String[] args) {
	
		JDBCApp2 obj = new JDBCApp2();
		obj.connect();
	}

}
