package com.food.food_order_management.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
	private static final String URL = "jdbc://mysql://localhost:3036/fooddb";
	private static final String USER = "root";
	private static final String PASSWORD = "rps@12345";

	public static Connection getConnection() throws Exception {
//		try {
//			Class.forName("com.mwsql.cj.jdbc.Driver");
//			return DriverManager.getConnection(URL, USER, PASSWORD);
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		return null;
		Class.forName("com.mysql.cj.jdbc.Driver");
		return DriverManager.getConnection(URL, USER, PASSWORD);
	}
}
