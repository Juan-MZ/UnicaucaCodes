package Negocio;

public class NodoLista<T> {

    private T valor;
    private int prioridad;
    NodoLista<T> siguiente;
    private int coste;

    public NodoLista() {
        valor = null;
        siguiente = null;
    }

    public T getValor() {
        return valor;
    }
    
    public int getPrioridad() {
        return prioridad;
    }

    public void setValor(T valor) {
        this.valor = valor;
    }
    
    public void setPrioridad(int prioridad){
        this.prioridad = prioridad;
    }

    public NodoLista<T> getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoLista<T> siguiente) {
        this.siguiente = siguiente;
    }

	public int getCoste() {
		return coste;
	}

	public void setCoste(int coste) {
		this.coste = coste;
	}
}
