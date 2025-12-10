package Presentacion;
import Negocio.*;
import Librerias.*;
public class Test {
	private static Lista<Arbol> arboles;

	public static void main(String[] args) throws PosicionIlegalException {

		
		//Para modificar los diferentes arboles, solo se debe cambiar los valores ingresados en los insertar.
		
		//PUNTO 1
		Arbol A1 = new Arbol();
		Arbol A2 = new Arbol();
		Arbol A3 = new Arbol();
		Arbol A4 = new Arbol();
		Arbol A5 = new Arbol();
		Arbol A6 = new Arbol();
		Arbol A7 = new Arbol();
		Arbol A8 = new Arbol();
		
		/*ARBOL 1: */A1.insertar(13); A1.insertar(54); A1.insertar(82); A1.insertar(28); A1.insertar(17);
		/*ARBOL 2: */A2.insertar(17); A2.insertar(28); A2.insertar(82); A2.insertar(13); A2.insertar(54);
		/*ARBOL 3: */A3.insertar(13); A3.insertar(82); A3.insertar(54); A3.insertar(28); A3.insertar(17);
		/*ARBOL 4: */A4.insertar(13); A4.insertar(28); A4.insertar(17); A4.insertar(82); A4.insertar(54);
		/*ARBOL 5: */A5.insertar(82); A5.insertar(54); A5.insertar(13); A5.insertar(17); A5.insertar(28);
		/*ARBOL 6: */A6.insertar(17); A6.insertar(54); A6.insertar(82); A6.insertar(13); A6.insertar(28);
		/*ARBOL 7: */A7.insertar(10); A7.insertar(9); A7.insertar(5); A7.insertar(2); A7.insertar(1);
		/*ARBOL 8: */A8.insertar(10); A8.insertar(5); A8.insertar(9); A8.insertar(2); A8.insertar(1);
		
		arboles = new Lista<>();
		arboles.agregar(A1); arboles.agregar(A2); arboles.agregar(A3); arboles.agregar(A4); 
		arboles.agregar(A5); arboles.agregar(A6); arboles.agregar(A7); arboles.agregar(A8);
		
		Arbol.determinarIguales(arboles);
		
		//PUNTO 2
		Arbol Arriba = new Arbol();
		Arriba.insertar(39); Arriba.insertar(27); Arriba.insertar(50); Arriba.insertar(7); Arriba.insertar(37);
		Arriba.insertar(45);Arriba.insertar(87);Arriba.insertar(2);Arriba.insertar(15);Arriba.insertar(40);Arriba.insertar(93);

        Arriba.ImprimirArriba();
	}
}
