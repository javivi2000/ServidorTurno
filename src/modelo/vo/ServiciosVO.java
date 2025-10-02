package modelo.vo;

public class ServiciosVO {
	
	public static final String C_ID				 	=	"ID";
	public static final String C_SERV_NOMBRE		= 	"SERV_NOMBRE";
	public static final String C_SERV_DESCRIPCIONCORTA	= "SERV_DESCRIPCIONCORTA";
	public static final String C_SERV_LETRA			= 	"SERV_LETRA";
	public static final String C_SERV_CONTADOR 		= 	"SERV_CONTADOR";


	private String id; 
	private String serv_nombre;
	private String serv_descripcioncorta;
	private String serv_letra;
	private String serv_contador;
	
	public ServiciosVO() {
	}
	
	public ServiciosVO(String id, String serv_nombre,String serv_descripcioncorta,String serv_letra, String serv_contador) {
		this.id=id;
		this.serv_nombre=serv_nombre;
		this.serv_descripcioncorta=serv_descripcioncorta;
		this.serv_letra=serv_letra;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getServ_nombre() {
		return serv_nombre;
	}
	public void setServ_nombre(String serv_nombre) {
		this.serv_nombre = serv_nombre;
	}
	public String getServ_descripcioncorta() {
		return serv_descripcioncorta;
	}
	public void setServ_descripcioncorta(String serv_descripcioncorta) {
		this.serv_descripcioncorta = serv_descripcioncorta;
	}
	public String getServ_letra() {
		return serv_letra;
	}
	public void setServ_letra(String serv_letra) {
		this.serv_letra = serv_letra;
	}

	public String getServ_contador() {
		return serv_contador;
	}

	public void setServ_contador(String serv_contador) {
		this.serv_contador = serv_contador;
	}

	@Override
	public String toString() {
		return this.serv_nombre;
	}

	
}
