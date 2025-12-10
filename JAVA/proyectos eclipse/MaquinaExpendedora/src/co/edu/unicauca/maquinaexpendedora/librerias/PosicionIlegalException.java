package co.edu.unicauca.maquinaexpendedora.librerias;

@SuppressWarnings("serial")
public class PosicionIlegalException extends Exception {
    public PosicionIlegalException() { 
        super(" posicion ilegal en la lista "); 
    }
}
