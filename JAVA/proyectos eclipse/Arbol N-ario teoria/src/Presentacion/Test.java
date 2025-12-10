package Presentacion;
import Negocio.*;

import java.io.FileNotFoundException;

import Librerias.*;
public class Test {
	@SuppressWarnings({ "rawtypes"})
	public static void main(String[] args) throws PosicionIlegalException, FileNotFoundException {
		Arbol A1 = new Arbol<>();
		//A continuacion ingrese la ubicacion del txt
		/*ARBOL 1: */ A1.lecturaArchivo("C:\\Users\\Usuario\\Documents\\data eclipse\\Arbol N-ario teoria\\src\\Presentacion\\Entrada.txt");
		//Sustentacion:
		//Punto A
		A1.numeroNodos();
		//Punto B
		A1.retornarGrado();
	}
}
