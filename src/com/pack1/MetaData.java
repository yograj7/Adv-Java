package com.pack1;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ParameterMetaData;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;

import javax.sql.rowset.CachedRowSet;
import javax.sql.rowset.RowSetProvider;

public class MetaData {
	static final String driver = "oracle.jdbc.OracleDriver";
    static final String url    = "jdbc:oracle:thin:@localhost:1521:FREE";
    static final String uname  = "YOGRAJ";
    static final String pass   = "123";
    
    public static Connection getCon() throws Exception 
    {
        Class.forName(driver);
        Connection con = DriverManager.getConnection(url, uname, pass);
        System.out.println("Connection created");
        return con;
    }
    
    void meth1() 
    {
    	try (Connection con = MetaData.getCon()){
			
			PreparedStatement statement = con.prepareStatement("SELECT EFNAME,ELNAME FROM EMPLOYEE WHERE EID=?");
			statement.setString(1, "101");
			ResultSet rs = statement.executeQuery();
			
			while(rs.next()) {
				IO.println(rs.getString(1) +"\t"+ rs.getString(2));
			}

			
			IO.println("\n ....... DatabaseMetadata .........");
			
			DatabaseMetaData dmd = con.getMetaData();
			IO.println(dmd.getDatabaseProductName());
			IO.println(dmd.getDatabaseProductVersion());
			IO.println(dmd.getDriverName());
			IO.println(dmd.supportsStoredProcedures());
			
			IO.println("\n ....... ParameterMetaData .........");
			ParameterMetaData pmd = statement.getParameterMetaData();
			IO.println(pmd.getParameterCount());
			IO.println(pmd.getParameterTypeName(1));   
			IO.println(pmd.getParameterMode(1));
			IO.println(pmd.isNullable(1));
			
			IO.println("\n.......... ResultSetMetadata .............");
			
			 ResultSetMetaData rsmd = rs.getMetaData();
			 IO.println(rsmd.getColumnCount());
			 IO.println(rsmd.getColumnName(1));
			 IO.println(rsmd.getColumnDisplaySize(1));
			 IO.println(rsmd.isAutoIncrement(1));
			
			 IO.println("\n.......... RowSetMetadata .............");
			
			try(CachedRowSet crs= RowSetProvider.newFactory().createCachedRowSet())
			{
				
				crs.populate(rs);
				ResultSetMetaData rsmdt = crs.getMetaData();
				IO.println(rsmdt.getColumnCount());
				IO.println(rsmdt.getColumnName(1));
				IO.println(rsmdt.getColumnType(1));
				
				
			}
			catch(Exception e) 
			{
				e.printStackTrace();
			}	
			
		} catch (Exception e) {
			e.printStackTrace();
		}
    }

	public static void main(String[] args) {
		new MetaData().meth1();

	}

}
