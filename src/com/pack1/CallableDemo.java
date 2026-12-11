package com.pack1;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Types;

public class CallableDemo {
	static final String driver ="oracle.jdbc.OracleDriver";
	static final String  url ="jdbc:oracle:thin:@localhost:1521:FREE";
	static final String uname ="YOGRAJ";
	static final String  pass ="123";
	
	public void meth1() 
	{
		try
		{
			Class.forName(driver);
			Connection con = DriverManager.getConnection(url, uname, pass);
			CallableStatement call = con.prepareCall("{call inserEmpData(?,?,?,?,?)}");
			
			String id = IO.readln("Enter id : ");
			String name = IO.readln("Enter name : ");
			String edesg = IO.readln("Enter edesg : ");
			int ebsal = Integer.parseInt(IO.readln("Enter ebsal : "));
			float total = (float) (ebsal+(ebsal*0.35)+(ebsal*0.10));
			
			call.setString(1, id);
			call.setString(2, name);
			call.setString(3, edesg);
			call.setInt(4, ebsal);
			call.setFloat(5, total);
			
			boolean execute = call.execute();
			
			if(!execute) 
			{
				IO.println(" Data Inserted");
			}else 
			{
				IO.println(" Insertion fail");
				
			}
			
			
		}catch(Exception e) 
		{
			e.printStackTrace();	
		}
	}
	
	void meth2() 
	{
		try {
			Class.forName(driver);
			Connection con = DriverManager.getConnection(url, uname, pass);
			CallableStatement call = con.prepareCall("{call reteriveEmpData(?,?,?,?,?)}");
			
			String id = IO.readln("Enter your id : ");
			call.setString(1, id);
			call.registerOutParameter(2, Types.VARCHAR);
			call.registerOutParameter(3, Types.VARCHAR);
			call.registerOutParameter(4, Types.NUMERIC);
			call.registerOutParameter(5, Types.FLOAT);
			call.execute();
			
			IO.println("Retrive data");
			IO.println("id : "+ id + " name : "+call.getString(2)+" desg : "+ call.getString(3)+" bsal : "+ call.getInt(4)+" Tsal: "+call.getFloat(5));
			
			
			
			
		} catch (Exception e) {
			
			e.printStackTrace();
		}
		
	}
	
	void meth3() 
	{
		try {
			Class.forName(driver);
			Connection con = DriverManager.getConnection(url, uname, pass);
			CallableStatement call = con.prepareCall("{  ?= call reteriveTsal(?)}");
			
			String id = IO.readln("Enter your id : ");
			call.setString(1, id);
			call.registerOutParameter(2, Types.FLOAT);
			call.execute();
			
			IO.println("Total sal : "+ call.getString(1));
			
		} catch (Exception e) {
			
			e.printStackTrace();
		}
	}
	public static void main(String[] args) 
	{
		new CallableDemo().meth3();
	}

}
