package modelo.dao;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.net.ServerSocket;
import java.net.Socket;

public class SocketDAO {
	private static SocketDAO thisObj = null;
	private ServerSocket mi_servicio = null;
	private int recepcion;
	private DataInputStream entrada;
	private PrintStream salida;
	private Socket socket_conectado;
	private SocketDAO(){
	}
	public static SocketDAO getInstance(){
		if (thisObj==null)
			thisObj= new SocketDAO();
		return thisObj;
	}
	
	public boolean init(int puerto) {	
		boolean retVal = false;
		try {
			mi_servicio = new ServerSocket(puerto);
		}
		catch (IOException excepcion) {
			System.out.println(excepcion);
		}
		try {
			socket_conectado = mi_servicio.accept();
			entrada = new DataInputStream(socket_conectado.getInputStream());
			salida = new PrintStream(socket_conectado.getOutputStream());
			recepcion = entrada.readInt();
			System.out.println("salida : "+recepcion);
			salida.println("Te reenvio lo que he recibido:" + recepcion );
			salida.close();
			entrada.close();
			socket_conectado.close();
			retVal=true;
		}
		catch (IOException excepcion) {
			System.out.println(excepcion);
		}
		return retVal;
	}
	
}
