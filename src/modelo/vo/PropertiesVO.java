package modelo.vo;

public class PropertiesVO {

	private String mesa;
	private String host;
	private String servidor;
	private String puerto;

	public PropertiesVO () {
		
	}
	public PropertiesVO(String mesa) {
		this.mesa=mesa;
	}
	public String getMesa() {
		return mesa;
	}

	public void setMesa(String mesa) {
		this.mesa = mesa;
	}

	public String getHost() {
		return host;
	}
	public void setHost(String host) {
		this.host = host;
	}
	public String getServidor() {
		return servidor;
	}
	public void setServidor(String servidor) {
		this.servidor = servidor;
	}
	public String getPuerto() {
		return puerto;
	}
	public void setPuerto(String puerto) {
		this.puerto = puerto;
	}

	@Override
	public String toString() {
		return "PropertiesVO [mesa=" + mesa + "]";
	}
}
