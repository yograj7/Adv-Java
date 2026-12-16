package com.yograj.banking;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database 
{
	static final String driver = "oracle.jdbc.OracleDriver";
    static final String url    = "jdbc:oracle:thin:@localhost:1521:FREE";
    static final String uname  = "YOGRAJ";
    static final String pass   = "123";
    
    public  Connection getCon() 
	{	Connection con = null;
		try {
			Class.forName(driver);
			con = DriverManager.getConnection(url, uname, pass);
			
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		return con;
	}
}
