package Negocio;

import Librerias.Lista;

public class Nodo<T> {

	private Lista<Nodo<T>> hijos = new Lista<>();
	private Comparable<T> elemento; 
	public Nodo(Comparable<T> elemento) {
		this(elemento, new Lista<>());
	}
	public Nodo(Comparable<T> elemento, Lista<Nodo<T>> hijos){
		this.elemento = elemento;
		this.hijos  = hijos;
	}
	public Lista<Nodo<T>> getHijos() {
		return hijos;
	}
	public void setHijos(Lista<Nodo<T>> hijos) {
		this.hijos = hijos;
	}
	public Comparable<T> getElemento() {
		return elemento;
	}
	public void setElemento(Comparable<T> elemento) {
		this.elemento = elemento;
	}
}
