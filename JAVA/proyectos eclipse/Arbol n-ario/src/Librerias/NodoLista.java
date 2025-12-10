package Librerias;

public class NodoLista<T> {

    private T valor;
    private int prioridad;
    NodoLista<T> siguiente;
    NodoLista<T> anterior;

    public NodoLista() {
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

    public NodoLista<T> getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoLista<T> siguiente) {
        this.siguiente = siguiente;
    }
    
    public NodoLista<T> getAnterior() {
        return anterior;
    }    
    
    public void setAnterior(NodoLista<T> anterior) {
        this.anterior = anterior;
    }
}
