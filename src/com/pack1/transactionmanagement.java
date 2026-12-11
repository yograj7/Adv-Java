
package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Savepoint;

public class transactionmanagement {

    

    static final String driver = "oracle.jdbc.OracleDriver";
    static final String url = "jdbc:oracle:thin:@localhost:1521:FREE";
    static final String uname = "YOGRAJ";
    static final String pass = "123";

    
    String sql = "UPDATE TRAINSEATAVAILABILITY SET AVAILABLE_SEATS = AVAILABLE_SEATS - 1 "
            + "WHERE TRAIN_ID = ? AND JOURNEY_DATE = ? AND CLASS = ? AND AVAILABLE_SEATS > 0";
    
    String sql2 = "INSERT INTO BOOKINGDETAILS VALUES(?,?,?,?,?)";
    String sql3 = "SELECT PAYMENT_STATUS FROM CUSTOMERPAYMENT WHERE CUSTOMER_ID = ?";
    String sql4 = "SELECT STATUS FROM BOOKINGDETAILS WHERE BOOKING_ID = ?";
    String sql5 = "UPDATE BOOKINGDETAILS SET STATUS = ? WHERE BOOKING_ID = ?";


    public static Connection getCon() throws Exception 
    {
        Class.forName(driver);
        Connection con = DriverManager.getConnection(url, uname, pass);
        System.out.println("Connection created");
        return con;
    }


    void bookTicket() {

        try (Connection con = transactionmanagement.getCon()) {

            System.out.println("Auto commit on : " + con.getAutoCommit());
            con.setAutoCommit(false);
            System.out.println("Auto commit on : " + con.getAutoCommit());

            Savepoint sp = con.setSavepoint();

            try {

                PreparedStatement pstmt = con.prepareStatement(sql);
                pstmt.setString(1, "12345");
                pstmt.setString(2, "24-10-10");
                pstmt.setString(3, "SLEEPER");

                int rowc = pstmt.executeUpdate();
                pstmt.close();
                if (rowc == 0) {

                    throw new SQLException("Seat not available!");

                }

                System.out.println("Seat locked successfully");

                IO.println("Insert booking record");
                PreparedStatement statement = con.prepareStatement(sql2);

                statement.setString(1, "B101");
                statement.setString(2, "12345");
                statement.setString(3, "C123");
                statement.setInt(4, 15);
                statement.setString(5, "PENDING");

                int rc = statement.executeUpdate();

                statement.close();

                if (rc == 0) {
                    throw new SQLException("Booking failed!");
                }

                System.out.println("Booking inserted successfully"); 
                System.out.println("Checking payment data....");
                String status = "FAILED";

                PreparedStatement statement3 = con.prepareStatement(sql3);

                statement3.setString(1, "C123");

                ResultSet rs1 = statement3.executeQuery();

                if (rs1.next()) {

                    status = rs1.getString(1);

                }

                rs1.close();
                statement3.close();

                
                if (status != null && status.trim().equalsIgnoreCase("SUCCESS")) {

                    PreparedStatement statement5 = con.prepareStatement(sql5);

                    statement5.setString(1, "CONFIRMED");
                    statement5.setString(2, "B101");

                    int updateCount = statement5.executeUpdate();

                    statement5.close();

                    if (updateCount == 0) {

                        throw new SQLException("Booking status update failed!");

                    }

                    System.out.println("Payment successful");
                    System.out.println("Booking confirmed");

                    con.commit();

                    IO.println("Verify booking status");
                    PreparedStatement statement4 = con.prepareStatement(sql4);
                    statement4.setString(1, "B101");
                    ResultSet rs2 = statement4.executeQuery();

                    if (rs2.next()) {

                        System.out.println( "Final Booking Status : " + rs2.getString(1));
                    }

                    rs2.close();
                    statement4.close();

                } else {

                    System.out.println("Payment failed or pending");
                   
                    con.rollback(sp);
                    con.commit();


                }

            } catch (SQLException e) {

                con.rollback();
                System.out.println("Transaction rolled back due to exception");
                throw e;

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

    }



    public static void main(String[] args) {

        new transactionmanagement().bookTicket();

    }

}
