package Negocio;

public class Nodo<T> {
	private T elemento;
	private Nodo izq, der;
	public Nodo(T elemento) {
		this.elemento = elemento;
		izq=der=null;
	}
	public T getElemento() {
		return elemento;
	}
	public void setElemento(T elemento) {
		this.elemento = elemento;
	}
	public Nodo getIzq() {
		return izq;
	}
	public void setIzq(Nodo izq) {
		this.izq = izq;
	}
	public Nodo getDer() {
		return der;
	}
	public void setDer(Nodo der) {
		this.der = der;
	}
	public Nodo insertarNodo(Nodo aux, Comparable elemento) {
		if(aux==null) 
			return new Nodo(elemento);
		else if(elemento.compareTo(aux.getElemento())<0)
			aux.izq=insertarNodo(aux.getIzq(), elemento);
		//se está considerando los elementos repetidos como elementos mayores
		else if(elemento.compareTo(aux.getElemento())>=0)
			aux.der=insertarNodo(aux.getDer(), elemento);
		return aux;
	}
}
