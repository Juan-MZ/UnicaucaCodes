package Presentacion;
import Negocio.*;
import java.io.*;
import java.util.Scanner;

import Librerias.*;
public class TestArchivo {
	private static Lista<Arbol> arboles = new Lista<>();
	private static Lista<Arbol> arboles2 = new Lista<>();
	private static final String ObtenerUbicacion = "C:\\Users\\Usuario\\Documents\\data eclipse\\AVL\\src\\Presentacion\\Entrada.txt";

	public static void main(String[] args) throws PosicionIlegalException, IOException {
		File archivo = new File(ObtenerUbicacion);
		Scanner s = new Scanner(archivo);
        try {
            // Leemos linea a linea el fichero
            while (s.hasNextLine()) {
            	String linea = s.nextLine();
                Arbol arbol = new Arbol();
				String[] parts = linea.split(",");
            	for(int i=0;i<parts.length;i++) {
            		arbol.insertar(parts[i]);
            	}
            	arboles.agregar(arbol);
            }
            Arbol.determinarIguales(arboles);
            for(int i=0;i<arboles.getTamanio();i++) {
            	arboles.getValor(i).ImprimirArriba();
            	System.out.println("----------------------");
            }
        } catch (Exception ex) {
        		System.out.println("Mensaje: "+ex.getMessage()); 
        } finally {
            try {
                if (s != null) {
                    s.close();
                }
            } catch (Exception ex2) {
            	System.out.println("Mensaje 2: "+ex2.getMessage()); 
            }
        }
	}
}
