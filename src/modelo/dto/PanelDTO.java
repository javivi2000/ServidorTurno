package modelo.dto;

import modelo.vo.ColaVO;
import modelo.vo.MesasVO;
import modelo.vo.ServiciosVO;

public class PanelDTO {
	ServiciosVO servicio;
	MesasVO mesa;
	ColaVO cola;
	
	public PanelDTO () {
		servicio=null;
		mesa=null;
		cola=null;
	}
	public PanelDTO(MesasVO mesa, ServiciosVO serv, ColaVO cola){
		this.mesa=mesa;
		this.servicio=serv;
		this.cola=cola;
	}
	
	public ServiciosVO getServicio() {
		return servicio;
	}
	public void setServicio(ServiciosVO servicio) {
		this.servicio = servicio;
	}
	public MesasVO getMesa() {
		return mesa;
	}
	public void setMesa(MesasVO mesa) {
		this.mesa = mesa;
	}
	public ColaVO getCola() {
		return cola;
	}
	public void setCola(ColaVO cola) {
		this.cola = cola;
	}
	
	
}
