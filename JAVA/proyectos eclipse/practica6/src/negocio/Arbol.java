package negocio;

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
	public int buscarNivel(Comparable elemento) {
		return buscarNivel(raiz, 0, elemento);
	}
	private int buscarNivel(Nodo aux, int nivel, Comparable elemento) {
		int n = 0;
		if(aux==null) {
			return -1;
		} else if (aux.getElemento()==elemento) {
			return nivel;
		} else {
			for(int i=0;i<2;i++) {
				if(i==0)
					n=buscarNivel(aux.getDer(),nivel+1,elemento);
				else 
					n=buscarNivel(aux.getIzq(),nivel+1,elemento);
				if(n!=-1) {
					return n;
				}
			}
			return -1;
		}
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
	public Nodo buscarPadre(Comparable elemento) {
		return buscarPadre(elemento, raiz);
	}
	private Nodo buscarPadre(Comparable elemento, Nodo Aux){
		if(Aux==null){
			return null;
		}
		if((Aux.getIzq()!=null && elemento.compareTo(Aux.getIzq().getElemento())==0)
		||(Aux.getDer()!=null && elemento.compareTo(Aux.getDer().getElemento())==0)){
	       return Aux;
		}else if(elemento.compareTo(Aux.getElemento())<0){
			Aux = Aux.getIzq();
			return buscarPadre(elemento, Aux);
		}else if(elemento.compareTo(Aux.getElemento())>0){
	        Aux = Aux.getDer();
	        return buscarPadre(elemento, Aux);
		}else{
			return null;
		}
	}
	public Nodo buscarHermano(Comparable elemento) {
		if (buscarPadre(elemento)!=null) {
			if (buscarPadre(elemento).getDer().getElemento() == elemento) {
				return buscarPadre(elemento).getIzq();
			} else if (buscarPadre(elemento).getIzq().getElemento() == elemento) {
				return buscarPadre(elemento).getDer();
			} 
		}
		return null;
	}
	public Nodo buscarTio(Comparable elemento) {
		if(buscarPadre(elemento)!=null)
			return buscarHermano((Comparable)buscarPadre(elemento).getElemento());
		else
			return null;
	}
	public void mostrarFamilia(Comparable elemento) {
		Nodo nodo = buscarNodo(elemento);
		if (nodo!=null) {
			Nodo tio = buscarTio(elemento);
			System.out.println("Nivel: " + buscarNivel(elemento));
			if (buscarPadre(elemento) != null)
				System.out.println("Padre: " + buscarPadre(elemento).getElemento());
			else
				System.out.println("Padre: No tiene padre (Es la raíz del árbol)");
			if (buscarHermano(elemento) != null)
				System.out.println("Hermano: " + buscarHermano(elemento).getElemento());
			else {
				System.out.print("Hermano: No tiene hermanos");
				if (elemento == raiz.getElemento())
					System.out.print(" (Es la raíz del arbol)");
				System.out.println();
			}
			if (nodo.getIzq() != null && nodo.getDer() == null) {
				System.out.println("Descendientes directos: " + nodo.getIzq().getElemento());
			} else if (nodo.getIzq() == null && nodo.getDer() != null) {
				System.out.println("Descendientes directos: " + nodo.getDer().getElemento());
			} else if (nodo.getIzq() != null && nodo.getDer() != null) {
				System.out.println("Descendientes directos: " + nodo.getIzq().getElemento() + " y " + nodo.getDer().getElemento());
			} else {
				System.out.println("Descendientes: No tiene descendientes (Es una hoja)");
			}
			if (tio != null) {
				System.out.println("Tio: " + tio.getElemento());
				if (tio.getIzq() != null && tio.getDer() == null) {
					System.out.println("Primos hermanos: " + tio.getIzq().getElemento());
				} else if (tio.getIzq() == null && tio.getDer() != null) {
					System.out.println("Primos hermanos: " + tio.getDer().getElemento());
				} else if (tio.getIzq() != null && tio.getDer() != null) {
					System.out.println("Primos hermanos: " + tio.getIzq().getElemento() + " y " + tio.getDer().getElemento());
				} else {
					System.out.println("Primos hermanos: No tiene primos hermanos");
				}
			}	
			else {
				System.out.print("Tio: No tiene tio");
				if (elemento == raiz.getElemento())
					System.out.print(" (Es la raíz del arbol)");
				System.out.println();
				System.out.print("Primos hermanos: No tiene primos hermanos");
				if (elemento == raiz.getElemento())
					System.out.print(" (Es la raíz del arbol)");
				System.out.println();
			}
		} else
			System.out.println("El elemento no se encuentra en el árbol.");
	}
}