package com.pack1;

import java.sql.Connection;

public class poolingELC {

	String driver = "oracle.jdbc.OracleDriver";
	String url = "jdbc:oracle:thin:@localhost:1521:FREE";
	String uname = "YOGRAJ";
	String pass = "123";
	
	void meth1() 
	{
		IO.println("initialization");
		ConnectionPool cp = new ConnectionPool(driver, url, uname, pass);
		cp.con_Initialization();
		cp.con_Initialization();
		cp.con_Initialization();
	
		
		Connection con1 = cp.con_Aquisition();
		Connection con2 = cp.con_Aquisition();
		Connection con3 = cp.con_Aquisition();
		
		cp.con_return(con1);
		cp.con_return(con2);
		cp.con_return(con3);
	}
	
	public static void main(String[] args) {
		
		new poolingELC().meth1();
	}

}
