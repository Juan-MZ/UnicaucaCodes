package dominio;

public class Lista<T>{
	// Atributos
	private NodoLista<T> cabeza;
	private int tamanio;

	// Constructores
	public Lista() {
		cabeza = null;
		tamanio = 0;
	}

	// Métodos getters and setters
	public NodoLista<T> getCabeza() {
		return cabeza;
	}

	public void setCabeza(NodoLista<T> cabeza) {
		this.cabeza = cabeza;
	}

	public int getTamanio() {
		return tamanio;
	}

	public void setTamanio(int tamanio) {
		this.tamanio = tamanio;
	}

	// Otros métodos
	/*public void agregar(T valor) {
		NodoLista<T> nuevo = new NodoLista<T>();
		nuevo.setDato(valor);
		if (!esVacia()) {
			nuevo.setSiguiente(cabeza);
		}
		cabeza = nuevo;
		tamanio++;
	}*/

	@SuppressWarnings({ "unchecked", "rawtypes" })
	public boolean agregar(T valor, int peso) {
		NodoLista<T> nuevo = new NodoLista<T>();
		Vertice vNuevo = (Vertice) valor;
		nuevo.setDato(valor);
		nuevo.setPeso(peso);
		if (estaVacia()) {
			cabeza = nuevo;
			this.tamanio++;
			return true;
		} else {
			NodoLista<T> aux = cabeza;
			Vertice vAux = (Vertice) cabeza.getDato();
			if (vNuevo.getElemento().compareTo(vAux.getElemento()) < 0) {
				nuevo.setSiguiente(cabeza);
				cabeza = nuevo;
				this.tamanio++;
				return true;
			} else {
				NodoLista<T> anterior = null;
				while (aux.getSiguiente() != null) {
					if (vNuevo.getElemento().compareTo(vAux.getElemento()) > 0) {
						anterior = aux;
						aux = aux.getSiguiente();
						vAux = (Vertice) aux.getDato();
						if (vNuevo.getElemento().compareTo(vAux.getElemento()) < 0) {
							NodoLista<T> temp = anterior.getSiguiente();
							anterior.setSiguiente(nuevo);
							nuevo.setSiguiente(temp);
							this.tamanio++;
							return true;
						}
					} 
					
				}
				aux.setSiguiente(nuevo);
				nuevo.setSiguiente(null);
				this.tamanio++;
				return true;
			}
		}
	}
	
	public boolean estaVacia() {
		if (cabeza == null) {
			return true;
		} else {
			return false;
		}
	}

	public NodoLista<T> buscarPorPosicion(int posicion) {
		// NodoLista<Object> elemBuscado= new NodoLista<Object>(elemento);
		NodoLista<T> auxiliar = cabeza;
		for (int i = 0; i < tamanio; i++) {
			if (posicion == i) {
				return auxiliar;
			}
			auxiliar = auxiliar.getSiguiente();
		}
		return null;
	}

	public NodoLista<T> obtener(T elemento) {
		NodoLista<T> auxiliar = cabeza;
		// NodoLista<T> elemBuscar=new NodoLista<T>(elemento);
		for (int i = 0; i < tamanio; i++) {
			if (elemento.equals(auxiliar.getDato())) {
				return auxiliar;
			}
			auxiliar = auxiliar.getSiguiente();
		}
		return null;
	}

	public NodoLista<T> devolverNodo(int pos) {
		NodoLista<T> aux = cabeza;
		int cont = 0;

		if (pos < 0 || pos >= tamanio) {
			System.out.println("La posicion insertada no es correcta");
		} else {
			// recorremos
			while (aux != null) {
				if (pos == cont) {
					// Devuelvo aux, con esto salimos de la función
					return aux;
				}

				// Actualizo el siguiente
				aux = aux.getSiguiente();
				cont++;

			}
		}
		return aux;

	}

	 public int indexOf (T t){
		 
	       NodoLista<T> aux=cabeza;
	       if (estaVacia()){
	            return -1;
	       }else{
	           int contador=0;
	           boolean encontrado=false;
	            
	            //recorremos, cuando encontrado=true, sale del bucle
	           while(aux!=null && !encontrado){
	               if(t.equals(aux.getDato())){
	                   //Cambiamos a true
	                   encontrado=true;
	               }else{
	                    contador++;
	                    //actualizamos
	                    aux=aux.getSiguiente(); 
	               }
	           }
	           if(encontrado){
	                return contador;
	           }else{
	                //no se ha encontrado
	                return -1;
	           }
	       }
	    }

	

}// Fin clase Lista
