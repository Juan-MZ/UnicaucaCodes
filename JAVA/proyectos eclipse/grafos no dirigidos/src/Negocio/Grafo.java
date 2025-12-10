package Negocio;

public class Grafo<T> {
	private Lista<NodoGrafo> vertices;
	public Grafo() {
		vertices=new Lista<NodoGrafo>();
	}
	public Lista<NodoGrafo> getVertices(){
		return vertices;
	}
	public void agregarVertice(T vertice) {
		NodoGrafo nVertice=new NodoGrafo(vertice);
		this.getVertices().agregar(nVertice);
	}
	public void agregarArista(T verticeI,T verticeF) throws PosicionIlegalException {
		NodoGrafo<T> nodoI=null, nodoF=null, nodoTemp=null;
		
		for(int i=0;i<vertices.getTamanio();i++) {
			nodoTemp=vertices.getValor(i);
			if(nodoTemp.getElemento().equals(verticeI)) {
				nodoI=nodoTemp;
			}
			if(nodoTemp.getElemento().equals(verticeF)) {
				nodoF=nodoTemp;
			}
			if(nodoI!=null && nodoF!=null)
				break;
		}
		if(nodoI!=null && nodoF!=null) {
			if(nodoI.equals(nodoF)) {
				nodoI.addAdyacensias(nodoF);
			}else {
				nodoI.addAdyacensias(nodoF);
				nodoF.addAdyacensias(nodoI);
			}
		}else {
			if(nodoI==null && nodoF==null) 
				System.out.println("El vertice "+verticeI+" y "+verticeF+" no existen. Por tanto no se creo la arista ("+verticeI+","+verticeF+")");
			else if(nodoI==null)
				System.out.println("El vertice "+verticeI+" no existe. Por tanto no se puede crear la arista ("+verticeI+","+verticeF+")");
			else
				System.out.println("El vertice "+verticeF+" no existe. Por tanto no se puede crear la arista ("+verticeI+","+verticeF+")");
		}
	}
	public void verticesAdyacencias() {
		System.out.println("Grafo");
		System.out.println("Vertices y adyacencias");
		NodoLista<NodoGrafo> aux= vertices.getCabeza();
		while(aux!=null) {
			System.out.print(aux.getValor().getElemento()+" - ");
			aux.getValor().mostrarAdyacencias();
			aux=aux.getSiguiente();
		}
	}
	private boolean existeVertice(NodoGrafo<T> elemento, Lista<NodoGrafo> adyacencias) throws PosicionIlegalException {
		return existeVertice(elemento, 0, adyacencias);
	}
	private boolean existeVertice(NodoGrafo<T> elemento, int i, Lista<NodoGrafo> adyacencias) throws PosicionIlegalException {
		if (i<adyacencias.getTamanio()) {
			NodoGrafo<T> cabeza = adyacencias.getValor(i);
			if (cabeza.getElemento() == elemento.getElemento())
				return true;
			else
				return existeVertice(elemento, i+1, adyacencias);
		}
		return false;
	}
	private int[][] buscarAdyacencias(int tamanio) throws PosicionIlegalException {
		int[][] matriz = new int[vertices.getTamanio()][vertices.getTamanio()];
		if(vertices!=null) {
			for(int i=0;i<tamanio;i++) {
				for(int j=0;j<tamanio;j++) {
					if(existeVertice(vertices.getValor(j), vertices.getValor(i).getAdyacensias())) {
						matriz[i][j] = 1;
					} else {
						matriz[i][j]= 0;
					}
				}
			}
		}
		return matriz;
	}
	public void mostraAdyacencias() throws PosicionIlegalException {
		int[][] matriz = buscarAdyacencias(vertices.getTamanio());
		System.out.println("Matriz de adyacencias:");
		for(int i=0;i<vertices.getTamanio();i++) {
			for (int j = 0; j < vertices.getTamanio(); j++) {
				System.out.print("["+matriz[i][j]+"]");
				if(j==(vertices.getTamanio()-1))
					System.out.println("");
			}
		}
	}
	public void Escompleta() throws PosicionIlegalException {
        if (EsCompleta(buscarAdyacencias(vertices.getTamanio()))) {
            System.out.println("El grafo es completo");
        }
        else {
            System.out.println("El grafo no es completo");
        }
    }
    private boolean EsCompleta(int[][] matriz ) {
        for(int i=0;i<vertices.getTamanio();i++) {
            for (int j = 0; j < vertices.getTamanio(); j++) {
                if (j==i && matriz[i][j]==1) {
                    return false;
                }
                else if (i<(vertices.getTamanio()/2 )&& j>=(vertices.getTamanio()/2)  ) {
                    if (matriz[i][j]==0) {
                        return false;
                    }
                }
                else if (j<(vertices.getTamanio())/2 && i>=(vertices.getTamanio())/2 && matriz[i][j]==0) {
                    return false;
                }
            }
        }
        return true;
    }
}
