package Librerias;

@SuppressWarnings("serial")
public class PosicionIlegalException extends Exception {
	public PosicionIlegalException() { 
        super(" posicion ilegal en la lista "); 
    }
}