package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Fooddelivery {

	static final String driver = "oracle.jdbc.OracleDriver";
    static final String url    = "jdbc:oracle:thin:@localhost:1521:FREE";
    static final String uname  = "YOGRAJ";
    static final String pass   = "123";
    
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
    
    void display() 
    {
    	Connection con = getcon();
    	try {
    		PreparedStatement pstmt = con.prepareStatement("select * from food");
    		ResultSet rs = pstmt.executeQuery();
    		
    		while(rs.next()) 
    		{
    			IO.println(rs.getInt(1)+"\t"+rs.getString(2)+"\t"+rs.getInt(3));
    		}
    		
    		
    	}catch(Exception e)
    	{
    		e.printStackTrace();}
    	}
    
    void order() 
    {
    	Connection con = getcon();
    	int total =0;
    	try {
    		PreparedStatement pstmt = con.prepareStatement("select * from food");
    		ResultSet rs = pstmt.executeQuery();
    		
    		int foodid = Integer.parseInt(IO.readln("Enter food id : "));
    		int quantity = Integer.parseInt(IO.readln("Enter Quantity : "));
    		while(rs.next()) 
    		{	
    			if(rs.getInt(1)== foodid) 
    			{
    				int price = rs.getInt(3);
    				total =(price*quantity);
    			}
    			
    		}
    		int orderid = Integer.parseInt(IO.readln("Enter order id : "));
    		PreparedStatement insert = con.prepareStatement("INSERT INTO orders values(?,?,?,?)");
    		insert.setInt(1, orderid);
    		insert.setInt(2, foodid);
    		insert.setInt(3, quantity);
    		insert.setDouble(4, total);
    		
    		int rc = insert.executeUpdate();
    		
    		if(rc==0)
    			System.err.println("record not inserted");
    		else
    			IO.println("record inserted");
    		
    		
    	}catch(Exception e) {
    		e.printStackTrace();
    	
    }
		
    }
    
   void displayOrder() 
   {
	   Connection con = getcon();
   	try {
   		PreparedStatement pstmt = con.prepareStatement("select * from orders");
   		ResultSet rs = pstmt.executeQuery();
   		
   		while(rs.next()) 
   		{
   			IO.println(rs.getInt(1)+"\t"+rs.getInt(2)+"\t"+rs.getInt(3)+"\t"+rs.getInt(4));
   		}
   		
   		
   	}catch(Exception e) {
   		e.printStackTrace();
   }
   } 
    
    
	
	public static void main(String[] args) 
	{
		Fooddelivery obj = new Fooddelivery();
		obj.display();
		obj.order();
		obj.displayOrder();
	}

}
