package controlador;

import java.util.List;

import modelo.dto.PanelDTO;
import modelo.vo.MesasVO;
import modelo.vo.ServiciosVO;

public interface GestionTurnosInterface {

		public String getUltimoNumero(String serv_id);
		public String siguienteNumero(String serv_id, String mesa_id);
		public List <ServiciosVO> listaServicios();
		public List <MesasVO> listaMesas();
		public List <PanelDTO> listadoPanelDTO();
		
}
