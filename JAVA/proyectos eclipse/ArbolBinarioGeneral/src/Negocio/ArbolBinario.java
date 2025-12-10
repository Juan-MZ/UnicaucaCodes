package Negocio;

public class ArbolBinario {
	private Nodo raiz;
	public ArbolBinario() {
		raiz=null;
	}
	public ArbolBinario(int elemento) {
		this.raiz = new Nodo(elemento);
	}
	public Nodo getRaiz() {
		return raiz;
	}
	public void setRaiz(Nodo raiz) {
		this.raiz = raiz;
	}
	//otros metodos
	public void mostrarArbol() {
		if(raiz!=null) {
			System.out.println("Nivel \t\t Elemento");
			mostrarArbol(raiz, 0);
		} else {
			System.out.println("Arbol binario esta vacio.");
		}
	}
	private void mostrarArbol(Nodo aux, int nivel) {
		if(aux != null) {
			mostrarArbol(aux.getIzquierdo(), nivel+1);
			System.out.println(nivel+"\t\t"+aux.getElemento());
			mostrarArbol(aux.getDerecho(), nivel+1);
		}
	}
	public boolean buscarNodo(int elemento) {
		return buscarNodo(raiz, elemento);
	}
	private boolean buscarNodo(Nodo aux, int elemento) {
		if(aux!=null) {
			if(aux.getElemento()==elemento)
				return true;
			else if(buscarNodo(aux.getIzquierdo(), elemento))
				return true;
			else if(buscarNodo(aux.getDerecho(), elemento))
				return true;
		}
		return false;
	}
}
