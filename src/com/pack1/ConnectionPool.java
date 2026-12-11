package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Vector;

public class ConnectionPool {

	private String driver,dburl,dbuname ,dbpass;
	
	Vector<Connection> v = new Vector<Connection>();

	public ConnectionPool(String driver, String dburl, String dbuname, String dbpass) 
	{
		this.driver = driver;
		this.dburl = dburl;
		this.dbuname = dbuname;
		this.dbpass = dbpass;
	}
	
	void con_Initialization() 
	{
		while(v.size()<5) 
		{
			try 
			{
				Class.forName(driver);
				Connection con = DriverManager.getConnection(dburl,dbuname,dbpass);
				v.addElement(con);
			}catch(Exception e) 
			{
				e.printStackTrace();
			}
		}
		
		IO.println("size : "+ v.size());
		
		for(Connection con : v) 
		{
			IO.println(con);
		}
		
	}
	
	
	public Connection con_Aquisition() 
	{
		Connection con = null;
		
		con = v.get(0);
		v.remove(0);
		return con;
	}
	
	void con_return(Connection con) 
	{
		v.add(con);
		
		for(Connection c : v) 
		{
			IO.println(c);
		}
		IO.println(v.size());
	}
	
}
