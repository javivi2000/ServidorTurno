package vista;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.net.ServerSocket;
import java.net.Socket;




import javazoom.jl.decoder.JavaLayerException;
import javazoom.jl.player.Player;
import modelo.dao.PropertiesDAO;
import modelo.dao.SocketDAO;

public class Servidor extends Thread {

	public static final String RESULT_ON 	= "OK";
	public static final String RESULT_ERROR = "ERROR";
	private SocketDAO socketDAO; 
	private ServerSocket serverSocket;
	private Socket conexion;
	private BufferedReader entrada;
	private PrintStream salida;
	private String recepcion;
	private static Monitor mframe=null;
	
	
	public Servidor () {
		PropertiesDAO prop = PropertiesDAO.getInstance();
		try {
			serverSocket = new ServerSocket(Integer.parseInt(prop.getProp().getPuerto()));
			System.out.println("Servidor iniciado!!\nesperando peticiones cliente...");
		} catch (IOException e) {
			e.printStackTrace();
		}
	    socketDAO = SocketDAO.getInstance();
	}
	
	public static void main(String[] args) {
		new Servidor().start();
		mframe = new Monitor();
		//mframe.setSize(800, 600);
		mframe.setExtendedState(Monitor.MAXIMIZED_BOTH);
		mframe.setVisible(true);
		
		mframe.setDefaultCloseOperation(Monitor.EXIT_ON_CLOSE);
	}
	
	@Override public void run() {
	    while(true){
	        try {
	            //Thread.sleep(200);
	            conexion = serverSocket.accept();
	            entrada = new BufferedReader(new InputStreamReader(conexion.getInputStream()));
				salida = new PrintStream(conexion.getOutputStream());
				recepcion = entrada.readLine();
                System.out.println("Cliente> petición [" + recepcion +  "]");
                                
                salida.flush();
                salida.println(Servidor.RESULT_ON);
                mframe.actualizar();
                try {
                	Player apl = new Player(new FileInputStream("./res/bell.mp3"));
                	apl.play();
                }catch (JavaLayerException e) {
    				System.err.println("error al abrir el audio");
    				e.printStackTrace();
    			}	
				salida.close();
				entrada.close();
				conexion.close();
	        } catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} 
	      }
	    }

}
