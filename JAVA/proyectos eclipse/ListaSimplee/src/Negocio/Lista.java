package Negocio;

public class Lista<T> {
	private Nodo<T> cabeza;
	private int tamanio;
	public Nodo<T> getCabeza() {
		return cabeza;
	}
	public void setCabeza(Nodo<T> cabeza) {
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
		Nodo<T> nuevo = new Nodo<T>(elemento);
		nuevo.setDato(elemento);
		if(esVacia()) {
			cabeza=nuevo;
		} else {
			Nodo<T> aux = cabeza;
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
		Nodo<T> aux=cabeza;
		while(aux!=null) {
			System.out.println(aux.getDato());
		}
	}
}
