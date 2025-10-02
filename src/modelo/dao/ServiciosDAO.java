package modelo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import modelo.vo.ServiciosVO;

public class ServiciosDAO {


	private static ServiciosDAO thisObj;
	
	private static final StringBuffer getQueryBasic = new StringBuffer().append("select ")
			.append(ServiciosVO.C_ID).append(", ")
			.append(ServiciosVO.C_SERV_NOMBRE).append(", ")
			.append(ServiciosVO.C_SERV_DESCRIPCIONCORTA).append(", ")
			.append(ServiciosVO.C_SERV_LETRA)
			.append(" from SERV_SERVICIOS ");
	
	private static final StringBuffer getLastCount = new StringBuffer().append("select ")
			.append(ServiciosVO.C_SERV_CONTADOR).append(" from SERV_SERVICIOS ");
	
	private static final StringBuffer insertQueryBasic = new StringBuffer("insert into SERV_SERVICIOS ");
	private static final StringBuffer updateQueryBasic = new StringBuffer("update SERV_SERVICIOS ");
	
	private ServiciosDAO() {
		
	}
	
	public static synchronized ServiciosDAO getInstance() {
		if (thisObj == null )
			thisObj = new ServiciosDAO();
		return thisObj;
	}
	/**
	 * Nos devuelve el ultimo numero asignado para el servicio
	 * @param id  Codigo del servicio
	 * @param conn Conexion a la BD tipo Connection
	 * @return el ultimo numero asignado
	 * @throws SQLException
	 */
	public String getLastServ (String id, Connection conn) throws SQLException {
		String retVal = null;
		try {
			
			String sql = getLastCount.toString()+" where " + ServiciosVO.C_ID + " = ? ";
			PreparedStatement stmt = conn.prepareStatement(sql);					
			stmt.setString(1, id);
			ResultSet rs = stmt.executeQuery();
			
			if (rs.next())
				retVal=rs.getString(ServiciosVO.C_SERV_CONTADOR);
			stmt.close();
			rs.close();
		
		} catch (SQLException sqle) {
			conn.rollback();
			throw sqle;
			//System.out.println("Error en la ejecuci�n: " + sqle.getErrorCode()+" " + sqle.getMessage());
			//sqle.printStackTrace();
		}
		return retVal;	
	}
	
	public void asignarNumero(String id, String serv_contador,  Connection conn) throws SQLException {
		
		try {
			String sql = updateQueryBasic.toString() + " set " + ServiciosVO.C_SERV_CONTADOR + " = ? where " +ServiciosVO.C_ID + " = ? ";
			PreparedStatement stmt = conn.prepareStatement(sql);
			stmt.setString(1, serv_contador);
			stmt.setString(2, id);
			stmt.executeUpdate();
			stmt.close();
		} catch (SQLException sqle) {
			conn.rollback();
			throw sqle;
		}
	}
	public List <ServiciosVO> getServicios(Connection conn) throws SQLException {
		List <ServiciosVO> retVal = new ArrayList<ServiciosVO>();
		try {
			PreparedStatement stmt = conn.prepareStatement(getQueryBasic.toString());
			ResultSet rs = stmt.executeQuery();
			while (rs.next())
				retVal.add(popServiciosVO(rs));
			rs.close();
			stmt.close();
		} catch ( SQLException sqle){
			conn.rollback();
			throw sqle;
		}
		return retVal;
		
	}
	public ServiciosVO getServicio(String id,Connection conn) throws SQLException  {
		ServiciosVO retVal=null;
		String sql = getQueryBasic.toString()+" where "+ServiciosVO.C_ID+" = ? ";
		try {
			PreparedStatement stmt= conn.prepareStatement(sql);
			stmt.setString(1, id);
			ResultSet rs = stmt.executeQuery();
			if (rs.next())
				retVal=popServiciosVO(rs);
			rs.close();
			stmt.close();
		}catch (SQLException sqle){
			conn.rollback();
			throw sqle;
		}
		return retVal;
	}
	
	private static ServiciosVO popServiciosVO (ResultSet registro) throws SQLException {
		ServiciosVO obj = new ServiciosVO();
		obj.setId(registro.getString(ServiciosVO.C_ID));
		obj.setServ_nombre(registro.getString(ServiciosVO.C_SERV_NOMBRE));
		obj.setServ_descripcioncorta(registro.getString(ServiciosVO.C_SERV_DESCRIPCIONCORTA));
		obj.setServ_letra(registro.getString(ServiciosVO.C_SERV_LETRA));
		return obj;
	}
	
}
