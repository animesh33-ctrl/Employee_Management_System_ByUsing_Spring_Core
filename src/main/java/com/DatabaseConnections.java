package com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

@Component
@ComponentScan(basePackages = "com")
@PropertySource("com/application.properties")
public class DatabaseConnections {
	
	@Value("${mysqlUrl}")
	private String url;
	@Value("${mysqlUsername}")
	private String user;
	@Value("${mysqlPassword}")
	private String password;
	@Value("${mysqlDriverClass}")
	private String driverClassName;
	
	@Override
	public String toString() {
		return "DatabaseConnections [url=" + url + ", user=" + user + ", password=" + password + ", driverClassName="
				+ driverClassName + "]";
	}

	public Connection mysqlDbConnection() {
		try {
			Class.forName(driverClassName);
			return DriverManager.getConnection(url,user,password);
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}
	
	public void closeConnection(Connection connection) {
		try {
			connection.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
}	
