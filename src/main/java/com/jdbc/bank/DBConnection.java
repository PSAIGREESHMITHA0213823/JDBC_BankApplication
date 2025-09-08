package com.jdbc.bank;


	import java.sql.Connection;
	import java.sql.DriverManager;
	import java.sql.SQLException;

	public class DBConnection {
		static String url="jdbc:mysql://localhost:3306/jdbc_servlet";
		static String user="root";
		static String password="Psr123@#$";
		
		public static Connection getConnection() throws SQLException
		{
			return DriverManager.getConnection(url,user,password);
		}

	}




