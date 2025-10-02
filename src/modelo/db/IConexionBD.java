package modelo.db;

import java.sql.Connection;
import java.sql.SQLException;

public interface IConexionBD {

		
	public abstract Connection conexion() throws SQLException;
	
}
