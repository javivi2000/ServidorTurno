package modelo.vo;

public class MesasVO {

	public static final String C_ID  ="ID";
	public static final String C_MESA_NOMBRE = "MESA_NOMBRE";
	public static final String C_MESA_IP = "MESA_IP";
	
	
	private String id;
	private String mesa_nombre;
	private String mesa_ip;
	
		
	public MesasVO() {
		
	}
	
	public MesasVO(String id, String mesa_nombre,String mesa_ip) {
		this.id=id;
		this.mesa_nombre=mesa_nombre;
		this.mesa_ip=mesa_ip;
	}
	
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getMesa_nombre() {
		return mesa_nombre;
	}
	public void setMesa_nombre(String mesa_nombre) {
		this.mesa_nombre = mesa_nombre;
	}
	public String getMesa_ip() {
		return mesa_ip;
	}
	public void setMesa_ip(String mesa_ip) {
		this.mesa_ip = mesa_ip;
	}

	@Override
	public String toString() {
		return "MesasVO [id=" + id + ", mesa_nombre=" + mesa_nombre + ", mesa_ip=" + mesa_ip + "]";
	}
	
	
	
	
	
}
