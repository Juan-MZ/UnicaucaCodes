package Librerias;

public class NodoList<T> {

    private T valor;
    private int prioridad;
    NodoList<T> siguiente;
    NodoList<T> anterior;

    public NodoList() {
        valor = null;
        siguiente = null;
        anterior = null;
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

    public NodoList<T> getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoList<T> siguiente) {
        this.siguiente = siguiente;
    }
    
    public NodoList<T> getAnterior() {
        return anterior;
    }    
    
    public void setAnterior(NodoList<T> anterior) {
        this.anterior = anterior;
    }
}
