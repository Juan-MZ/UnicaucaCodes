package Negocio;

public class Lista<T> {
	private NodoLista<T> cabeza;
	private int tamanio;
	public NodoLista<T> getCabeza() {
		return cabeza;
	}
	public void setCabeza(NodoLista<T> cabeza) {
		this.cabeza = cabeza;
	}
	public int getTamanio() {
		return tamanio;
	}
	public void setTamanio(int tamanio) {
		this.tamanio = tamanio;
	}
	//agregar elementos a la lista
	public void Agregar(T elemento) {
		NodoLista<T> nuevo = new NodoLista<T>(elemento);
		nuevo.setDato(elemento);
		if(esVacia()) {
			cabeza=nuevo;
		}
		else {
			NodoLista<T> aux = cabeza;
			while(aux.getSiguiente()!=null) {
				aux=aux.getSiguiente();
			}
			aux.setSiguiente(nuevo);
		}
		tamanio ++;
	}
	//grafo no dirigido ponderado
	public void Agregar(T elemento, int coste) {
		NodoLista<T> nuevo = new NodoLista<T>(elemento);
		nuevo.setDato(elemento);
		//add el coste
		nuevo.setCoste(coste);
		//
		if(esVacia()) {
			cabeza=nuevo;
		}
		else {
			NodoLista<T> aux = cabeza;
			while(aux.getSiguiente()!=null) {
				aux=aux.getSiguiente();
			}
			aux.setSiguiente(nuevo);
		}
		tamanio ++;
	}
	public boolean esVacia() {
		return (getCabeza()==null);
	}
	public void mostrar() {
		NodoLista<T> aux=cabeza;
		while(aux!=null) {
			System.out.println(aux.getDato());
			aux=aux.getSiguiente();
		}
	}
	public T getElemento(int indice){
		NodoLista<T> nodo = cabeza;
		for (int i = 0; i < indice; i++) {
			nodo = nodo.getSiguiente();
		}
		return nodo.getDato();
	} 
}
