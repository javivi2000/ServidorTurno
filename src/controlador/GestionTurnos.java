package controlador;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import modelo.dao.ColaDAO;
import modelo.dao.MesasDAO;
import modelo.dao.ServiciosDAO;
import modelo.db.ConexionBD;
import modelo.dto.PanelDTO;
import modelo.vo.ColaVO;
import modelo.vo.MesasVO;
import modelo.vo.ServiciosVO;

public class GestionTurnos implements GestionTurnosInterface {


	public  String getUltimoNumero(String serv_id) {
		String retVal = null;
		Connection conn = null;
		
		try {
			conn=ConexionBD.conexion();
		} catch (SQLException e1) {
			e1.printStackTrace();
		}
		try {
			ServiciosDAO serviciosDAO = ServiciosDAO.getInstance();
			retVal = serviciosDAO.getLastServ(serv_id, conn);		
		} catch(SQLException sqle) {
			try {
				conn.rollback();
			}catch (SQLException sqle1){
				
			}
		}finally {
			try {
				conn.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}	
		return retVal;
	}

	@Override
	public String siguienteNumero(String serv_id, String mesa_id) {
		Connection conn = null;
		ServiciosDAO servicio = ServiciosDAO.getInstance();
		ColaDAO colaDAO = ColaDAO.getInstance();
		
		int numero = 0;
		try {
			conn=ConexionBD.conexion();
		} catch (SQLException e2) {
			e2.printStackTrace();
		}
		try {
			numero = Integer.parseInt(servicio.getLastServ(serv_id, conn));
			numero = ++numero % 100;
			servicio.asignarNumero(serv_id, Integer.toString(numero), conn);
			colaDAO.insertarCola(mesa_id, serv_id, Integer.toString(numero), conn);
		}catch (Exception ex) {
			
		}
		return Integer.toString(numero);
	}

	@Override
	public List<ServiciosVO> listaServicios()  {
		Connection conn = null;
		List <ServiciosVO> retVal = null; 
		try {
			conn=ConexionBD.conexion();
		} catch (SQLException e2) {
			e2.printStackTrace();
		}
		try {
			ServiciosDAO servicios=ServiciosDAO.getInstance();
			retVal=servicios.getServicios(conn);
		} catch (SQLException e1) {
			e1.printStackTrace();
		} finally {
			try {
				conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		return retVal;
	}

	@Override
	public List<MesasVO> listaMesas() {
		Connection conn=null;
		List <MesasVO> retVal = null;
		try {
			conn= ConexionBD.conexion();
			MesasDAO mesas = MesasDAO.getInstance();
			retVal=mesas.getMesas(conn);
		} catch (SQLException e1) {
			e1.printStackTrace();
		} finally {	
			try {
				conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		
		return retVal;
	}

	@Override
	public List<PanelDTO> listadoPanelDTO() {
		List <PanelDTO> retVal = new ArrayList<PanelDTO>();
		List <ColaVO> colas = new ArrayList<ColaVO>();
		Connection conn=null;
		try {
			conn = ConexionBD.conexion();
			ColaDAO colaDAO = ColaDAO.getInstance();
			MesasDAO mesasDAO = MesasDAO.getInstance();
			ServiciosDAO servDAO = ServiciosDAO.getInstance();
			colas = colaDAO.getColas(conn);
			for (ColaVO cola:colas ){
				retVal.add(new PanelDTO(
						mesasDAO.getMesa(cola.getMesa_id(), conn),
						servDAO.getServicio(cola.getServ_id(), conn),
						cola));
			}
		} catch (SQLException e1){
			e1.printStackTrace();
		} finally {
			try {
				conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		return retVal;
	}

}
