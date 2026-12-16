package com.yograj.banking;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class MiniStatement 
{
	void miniStatement(Connection con,String id) 
	{
		try
		{
			PreparedStatement ms = con.prepareStatement( "SELECT * FROM TRANSACTIONS WHERE Customer_id = ? ORDER BY transaction_date DESC FETCH FIRST 10 ROWS ONLY");
			ms.setString(1, id);
			ResultSet rs = ms.executeQuery();
			boolean found = false;
			while(rs.next()) 
			{	found= true;
				//System.out.println("\n Transaction_id"+"\t Date"+"\t Customer_id"+"\t Type"+"\t Amount"+"\t Status");
				System.out.println(" "+rs.getString(1)+"\t"+rs.getString(2)+"\t"+rs.getString(3)+"\t"+rs.getString(4)+"\t"+rs.getString(5)+"\t"+rs.getString(6));
			}
			
			if(!found)
				System.err.println("No Transaction found");
			
		}catch(Exception e) 
		{
			e.printStackTrace();
		}
	}
}
