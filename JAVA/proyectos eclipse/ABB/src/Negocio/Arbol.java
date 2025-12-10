package Negocio;

public class Arbol<T> {
	private Nodo raiz;
	public Arbol() {}
	public Nodo getRaiz() {
		return raiz;
	}
	public void setRaiz(Nodo raiz) {
		this.raiz = raiz;
	}
	public void insertar(Comparable elemento) {
		if(raiz==null)
			raiz= new Nodo(elemento);
		else
			raiz=raiz.insertarNodo(raiz, elemento);
	}
	public void imprimirArbol() {
		imprimirArbol(raiz, 0);
	}
	private void imprimirArbol(Nodo aux, int nivel) {
		if(aux !=null) {
			imprimirArbol(aux.getIzq(), nivel+1);
			System.out.println(nivel+" "+aux.getElemento());
			imprimirArbol(aux.getDer(), nivel+1);
		}
	}
	public void preOrden() {
		System.out.print("Preorden:");
		preOrden(raiz);
		System.out.println();
	}
	private void preOrden(Nodo aux) {
		if(aux!=null) {
			System.out.print(aux.getElemento()+", ");
			preOrden(aux.getIzq());
			preOrden(aux.getDer());
		}
	}
	public void inorden() {
		System.out.print("Inorden:");
		inorden(raiz);
		System.out.println();
	}
	private void inorden(Nodo aux) {
		if(aux!=null) {
			inorden(aux.getIzq());
			System.out.print(aux.getElemento()+", ");
			inorden(aux.getDer());
		}
	}
	public void postOrden() {
		System.out.print("Postorden:");
		postOrden(raiz);
		System.out.println();
	}
	private void postOrden(Nodo aux) {
		if(aux!=null) {
			postOrden(aux.getIzq());
			postOrden(aux.getDer());
			System.out.print(aux.getElemento()+", ");
		}
	}
	public void recorridos() {
		preOrden();
		inorden();
		postOrden();
	}
	public int numeroNodos() {
		return numeroNodos(raiz);
	}
	private int numeroNodos(Nodo aux) {
		if (aux==null)
			return 0;
		else
			return 1 + numeroNodos(aux.getIzq())+numeroNodos(aux.getDer());
	}
	public void mayorElemento() {
		System.out.println("Mayor elemento: "+mayorElemento(raiz).getElemento());
	}
	private Nodo mayorElemento(Nodo aux) {
		if (aux.getDer()!=null) {
			return mayorElemento(aux.getDer());
		}
		return aux;
	}
	public void menorElemento() {
		System.out.println("Menor elemento: "+menorElemento(raiz).getElemento());
	}
	private Nodo menorElemento(Nodo aux) {
		if (aux.getIzq()!=null) {
			return menorElemento(aux.getIzq());
		}
		return aux;
	}
	public void nodosNivel(int n) {
		System.out.print("Los nodos en el nivel "+n+" son: ");
		nodosNivel(raiz, n, 0);
		System.out.println();
	}
	private void nodosNivel(Nodo aux, int n, int nivel) {
		if(aux!=null) {
			nodosNivel(aux.getIzq(), n, nivel+1);
			if(n==nivel)
				System.out.print(aux.getElemento()+" ");
			nodosNivel(aux.getDer(), n, nivel+1);
		}
	}
	public int altura() {
		return altura(raiz);
	}
	private int altura(Nodo aux) {
		if(aux==null)
			return 0;
		else {
			int pIzq=altura(aux.getIzq());
			int pDer=altura(aux.getDer());
			return (pIzq>pDer)?pIzq+1:pDer+1;
		}
	}
	public int alturaV2() {
		return alturaV2(raiz);
	}
	private int alturaV2(Nodo aux) {
		if(aux==null)
			return 0;
		else
			return 1 + Math.max(alturaV2(aux.getIzq()), alturaV2(aux.getDer()));
	}
}