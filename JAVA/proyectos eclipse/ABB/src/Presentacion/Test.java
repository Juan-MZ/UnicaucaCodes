package Presentacion;
import Negocio.Arbol;

public class Test {
	public static<T> void main(String[] args) {
		Arbol miABB = new Arbol<T>();
		//crear el ABB
		miABB.insertar("G");
		miABB.insertar("A");
		miABB.insertar("X");
		miABB.insertar("M");
		miABB.insertar("C");
		miABB.insertar("D");
		miABB.insertar("Z");
		//imprimir ABB
		miABB.imprimirArbol();
		//recorridos
		miABB.recorridos();
		System.out.println("Numero de nodos del arbol "+miABB.numeroNodos());
		miABB.mayorElemento();
		miABB.menorElemento();
		miABB.nodosNivel(2);
		System.out.println("La altura del arbol es: "+miABB.altura());
		System.out.println("La altura del arbol es: "+miABB.alturaV2());
		//utilizacion del compareTo
		Comparable d1="G";
	}
}
