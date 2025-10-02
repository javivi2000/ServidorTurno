package modelo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import modelo.vo.MesasVO;

public class MesasDAO {

	private static MesasDAO thisObj;
	
	private static final StringBuffer getQueryBasic = new StringBuffer().append("select ")
			.append(MesasVO.C_ID).append(", ")
			.append(MesasVO.C_MESA_NOMBRE).append(", ")
			.append(MesasVO.C_MESA_IP)
			.append(" from MESA_MESAS ");
	
	private static final StringBuffer insertQueryBasic = new StringBuffer("insert into MESA_MESAS ");
	
	private MesasDAO() {
		
	}
	
	public static synchronized MesasDAO getInstance() {
		if (thisObj == null )
			thisObj = new MesasDAO();
		return thisObj;
	}
	
	/**
	 * En base a un codigo de mesa devuelve su VO
	 * @param id
	 * @param conn
	 * @return MesasVO 
	 * @throws SQLException 
	 */
	public MesasVO getMesa(String id,Connection conn) throws SQLException {
		MesasVO obj = null;
		try {
			String sql = getQueryBasic.toString()+" where " + MesasVO.C_ID + " = ? ";
			PreparedStatement stmt = conn.prepareStatement(sql);					
			stmt.setString(1, id);
			
			ResultSet rs = stmt.executeQuery();
			
			if (rs.next())
				obj=popMesasVO(rs);
			
			rs.close();
		
		} catch (SQLException sqle) {
			conn.rollback();
			throw sqle;
			//System.out.println("Error en la ejecución: " + sqle.getErrorCode()+" " + sqle.getMessage());
			//sqle.printStackTrace();
		}
		return obj;	
	}
	public List <MesasVO> getMesas(Connection conn) throws SQLException {
		List<MesasVO> retVal = new ArrayList();
		try {
			PreparedStatement stmt = conn.prepareStatement(getQueryBasic.toString());
			ResultSet rs = stmt.executeQuery();
			while (rs.next())
				retVal.add(popMesasVO(rs));
			rs.close();
		} catch (SQLException sqle) {
			conn.rollback();
			throw sqle;
		}
		return retVal;
	}
	
	private static MesasVO popMesasVO (ResultSet registro) throws SQLException {
		MesasVO obj = new MesasVO();
		obj.setId(registro.getString(MesasVO.C_ID));
		obj.setMesa_nombre(registro.getString(MesasVO.C_MESA_NOMBRE));
		obj.setMesa_ip(registro.getString(MesasVO.C_MESA_IP));
		return obj;
	}
	
}
