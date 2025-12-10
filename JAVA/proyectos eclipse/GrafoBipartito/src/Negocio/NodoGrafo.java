package Negocio;

@SuppressWarnings("rawtypes")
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
	//adyc en los grafos no dirigidos ponderados
	public void addAdyacensias(NodoGrafo nodoAdyacente, int coste) {
		this.getAdyacensias().agregar(nodoAdyacente, coste);
	}
	public void mostrarAdyacencias() {
		NodoLista<NodoGrafo> aux = adyacensias.getCabeza();
		while(aux!=null) {
			//add la funcion de coste
			System.out.print("["+aux.getValor().getElemento()+", "+aux.getCoste()+"]");
			//
			if(aux.getSiguiente()!=null)
				System.out.print(" -> ");
			aux=aux.getSiguiente();
		}
		System.out.print("");
		System.out.println("");
	}

}
