package dominio;

public class GrafoBipartito<T extends Comparable<T>> extends Grafo<T>{
	
	private Lista<Vertice<T>> conjunto1;
	private Lista<Vertice<T>> conjunto2;
	
	public GrafoBipartito() {
		conjunto1= new Lista<Vertice<T>>();
		conjunto2= new Lista<Vertice<T>>();
	}

	public Lista<Vertice<T>> getListaB() {
		return conjunto2;
	}

	public void setListaB(Lista<Vertice<T>> listaB) {
		this.conjunto2 = listaB;
	}
	
	public void agregarVertice(T vertice, int conjunto) {
		if (retornaVertice(vertice)==null) {
			Vertice<T> nodoGrafo = new Vertice<T>(vertice);
			listaVertices.agregar(nodoGrafo, 0);
			if(conjunto==1) {
				conjunto1.agregar(nodoGrafo,0);
			}
			else if(conjunto==2) {
				conjunto2.agregar(nodoGrafo,0);
			}
			
		} else {
			System.out.println("El elemento " + vertice + " ya existe en el grafo");
		}
		
	}
	
	public void agregarArista(T vertice, T Adyacente, int peso) {
		if (vertice.equals(Adyacente)) {
			System.out.println("Las aristas entre el mismo vertice no están permitidas");
		} else {
			if(retornaVertice(vertice)!=null && retornaVertice(Adyacente)!=null) {
				Vertice<T> vInicial=new Vertice<T>(vertice);
				Vertice<T> vFinal= new Vertice<T>(Adyacente);
				if(buscarConjunto(vertice)) { //true: conjunto derecho
					vInicial = retornaVerticeCon1(vertice);
					vFinal = retornaVerticeCon2(Adyacente);
				}
				else {
					vInicial = retornaVerticeCon2(vertice);
					vFinal = retornaVerticeCon1(Adyacente);
				}
				if (vInicial != null && vFinal != null) {
					if (!existeArista(vInicial, vFinal)) {
						vInicial.setListaNodos(vFinal,peso);
						vFinal.setListaNodos(vInicial,peso);
					}
					else {
						System.out.println("Ya existe una arista entre "+vertice+" y "+Adyacente);
					}
					
				} else {
					System.out.println("No se puede generar una arista, los vertices se encuentran en el mismo conjunto.");
				}
			}
			else {
				System.out.println("¡Error! Alguno de los vertices no existe");
			}
			
		}	
			
	}
	public boolean buscarConjunto(T vertice) {
		Vertice<T> vertCon2 = retornaVerticeCon2(vertice);
		if(vertCon2!=null) {
			return false;
		}
		return true;
	}
	
	public Vertice<T> retornaVerticeCon2(T vertice) {
		NodoLista<Vertice<T>> aux = conjunto2.getCabeza();
		Vertice<T> v = null;
		while (aux != null) {
			if (aux.getDato().getElemento().equals(vertice)) {
				v = aux.getDato();
				aux = null;
			} else {
				aux = aux.getSiguiente();
			}
		}
		return v;
	}
	public Vertice<T> retornaVerticeCon1(T vertice) {
		NodoLista<Vertice<T>> aux = conjunto1.getCabeza();
		Vertice<T> v = null;
		while (aux != null) {
			if (aux.getDato().getElemento().equals(vertice)) {
				v = aux.getDato();
				aux = null;
			} else {
				aux = aux.getSiguiente();
			}
		}
		return v;
	}
	public void mostrarConjuntos() {
		System.out.println("Conjunto 1: ");
		NodoLista<Vertice<T>> aux = conjunto1.getCabeza();
		System.out.print("   ");
		while (aux != null) {
			System.out.print(aux.getDato().getElemento() + "  ");
			aux = aux.getSiguiente();
		}
		System.out.println();
		System.out.println("Conjunto 2: ");
		NodoLista<Vertice<T>> aux2 = conjunto2.getCabeza();
		System.out.print("   ");
		while (aux2 != null) {
			System.out.print(aux2.getDato().getElemento() + "  ");
			aux2 = aux2.getSiguiente();
		}
		System.out.println();
		
	}
	public void complementoGrafo() {
		GrafoBipartito<T> complemento= new GrafoBipartito<T>();
		NodoLista<Vertice<T>> aux1= listaVertices.getCabeza();
		NodoLista<Vertice<T>> aux2= new NodoLista<Vertice<T>>();
		//Agregar los vertices al grafo Complemento
		NodoLista<Vertice<T>> temp1= conjunto1.getCabeza();
		NodoLista<Vertice<T>> temp2= conjunto2.getCabeza();
		while(temp1!=null) {
			complemento.agregarVertice(aux1.getDato().getElemento(),1);
			temp1=temp1.getSiguiente();
		}
		while(temp2!=null) {
			complemento.agregarVertice(aux1.getDato().getElemento(),2);
			temp2=temp2.getSiguiente();
		}
		while(aux1!=null) {
			Vertice<T> verticeInicial= aux1.getDato();
			aux2=listaVertices.getCabeza();
			while(aux2!=null) {
				if(aux1!=aux2){
					Vertice <T> verticeFinal=aux2.getDato();
					if(!existeArista(verticeInicial, verticeFinal)) {
						complemento.agregarArista(verticeInicial.getElemento(), verticeFinal.getElemento(),0);
					}
					
				}
				aux2=aux2.getSiguiente();
				
			}
			aux1=aux1.getSiguiente();
		}
		
		complemento.imprimirVerticesGrafo();
		complemento.mostrarAdyacencias();
		
	}

}
