package modelo.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class ConexionBD  {

	private static Connection conn = null;
	
	static final String sURL = "jdbc:mysql://10.3.11.203:3306/turno?useSSL=false&allowPublicKeyRetrieval=true";
	
	public static Connection conexion() throws SQLException {
		
		try {
			if (null == conn || conn.isClosed())
				conn = DriverManager.getConnection(sURL,"root","cafe#3");	
		} catch (SQLException e) {
			throw e; 
		}
		return conn;
	}

}
