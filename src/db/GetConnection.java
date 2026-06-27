package db;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class GetConnection {

	public static Connection getConnection() {

		try {
			Class.forName("com.mysql.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}

		Connection connection = null;

		try {

			connection = DriverManager.getConnection(
					"jdbc:mysql://localhost:3307/student?useSSL=false",
					"root",
					"******"); //// I have hidden my password before uploading this project to github

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return connection;
	}
}