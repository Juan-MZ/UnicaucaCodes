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
	public void addAdyacensias(NodoGrafo nodoAdyacente) {
		this.getAdyacensias().agregar(nodoAdyacente);
	}
}
