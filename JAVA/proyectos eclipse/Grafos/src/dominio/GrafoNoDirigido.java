package dominio;

public class GrafoNoDirigido<T extends Comparable<T>> extends Grafo<T>{

	public void agregarVertice(T vertice) {
		if (retornaVertice(vertice) == null) {
			Vertice<T> nodoGrafo = new Vertice<T>(vertice);
			listaVertices.agregar(nodoGrafo,0);
		} else {
			System.out.println("El elemento " + vertice + " ya existe en el grafo");
		}
	}
	public void agregarArista(T vertice, T Adyacente, int peso) {
		if (vertice == Adyacente) {
			System.out.println("Las aristas entre el mismo vertice no están permitidas");
		} else {
			Vertice<T> vInicial = retornaVertice(vertice);
			Vertice<T> vFinal = retornaVertice(Adyacente);
			if (!existeArista(vInicial, vFinal)) {
				if (vInicial != null && vFinal != null) {
					vInicial.setListaNodos(vFinal, peso);
					vFinal.setListaNodos(vInicial, peso);
				} else
					System.out.println("El vertice inicial o final no existen");
			}
			else {
				System.out.println("Ya existe una arista entre "+vertice+" y"+Adyacente);
			}
		}
	}
	public void complementoGrafo() {
		GrafoNoDirigido<T> complemento= new GrafoNoDirigido<T>();
		NodoLista<Vertice<T>> aux1= listaVertices.getCabeza();
		NodoLista<Vertice<T>> aux2= new NodoLista<Vertice<T>>();
		//Agregar los vertices al grafo Complemento
		while(aux1!=null) {
			complemento.agregarVertice(aux1.getDato().getElemento());
			aux1=aux1.getSiguiente();
		}
		aux1=listaVertices.getCabeza();
		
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
