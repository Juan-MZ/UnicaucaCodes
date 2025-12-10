package Negocio;
import java.util.*;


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
	public Nodo<T> buscarNodo(Comparable<T> elemento){
		Nodo <T> aux= buscarNodo(raiz, elemento);
		if(aux != null) {
			return aux;
		}
		return null;
	}
	private Nodo<T> buscarNodo(Nodo<T> nodo, Comparable<T> elemento){
        if(nodo!=null) {
            if(elemento.compareTo(nodo.getElemento())==0) 
                return nodo;
            if(elemento.compareTo(nodo.getElemento())<0) 
                return buscarNodo(nodo.getIzq(),elemento);
            else 
            	return buscarNodo(nodo.getDer(),elemento);
        }
        return null;
    }
	public boolean Camino(Comparable elemento, ArrayList<Comparable> elems, Nodo aux) {
		if(aux == null) {
			return false; 
		}else {
			elems.add((Comparable) aux.getElemento());
			if(elemento.compareTo((Comparable)aux.getElemento()) == 0) {
				return true; 
			}else {
				if(Camino(elemento, elems, aux.getIzq()) || Camino(elemento, elems, aux.getDer())) {
					return true; 
				}
			}
		}
		
		elems.remove(elems.size() - 1); 
		return false; 
	}
	public void caminoEntrenodos() {
		Scanner teclado = new Scanner(System.in);
		System.out.print("Ingrese el elemento de inicio: ");
		String inicio = teclado.nextLine();
		System.out.print("Ingrese el elemento final: ");
		String fin = teclado.nextLine();
		try {
			caminoEntrenodos(inicio, fin);
		} catch (ClassCastException excepcion) {
			caminoEntrenodos(Integer.parseInt(inicio), Integer.parseInt(fin));
		}
	}
	private void caminoEntrenodos(Comparable inicio, Comparable fin) {
		Nodo nodoini=buscarNodo(inicio);
		Nodo nodofin=buscarNodo(fin);
		if(nodoini!=null&&nodofin!=null&&!inicio.equals(fin)) {
			ArrayList<Comparable> cam1 = new ArrayList<Comparable>(); 
			Camino(inicio, cam1, raiz);
			ArrayList<Comparable> cam2 = new ArrayList<Comparable>(); 
			Camino(fin, cam2, raiz);
			int cruce = 0; 
			int j = 0; 
			int i = 0;
			int longitud = 0;
			int tcam1 = cam1.size(); 
			int tcam2 = cam2.size();
			Comparable aux1 = 0;
			Comparable aux2 = 0;
			do {
				if(i < tcam1) {
					aux1 = cam1.get(i);
				}
				if(i < tcam2) {
					aux2 = cam2.get(i); 
				}
				if((j == i) && (aux1.compareTo(aux2) == 0)) {
					j++; 
					i++; 
				}else {
					cruce = j - 1; 
					break; 
				}
			} while(i < tcam1 || j < tcam2);
			for (i = cam1.size() - 1; i > cruce; i--) {
				if(i!=cam1.size() - 1)
					System.out.print("->");
		        System.out.print(cam1.get(i)); 
		        longitud++;
			}
		    for ( i = cruce; i < cam2.size(); i++) { 
		        System.out.print("->"+cam2.get(i)); 
		        longitud++;
		    }
		    System.out.println();
		    System.out.println("numero de nodos recorridos: "+longitud);
		} 
		if (nodoini==null&&nodofin==null) {
			System.out.println("El nodo "+inicio+" y nodo "+fin+" no existen en el árbol");
		} else if (nodoini==null&&nodofin!=null) {
			System.out.println("El nodo "+inicio+" no existe en el árbol.");
		} else if (nodoini!=null&&nodofin==null) {
			System.out.println("El nodo "+fin+" no existe en el árbol.");
		} else if (inicio.equals(fin)) {
			System.out.println("El nodo inicial es igual al final no hay camino");
		}
	}
}