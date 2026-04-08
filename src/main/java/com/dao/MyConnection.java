package com.dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class MyConnection 
{
	static String drivers="oracle.jdbc.driver.OracleDriver";
	static String url="jdbc:oracle:thin:@localhost:1521:xe";
	static String user="system";
	static String pass="system";
	static Connection con;
	public static Connection getConnection()
	{
		try {
			Class.forName(drivers);
			con = DriverManager.getConnection(url, user, pass);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return con;
		
	}

}

