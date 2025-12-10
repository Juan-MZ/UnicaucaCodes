package Presentacion;
import Negocio.*;

import java.io.FileNotFoundException;

import Librerias.*;
public class Test {
	@SuppressWarnings({ "rawtypes"})
	public static void main(String[] args) throws PosicionIlegalException, FileNotFoundException {
		Arbol A1 = new Arbol<>();
		//A continuacion ingrese la ubicacion del txt
		/*ARBOL 1: */ A1.lecturaArchivo("C:\\Users\\Usuario\\Documents\\data eclipse\\Arbol n-ario\\src\\Presentacion\\Entrada.txt");
		// A:
		A1.retornarNodosNivel(2);
		// B:
		A1.imprimirAnchura();
		// C:
		A1.podarArbol(5);
		// D:
		A1.mostrarRamas();
	}
}
