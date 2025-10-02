package modelo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import modelo.vo.ColaVO;

public class ColaDAO {

private static ColaDAO thisObj;
	
	private static StringBuffer getQueryBasic = new StringBuffer().append("select ")
			.append(ColaVO.C_MESA_ID).append(", ")
			.append(ColaVO.C_SERV_ID).append(", ")
			.append(ColaVO.C_COLA_NUMERO).append(", ")
			.append(ColaVO.C_COLA_FECHA)
			.append(" from COLA_COLA ");
	
	
	
	private static StringBuffer insertQueryBasic = new StringBuffer("insert into COLA_COLA ");
	
	private ColaDAO () {
		
	}
	
	
	public static synchronized ColaDAO getInstance() {
		if (thisObj == null )
			thisObj = new ColaDAO();
		return thisObj;
	}
	
	
	public boolean insertarCola(String mesa_id, String serv_id, String cola_numero, Connection conn) throws SQLException {		
		boolean retVal; 
		try {
			String sql = insertQueryBasic.toString() + "(" + ColaVO.C_SERV_ID +", "+ColaVO.C_MESA_ID +", " + ColaVO.C_COLA_NUMERO + ", "+ColaVO.C_COLA_FECHA+"  ) values ( ?,?,?,now())";
			PreparedStatement stmt = conn.prepareStatement(sql);
			stmt.setString(1,serv_id);
			stmt.setString(2, mesa_id);
			stmt.setString(3,cola_numero);
			retVal=stmt.execute();
			stmt.close();
		}catch (SQLException sqle) {
			conn.rollback();
			throw sqle;
		}
		return retVal;
	}
	
	public ColaVO getCola(String mesa_id,String serv_id,Connection conn) throws SQLException {
		ColaVO obj = null;
		try {
			PreparedStatement stmt = conn.prepareStatement(getQueryBasic.toString());
			ResultSet rs = stmt.executeQuery();
			if (rs.next())
				obj=popColaVO(rs);
			rs.close();
		} catch (SQLException sqle) {
			conn.rollback();
			throw sqle;
		}
		return obj;	
	}
	
	public List<ColaVO> getColas(Connection conn) throws SQLException {
		List<ColaVO> obj = new ArrayList<ColaVO>();
		try {
			PreparedStatement stmt = conn.prepareStatement(getQueryBasic.toString() +" order by "+ColaVO.C_ID+" desc limit 6");
			ResultSet rs = stmt.executeQuery();
			while (rs.next())
				obj.add(popColaVO(rs));
			rs.close();
		} catch (SQLException sqle) {
			conn.rollback();
			throw sqle;
		}
		return obj;
	}

	
	
	private static ColaVO popColaVO (ResultSet registro) throws SQLException {
		ColaVO obj = new ColaVO();
		obj.setMesa_id(registro.getString(ColaVO.C_MESA_ID));
		obj.setServ_id(registro.getString(ColaVO.C_SERV_ID));
		obj.setCola_numero(registro.getString(ColaVO.C_COLA_NUMERO));
		obj.setCola_fecha(registro.getString(ColaVO.C_COLA_FECHA));
		return obj;
	}
}
