package Presentacion;
import Negocio.*;
public class Test {
	public static void main(String[] args) {
		ArbolBinario miArbol = new ArbolBinario();
		//crear la raíz del arbol
		miArbol.setRaiz(new Nodo(9));
		//crear los hijos izquiero y derecho
		miArbol.getRaiz().setIzquierdo(new Nodo(4));
		miArbol.getRaiz().setDerecho(new Nodo(1));
		//crear los otros descendientes de la raiz
		miArbol.getRaiz().getIzquierdo().setIzquierdo(new Nodo(2));
		miArbol.getRaiz().getIzquierdo().setDerecho(new Nodo(5));
		miArbol.getRaiz().getDerecho().setIzquierdo(new Nodo(8));
		//mostrar arbol binario
		miArbol.mostrarArbol();
		//buscar un elemento
		System.out.println("Existe el nodo 9? "+miArbol.buscarNodo(9));
		System.out.println("Existe el nodo 2? "+miArbol.buscarNodo(2));
		System.out.println("Existe el nodo 20? "+miArbol.buscarNodo(20));
		// hacerlo generico
		// LLenado dinamico
		// 0. tipo de arbol 0 numeros 1 letras
		// 1. digite la raiz.
		// 2. crear descendientes
		// metodo -> insertar (padre, tipo hijo, elemento)
		//           insertar (4,0,2);	0->izq	1->der
		// acciones de insertar
		// verificar que el arbol no este vacio
		// buscar el nodo y retornarlo (modificar buscarNodo)
		// luego respecto al tipo de hijo fijamos el nodo
	}
}
