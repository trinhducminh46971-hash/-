package cn.edu.xaut.util;

import java.sql.*;


public class DBUtil {
	private static Connection conn;
	public static Connection getConnection() {
		//杩炴帴鏁版嵁搴�
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			String url = "jdbc:mysql://host.docker.internal:3306/xsgl?serverTimezone=Asia/Shanghai&useUnicode=true&characterEncoding=UTF-8&useSSL=false";
			String un = "root";
			String pw = "153821";
			conn = DriverManager.getConnection(url,un,pw);
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return conn;
	}
	
	public static void close() {
		try {
			if (conn != null)
				conn.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}

