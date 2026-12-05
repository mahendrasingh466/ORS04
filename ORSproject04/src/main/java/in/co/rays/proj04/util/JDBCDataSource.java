package in.co.rays.proj04.util;
//Singleton Design Pattern
//singleton design pattern follow 
//1. Make the class final to prevent inheritance.
//2. Make the constructor private to prevent object creation from outside.
//3. Declare a private static variable of the same class type.
//4. Create a private static getInstance() method
// that returns the single instance of the class.

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ResourceBundle;

import com.mchange.v2.c3p0.ComboPooledDataSource;

public final class JDBCDataSource  {

	private static JDBCDataSource jdbc = null;
	private static ComboPooledDataSource cpds = null;
	private static ResourceBundle rb =
		    ResourceBundle.getBundle("in.co.rays.proj04.bundle.System");	// private constructor prevents object creation from outside the class 
	private JDBCDataSource() {

		cpds = new ComboPooledDataSource();
		try {
			cpds.setDriverClass(rb.getString("driver"));
			cpds.setJdbcUrl(rb.getString("url"));
			cpds.setUser(rb.getString("username"));
			cpds.setPassword(rb.getString("password"));
			cpds.setMaxPoolSize(30);
			cpds.setMinPoolSize(5);
			cpds.setAcquireIncrement(5);
			cpds.setInitialPoolSize(5);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private static JDBCDataSource getInstance() {

		if (jdbc == null) {
			jdbc = new JDBCDataSource();
			return jdbc;
		}
		return null;

	}

	public static Connection getConnection() {

		try {
			return getInstance().cpds.getConnection();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;

	}

	public static void closeConnection(Connection conn) {

		if (conn != null) {
			try {
				conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}

	}

	public static void trnRollBack(Connection conn) {

		if (conn != null) {
			try {
				conn.rollback();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}

	}

}