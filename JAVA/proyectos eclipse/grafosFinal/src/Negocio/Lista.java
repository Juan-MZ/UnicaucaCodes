package Negocio;

public class Lista<T> {

	/**
	 * * Primer elemento de la lista
	 */
	private NodoLista<T> cabeza;
	public NodoLista<T> getCabeza() {
		return cabeza;
	}

	public void setCabeza(NodoLista<T> cabeza) {
		this.cabeza = cabeza;
	}
	/**
	 * * Total de elementos de la lista
	 */
	private int tamanio;

	/**
	 * * Constructor por defecto
	 */
	public Lista() {
		cabeza = null;
		tamanio = 0;
	}

	/**
	 * * Devuelve el tamanio de la lista
	 *
	 *
	 * @return tamanio
	 */
	public int getTamanio() {
		return tamanio;
	}

	/**
	 * * Consulta si la lista esta vacia
	 *
	 *
	 * @return true cuando esta vacia , false cuando no
	 */
	public boolean esVacia() {
		if (cabeza == null) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * * Agrega un nuevo nodo al final de la lista
	 * 
	 *
	 * @param valor valor a agregar
	 */
	public void agregar(T valor) {
		NodoLista<T> nuevo = new NodoLista<T>();
		nuevo.setValor(valor);
		if (esVacia()) {
			cabeza = nuevo;
		} else {
			// agregar al final de la lista 
			NodoLista<T> aux = cabeza;
			while (aux.getSiguiente() != null) {
				aux = aux.getSiguiente();
			}
			aux.setSiguiente(nuevo);
		}
		tamanio++;
	}
	//grafo no dirigido ponderado
	public void agregar(T valor, int coste) {
		NodoLista<T> nuevo = new NodoLista<T>();
		nuevo.setValor(valor);
		nuevo.setCoste(coste);
		if (esVacia()) {
			cabeza = nuevo;
		} else {
			// agregar al final de la lista 
			NodoLista<T> aux = cabeza;
			while (aux.getSiguiente() != null) {
				aux = aux.getSiguiente();
			}
			aux.setSiguiente(nuevo);
		}
		tamanio++;
	}

	/**
	 * inserta un nuevo nodo en la lista
	 *
	 *
	 * @param valor valor a agregar
	 *
	 * @param pos posicion donde se insertara el nodo
	 *
	 * @throws PosicionIlegalException excepcion en caso que la posicion no
	 * exista
	 */
	public void insertar(T valor, int pos) throws PosicionIlegalException {
		if (pos >= 0 && pos <= tamanio) {
			NodoLista<T> nuevo = new NodoLista<T>();
			nuevo.setValor(valor);
			// el nodo a insertar esta al comienzo de la lista 
			if (pos == 0) {
				nuevo.setSiguiente(cabeza);
				cabeza = nuevo;

			} else {
				// El nodo a insertar va al final de la lista 
				if (pos == tamanio) {
					NodoLista<T> aux = cabeza;
					while (aux.getSiguiente() != null) {
						aux = aux.getSiguiente();
					}
					aux.setSiguiente(nuevo);
				} else {
					NodoLista<T> aux = cabeza;
					for (int i = 0; i <= pos - 2; i++) {
						aux = aux.getSiguiente();
					}
					NodoLista<T> siguiente = aux.getSiguiente();
					aux.setSiguiente(nuevo);
					nuevo.setSiguiente(siguiente);
				}
			}
			tamanio++;
		} else {
			throw new PosicionIlegalException();
		}
	}
	public int getPos(T elemento) throws PosicionIlegalException {
		for (int i = 0; i < tamanio; i++) {
			if(getValor(i).equals(elemento))
				return i;
		}
		return -1;
	}

	/*
	 * recorrer lista desde cabeza y luego desde final
	 */
	public void RecorrerListaCabeza() throws PosicionIlegalException {
		for (int i = 0; i < tamanio; i++) {
			System.out.println("Lista en la posicion " + i + " tiene como contenido: " + getValor(i));
		}
	}
	public boolean existeElemento(T elemento) throws PosicionIlegalException {
		for (int i = 0; i < tamanio; i++) {
			if(elemento==getValor(i))
				return true;
		}
		return false;
	}
	public void RecorrerListaFinal() throws PosicionIlegalException {
		for (int i = tamanio; tamanio >= 0; i--) {
			System.out.println("Lista en la posicion " + i + " tiene como contenido: " + getValor(i));
		}
	}
	public void ImprimirLista(Lista<T> lista) throws PosicionIlegalException {
        for (int i = 0; i < tamanio; i++) {
            System.out.print(getValor(i)+", ");
        }
    }
	/**
	 * Devuelve el valor de una determinada posicion
	 *
	 *
	 * @param pos posicion
	 *
	 * @return el valor de tipo T
	 *
	 * @throws PosicionIlegalException
	 */
	public T getValor(int pos) throws PosicionIlegalException {
		if (pos >= 0 && pos < tamanio) {
			T valor = null;
			if (pos == 0) {
				valor = cabeza.getValor();
				return valor;
			} else {
				NodoLista<T> aux = cabeza;
				for (int i = 0; i <= pos - 1; i++) {
					aux = aux.getSiguiente();
				}
				valor = aux.getValor();
			}
			return valor;
		} else {
			throw new PosicionIlegalException();
		}
	}
	public void setValor(int pos, T elemento) throws PosicionIlegalException {
		insertar(elemento, pos);
		remover(pos+1);
	}

	/**
	 * Elimina un nodo en una determinada posicion
	 *
	 *
	 * @param pos posicion
	 *
	 * @throws PosicionIlegalException
	 */
	public void remover(int pos) throws PosicionIlegalException {
		if (pos >= 0 && pos < tamanio) {
			if (pos == 0) {
				// El nodo a eliminar esta en la primera posicion 
				cabeza = cabeza.getSiguiente();
				tamanio--;
			} else {
				NodoLista<T> aux = cabeza;
				for (int i = 0; i <= pos - 2; i++) {
					aux = aux.getSiguiente();
				}
				NodoLista<T> prox = aux.getSiguiente();
				aux.setSiguiente(prox.getSiguiente());
				tamanio--;
			}
		} else {
			throw new PosicionIlegalException();
		}
	}
	/**
	 * Clear elimina todos los nodos de la lista
	 */
	public void limpiar() {
		cabeza = null;
		tamanio = 0;
	}
	public int determinarMayor() throws NumberFormatException, PosicionIlegalException {
		int mayor=((Integer) cabeza.getValor());
		for(int i=1;i<getTamanio();i++) {
			if(((Integer)getValor(i))>mayor) {
				mayor=((Integer)getValor(i));
			}
		}
		return mayor;
	}
	public void eliminarNodo(T elemento) throws PosicionIlegalException {
		for(int i=1;i<getTamanio();i++) {
			if(getValor(i).equals(elemento)) {
				NodoLista<T> aux = cabeza;
				for (int j = 0; j <= i - 2; i++) {
					aux = aux.getSiguiente();
				}
				NodoLista<T> prox = aux.getSiguiente();
				aux.setSiguiente(prox.getSiguiente());
				tamanio--;
			}
		}
	}
	public void mostrarLista() throws PosicionIlegalException {
		for (int i = 0; i < getTamanio(); i++) {
			System.out.print(getValor(i));
			if(i!=getTamanio()-1)
				System.out.print(", ");
		}
	}
}