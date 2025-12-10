package Negocio;

public class NodoGrafo<T> {
	private T elemento;
	private Lista<NodoGrafo> adyacencias;
	public NodoGrafo(T elemento) {
		this.elemento = elemento;
		adyacencias = new Lista<NodoGrafo>();
	}
	public T getElemento() {
		return elemento;
	}
	public void setElemento(T elemento) {
		this.elemento = elemento;
	}
	public Lista<NodoGrafo> getAdyacencias() {
		return adyacencias;
	}
	//adyc en los grafos no dirigidos ponderados
	public void addAdyacencias(NodoGrafo nodoAdyacente, int coste) {
		getAdyacencias().Agregar(nodoAdyacente,coste);
	}
	public void mostrarAdyacencias() {
		NodoLista<NodoGrafo> aux = adyacencias.getCabeza();
		while(aux!=null) {
			//add la funcion de coste
			System.out.print("["+aux.getDato().getElemento()+","+aux.getCoste()+"]");
			//
			if(aux.getSiguiente()!=null)
				System.out.print(" -> ");
			aux=aux.getSiguiente();
		}
		System.out.print("");
		System.out.println();
	}
}
