package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Savepoint;

public class MovieBooking 
{
	static final String driver = "oracle.jdbc.OracleDriver";
    static final String url    = "jdbc:oracle:thin:@localhost:1521:FREE";
    static final String uname  = "YOGRAJ";
    static final String pass   = "123";
    
    String seatAvailability = " select available_seats , movie_id from Movieseatavailability where movie_name=?";
    String updatemovieSeat 	= " UPDATE MovieSeatavailability set available_seats= ? where movie_name = ? ";
    String updateBookingStatus = "UPDATE MovieBookingDetails SET status = ? WHERE booking_id = ?";  //NEW
    String updatePending 	= " UPDATE MovieSeatavailability set status= ? where movie_name = ? ";
    String insertbookingDetails = "INSERT INTO MovieBookingDetails VALUES (?,?,?,?,?)";
    String cancelTicket 	= " UPDATE MovieBookingDetails SET STATUS = ? WHERE booking_id =?";
    String checkpayment 	= " SELECT PAYMENT_STATUS FROM CUSTOMERPAYMENT WHERE customer_id = ?";
    String delete 			= " delete from MovieBookingDetails where booking_id = ?";
    
    public static Connection getCon() throws Exception 
    {
        Class.forName(driver);
        Connection con = DriverManager.getConnection(url, uname, pass);
        System.out.println("Connection created");
        return con;
    }
    
    
    //MovieBooking obj = new MovieBooking();
    
    public void  checkAvailability(String movieName) 
    {
    	try(Connection con = MovieBooking.getCon())
    	{
            con.setAutoCommit(false);

            Savepoint sp = con.setSavepoint();
            
    		PreparedStatement pstmt = con.prepareStatement(seatAvailability);
//    		String movie = IO.readln("Enter movie name : ");
    		pstmt.setString(1, movieName);
    		ResultSet rs = pstmt.executeQuery();
    		
    		if(rs.next())
    		{
    			IO.println(movieName + " isAvailable with movieID: "+ rs.getString(2));
    			IO.println("Available seats for above movie : "+ rs.getInt(1));
    		}else 
    		{
    			IO.println("Movie not found ");
    		}
    	}
    	catch(Exception e)
    	{
    		e.printStackTrace();
    	}
    }
    
    
    void bookTicket (String movieName,String customerId,int seatNumber, int avl) 
    {
   	
    	try(Connection con = MovieBooking.getCon())
    	{
    		con.setAutoCommit(false);

            Savepoint sp = con.setSavepoint();
            
            PreparedStatement pstmt3 = con.prepareStatement(updatemovieSeat);
            PreparedStatement checkPstatus = con.prepareStatement(checkpayment);
            
            checkPstatus.setString(1,customerId);
            ResultSet rs = checkPstatus.executeQuery();
            
            String st = "";
            String movieId = "";
            if(rs.next()) 
            {
            	st = rs.getString(1);
            	movieId = rs.getString(2);
            	
            	String booking_id = IO.readln("Enter new booking id : ");
            	PreparedStatement pstmt2 = con.prepareStatement(insertbookingDetails);
                pstmt2.setString(1, booking_id);
                pstmt2.setString(2, movieId);
                pstmt2.setString(3, customerId);
                pstmt2.setInt(4, seatNumber);
                pstmt2.setString(5, "pending");
                int rc = pstmt2.executeUpdate();
                
                if(rc>0)
                	IO.println("record inserted");
                
                pstmt3.setLong(1, avl - 1);
                pstmt3.setString(2, movieId);
                int rc2 = pstmt3.executeUpdate();
                IO.print(rc2 + "record updates ");
                
                PreparedStatement upPending = con.prepareStatement(updatePending);
            	
            	if(st.equalsIgnoreCase("success")) 
            	{
            		upPending.setString(1, movieId);
            		upPending.setString(2, "Conformed");
            		upPending.executeUpdate();
                    con.commit();
                     
            	}else 
            	{
            		con.rollback();
            	}
            	
            }else
            {
            	IO.println(customerId + " is not availabe ");
            }
            
    	} catch(Exception e) 
    	{
    		e.printStackTrace();
    	}
    	
    	
    }
    
    void cancelTicket(String bookingId, int avl) 
    {
    	try(Connection con = MovieBooking.getCon())
    	{
    		con.setAutoCommit(false);
    		Savepoint sp = con.setSavepoint();
    		
    		String movieName = IO.readln("Enter movie name to cancel : ");
    		
    		PreparedStatement cancel = con.prepareStatement(cancelTicket);
    		PreparedStatement updateseat = con.prepareStatement(updatemovieSeat);
    		
    		cancel.setString(1, "Cancelled");
    		cancel.setString(2, bookingId);
    		cancel.executeUpdate();
 
    		
    		updateseat.setInt(1, avl - 1);					//curent getseat
    		updateseat.setString(2, movieName);
    		int rc = updateseat.executeUpdate();
    		IO.println(rc +" updated ");
    		
    		
    		
    		
    	}catch(Exception e) 
    	{
    		e.printStackTrace();
    	}
    }
    
    
	public static void main(String[] args) 
	{
		MovieBooking mb = new MovieBooking();
		
		String movieName = "";
		String customer_Id ="";
		int seatNumber = 0;
		int avl = 0;
		
		IO.println(" WELCOME TO AAA CINEMA ");
		while(true) 
		{	
		
		IO.println("\n 1. CHECK SEAT AVALILABILITY \n 2. book ticket \n 3. cancel ticket \n 4. exit \n");
		int choice = Integer.parseInt(IO.readln(" Enter your chioce : "));
		
		switch(choice) 
		{
		case 1 -> {
			movieName = IO.readln("search movie name : ").trim();			
			mb.checkAvailability(movieName);
		}
		case 2 -> {			
			customer_Id = IO.readln("Enter new customer id : ").trim();
			seatNumber = Integer.parseInt(IO.readln("Enter new seat number  name : ").trim());
			mb.bookTicket(movieName, customer_Id, seatNumber,avl);
		}
		case 3 -> {
			String booking_id = IO.readln("Enter your booking id to cancel : ");
			mb.cancelTicket(booking_id,avl);
			
		}
		case 4 -> {
			System.exit(0);
		}
		default -> IO.println(" invalid choice ");
		}
		
		}
	}

}
