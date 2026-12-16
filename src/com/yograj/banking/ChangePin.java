package com.yograj.banking;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class ChangePin 
{
	String getPassSql =" SELECT password FROM ACCOUNTS where customer_id = ?";
	String updatePassSql = " UPDATE ACCOUNTS SET password =? where customer_id = ?";
	Scanner sc = new Scanner(System.in);
	
	void changePin(Connection con,String id) 
	{
		try
		{
			PreparedStatement getPin = con.prepareStatement(getPassSql);
			getPin.setString(1, id);
			ResultSet rs = getPin.executeQuery();
			
			System.out.println(" === CHANGE PASSWORD ====");
			
			if(rs.next()) 
			{
				String oldPass = rs.getString(1);
				boolean isTrue = true;
				
				while(isTrue) 
				{	
					System.out.print("Enter Old Password : ");
					String verifyOldPass = String.valueOf(sc.nextLine().trim().hashCode());
					
					if(oldPass.equals(verifyOldPass)) 
					{
						System.out.print("Enter New Password : ");
						String newPass = String.valueOf(sc.nextLine().trim().hashCode());
						
						PreparedStatement setnewPass = con.prepareStatement(updatePassSql);
						setnewPass.setString(1, newPass);
						setnewPass.setString(2, id);
						int rc = setnewPass.executeUpdate();
						
						if(rc>0) 
						{
							System.out.println("Password Updated Successfully!");
							isTrue = false;
						}else 
						{
							System.err.println("Password NOT updated Something wrong"); 
							System.out.println(" Do You want To Continue [Y/N]: ");
							char isContinue = sc.nextLine().toLowerCase().charAt(0);
							
							if(isContinue =='n') 
							{
								isTrue = false;
							}
						}
							
					}else 
					{
						System.err.println(" Invalid Password");
					}
					
				}	
				
			}else 
			{
				System.err.println("Invalid User");
			}
			
		}catch(Exception e) 
		{
			e.printStackTrace();
		}
	}
	
}
