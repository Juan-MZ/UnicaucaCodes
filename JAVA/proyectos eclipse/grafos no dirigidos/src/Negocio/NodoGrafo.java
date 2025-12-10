package Negocio;

public class NodoGrafo<T> {
	private T elemento;
	private Lista<NodoGrafo> adyacensias;
	public NodoGrafo(T elemento) {
		this.elemento=elemento;
		adyacensias=new Lista<NodoGrafo>();
	}
	public T getElemento() {
		return elemento;
	}
	public void setElemento(T elemento) {
		this.elemento = elemento;
	}
	public Lista<NodoGrafo> getAdyacensias() {
		return adyacensias;
	}
	public void addAdyacensias(NodoGrafo nodoAdyacente) {
		this.getAdyacensias().agregar(nodoAdyacente);
	}
	public void mostrarAdyacencias() {
		NodoLista<NodoGrafo> aux = adyacensias.getCabeza();
		while(aux!=null) {
			System.out.print(aux.getValor().getElemento());
			if(aux.getSiguiente()!=null)
				System.out.print(" -> ");
			aux=aux.getSiguiente();
		}
		System.out.print("");
		System.out.println("");
	}

}
