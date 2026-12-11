package com.pack1;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.sql.Blob;
import java.sql.Clob;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class BLOBDemo {
	
	static final String driver = "oracle.jdbc.OracleDriver";
    static final String url    = "jdbc:oracle:thin:@localhost:1521:FREE";
    static final String uname  = "YOGRAJ";
    static final String pass   = "123";
    
    String insert = "INSERT INTO mydata VALUES(?,?)";
    String retriave = "SELECT PIC_DATA FROM mydata where id=?";
    
    String clobInsert = "INSERT INTO mydata2 VALUES(?,?)";
    String clobRetrive = "SELECT FILE_DATA FROM mydata2 where id =?";

	public static Connection getCon() throws Exception 
    {
        Class.forName(driver);
        Connection con = DriverManager.getConnection(url, uname, pass);
        System.out.println("Connection created");
        return con;
    }
	
	void meth1() 
	{
		try{
			Connection con = BLOBDemo.getCon();
			PreparedStatement pstmt = con.prepareStatement(insert);
			pstmt.setString(1, "101");
			FileInputStream fis = new FileInputStream("D:\\yogra\\Signal360\\Shivshambhu Electrical and Plumbing Services.png");
			pstmt.setBlob(2, fis);
			int rc = pstmt.executeUpdate();
			if(rc==0)
				throw new RuntimeException("pic not inserted");
			else
				IO.println("Pic inserted");
		}catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	void meth2() 
	{
		try {
			Connection con = BLOBDemo.getCon();
			PreparedStatement pstmt2 = con.prepareStatement(retriave);
			pstmt2.setString(1, "101");
			ResultSet rs = pstmt2.executeQuery();
			
			FileOutputStream fos = new FileOutputStream("D:\\yogra\\Signal360\\Shivshambhu.png");
			if(rs.next()) 
			{
				Blob b =rs.getBlob(1);
				byte arr[]= b.getBytes(1, (int)b.length());
				fos.write(arr);
				IO.println(arr);
				IO.println("retrived");
			}
			fos.close();			
		}catch(Exception e) 
		{
			e.printStackTrace();
		}
	}
	
	void fileInsertdata() 
	{
		try{
			Connection con = BLOBDemo.getCon();
			PreparedStatement pstmt = con.prepareStatement(clobInsert);
			pstmt.setString(1, "101");			
			String path = "D:\\yogra\\Signal360\\demo.txt.txt";
			
			//BufferReader br = new BufferReader(data);
			FileReader fr = new FileReader(path);
			pstmt.setClob(2, fr);
			
			int rc = pstmt.executeUpdate(); 
			
			if(rc>0)
				IO.println("file inserted");
			else
				throw new RuntimeException("file not inserted ");
			
			fr.close();
			pstmt.close();
			con.close();
			
			
			
		}catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	void fileRetriavedata() 
	{
		try {
			PreparedStatement pstmt = BLOBDemo.getCon().prepareStatement(clobRetrive);
			pstmt.setString(1, "101");
			ResultSet rc = pstmt.executeQuery();
			
			if(rc.next())
			{
				Clob clob = rc.getClob(1);
				FileWriter fw = new FileWriter("D:\\yogra\\Signal360\\demo2.txt.txt",true);
				clob.getCharacterStream().transferTo(fw);
				fw.close();
				IO.println(" file retriaved");
			}
		} catch (Exception e) {
			
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		BLOBDemo bloBdemo = new BLOBDemo();
		bloBdemo.fileRetriavedata();

	}

}
