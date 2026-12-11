package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import javax.sql.rowset.CachedRowSet;
import javax.sql.rowset.JdbcRowSet;
import javax.sql.rowset.RowSetFactory;
import javax.sql.rowset.RowSetProvider;

public class RowSetDEmo {
	
	String url = "jdbc:oracle:thin:@localhost:1521:FREE";
	String uname = "YOGRAJ";
	String pass = "123";
	
	void meth1() 
	{
		try 
		{
			RowSetFactory rsf = RowSetProvider.newFactory();
			JdbcRowSet jrs = rsf.createJdbcRowSet();
			
			jrs.setUrl(url);
			jrs.setUsername(uname);
			jrs.setPassword(pass);
			jrs.setCommand("SELECT * FROM EMPLOYEE");
			jrs.execute();
			
			jrs.afterLast();
			
			while(jrs.previous()) 
			{
				System.out.println(jrs.getString(1)+"\t"+ jrs.getString(2)+"\t"+ jrs.getString(4));
			}
			meth2();
			
		}catch(Exception e) 
		{
			e.printStackTrace();
		}
	}
	
	
	void meth2() 
	{
		try {
			RowSetFactory rsf = RowSetProvider.newFactory();
			CachedRowSet crs= rsf.createCachedRowSet();
			crs.setUrl(url);
			crs.setUsername(uname);
			crs.setPassword(pass);
			crs.setCommand("Select eid, esal from employee");
			crs.execute();
			
					
			String id = IO.readln("Enter id : ");
			String sal =  IO.readln("Enter new sal : ");
			
			crs.beforeFirst();
			while(crs.next()) 
			{
				
				if(crs.getString(1).equals(id)) 
				{					
					crs.updateString("esal", sal);
					crs.updateString("eid", id);
					crs.updateRow();
//					Connection con = DriverManager.getConnection(url, uname, pass);
//		            con.setAutoCommit(false);
//					crs.acceptChanges();
					IO.println("Updated ");
					
					
					System.out.println(crs.getString(1)+"\t new sal "+ crs.getString(2));
					break;
				}
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public static void main(String[] args) 
	{
		RowSetDEmo obj =	new RowSetDEmo();
		obj.meth1();
	}

}
