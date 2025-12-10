package co.unicauca.taller1.modelo;


@SuppressWarnings("serial")
public class PosicionIlegalException extends Exception {
    public PosicionIlegalException() { 
        super(" posicion ilegal en la lista "); 
    }
}
