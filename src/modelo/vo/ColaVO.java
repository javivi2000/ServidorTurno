package modelo.vo;

public class ColaVO {


	public static final String C_ID				=   "ID";
	public static final String C_MESA_ID  		=	"MESA_ID";
	public static final String C_SERV_ID		=	"SERV_ID";
	public static final String C_COLA_NUMERO	=	"COLA_NUMERO";
	public static final String C_COLA_FECHA		=	"COLA_FECHA";
	
	private String id;
	private String mesa_id;
	private String serv_id;
	private String cola_numero;
	private String cola_fecha;
	
	public ColaVO() {
		
	}
	
	public ColaVO(String mesa_id, String serv_id,String cola_numero, String cola_fecha) {
		this.mesa_id	=	mesa_id;
		this.serv_id	=	serv_id;
		this.cola_fecha	=	cola_fecha;
		this.cola_numero=	cola_numero;
	}

	public String getMesa_id() {
		return mesa_id;
	}

	public void setMesa_id(String mesa_id) {
		this.mesa_id = mesa_id;
	}

	public String getServ_id() {
		return serv_id;
	}

	public void setServ_id(String serv_id) {
		this.serv_id = serv_id;
	}

	public String getCola_numero() {
		return cola_numero;
	}

	public void setCola_numero(String cola_numero) {
		this.cola_numero = cola_numero;
	}

	public String getCola_fecha() {
		return cola_fecha;
	}

	public void setCola_fecha(String cola_fecha) {
		this.cola_fecha = cola_fecha;
	}

	@Override
	public String toString() {
		return "ColaVO [mesa_id=" + mesa_id + ", serv_id=" + serv_id + ", cola_numero=" + cola_numero + ", cola_fecha="
				+ cola_fecha + "]";
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}
	
	
}
