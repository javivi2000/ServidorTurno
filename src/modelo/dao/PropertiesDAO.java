package modelo.dao;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import modelo.vo.PropertiesVO;

public class PropertiesDAO {
	
	private static PropertiesDAO thisObj=null;
	private Properties propiedades = new Properties();
	private InputStream entrada = null;
	private PropertiesVO prop = null;
	public static PropertiesDAO getInstance() {
		if (thisObj==null)
			thisObj = new PropertiesDAO();
		return thisObj;
		
	}
	private PropertiesDAO() {
		try {
			entrada = new FileInputStream("configuracion.properties");
			propiedades.load(entrada);
			prop = new PropertiesVO(propiedades.getProperty("mesa"));
			prop.setHost(propiedades.getProperty("host"));
			prop.setPuerto(propiedades.getProperty("puerto"));
			prop.setServidor(propiedades.getProperty("servidor"));
		}catch(IOException ex) {
			ex.printStackTrace();
		}finally {
			if (entrada!=null) {
				try {
					entrada.close();
				} catch (IOException e1) {
	
					e1.printStackTrace();
				}
			}
		}
	}
	public PropertiesVO getProp() {
		return prop;
	}
	public void setProp(PropertiesVO prop) {
		this.prop = prop;
	}

}
