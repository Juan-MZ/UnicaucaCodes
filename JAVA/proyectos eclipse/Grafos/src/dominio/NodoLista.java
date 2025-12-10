package dominio;

public class NodoLista<T> {
	// Atributos
	private T dato;
	private NodoLista<T> siguiente;
	private int peso;
	
	// constructores
	public NodoLista(T dato) {
		this.dato = dato;
		siguiente=null;
	}
	public NodoLista() {
		siguiente=null;
	}
	public int getPeso() {
		return peso;
	}
	public void setPeso(int peso) {
		this.peso = peso;
	}
	// M�todos getters and setters
	public T getDato() {
		return dato;
	}
	public void setDato(T dato) {
		this.dato = dato;
	}
	public NodoLista<T> getSiguiente() {
		return siguiente;
	}
	public void setSiguiente(NodoLista<T> siguiente) {
		this.siguiente = siguiente;
	}
	//M�todos Adicionales
	
}// Fin clase NodoLista
