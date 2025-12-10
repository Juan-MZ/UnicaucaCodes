package Presentacion;
import java.io.IOException;

import Negocio.*;

public class Test {

	public static void main(String[] args) throws PosicionIlegalException, IOException {
		Grafo miGrafo = new Grafo<>();
		
		miGrafo.lecturaArchivo("C:\\Users\\Usuario\\Documents\\data eclipse\\parcial3\\src\\Presentacion\\Grafo.txt");
		//mostrar el grafo resultante
		
		miGrafo.mostrarMatrizIncidencia();
	}

}
