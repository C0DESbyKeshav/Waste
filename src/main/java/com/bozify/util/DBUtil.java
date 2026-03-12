package com.bozify.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {
	// Prerequisites:
	/*
	 -- Create a new database
	CREATE DATABASE bozify;

	-- Use that database
	USE bozify;

	-- Create the users table
	CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,   -- Unique ID for each user
    username VARCHAR(50) NOT NULL,       -- Username of the user
    email VARCHAR(100) NOT NULL UNIQUE,  -- User's email, must be unique
    	password VARCHAR(255) NOT NULL       -- Encrypted password (so use long length)
	);
  */
	
	private static final String URL = "jdbc:mysql://localhost:3306/bozify";
	private static final String USERNAME = "root";
	private static final String PASSWORD = "Mysql@25032006";
	
	static {
		// Yeh static block ek baar hi run hoga, jab DBUtil load hoga tab run hoga.
		try {
			// Load the MySQL JDBC Driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("MySQL JDBC Driver load ho gaya.");
		}
		catch (ClassNotFoundException e){
			e.printStackTrace();
		}
	}

	public static Connection getConnection() throws SQLException{
		System.out.println("Connection build ho raha hai.");
		return DriverManager.getConnection(URL, USERNAME, PASSWORD);
		// Yeh line actual database connection create karta hai.
		// "Connection" is a return type and getConnection is a method.
		// Database connection object return hoga.
	}

}
