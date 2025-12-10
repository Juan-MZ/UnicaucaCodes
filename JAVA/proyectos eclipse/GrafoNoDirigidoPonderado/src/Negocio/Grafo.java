package Negocio;

public class Grafo<T> {
	private Lista<NodoGrafo> vertices;
	public Grafo() {
		vertices = new Lista<NodoGrafo>();
	}
	public Lista<NodoGrafo> getVertices(){
		return vertices;
	}
	//verificar la existencia de un vertice
	
	private NodoGrafo<T> retornarNodo(T elemento){
		NodoGrafo<T> nodoTemp = null;
		for (int i = 0; i <vertices.getTamanio() ; i++) {
			nodoTemp= vertices.getElemento(i);
			if(nodoTemp.getElemento().equals(elemento))
				return nodoTemp;
		}
		return null;
	}
	public boolean verticeExiste(T elemento) {
		if(retornarNodo(elemento)!=null)
			return true;
		else
			return false;
	}
	//agregar vertices y aristas
	public void agregarVertice(T vertice) {
		//cambio para verificar si un vertice existe
		if (!verticeExiste(vertice)) {
			NodoGrafo nVertice = new NodoGrafo(vertice);
			this.getVertices().Agregar(nVertice);
		}
		else {
			System.out.println("El vertice "+ vertice+" ya existe.");
		}
	}
	//verificamos si existe una arista en el grafo
	public boolean aristaExiste(T verticeI, T verticeF){
		if(verticeExiste(verticeF)&&verticeExiste(verticeF)){
			NodoGrafo<T> nodoTemp = retornarNodo(verticeI);
			for (int i = 0; i < nodoTemp.getAdyacencias().getTamanio(); i++) {
				if(nodoTemp.getAdyacencias().getElemento(i).getElemento().equals(verticeF)){
					return true;
				}
			}
			return false;
		}else
			return false;
	}
	public void agregarArista(T verticeI, T verticeF, int coste) {
		//eVi= exite vertice inical; eVf= exite vertice final
		boolean eVi,eVf;
		NodoGrafo<T> nodoI=null, nodoF=null, nodoTemp=null;
		eVi=verticeExiste(verticeI);
		eVf=verticeExiste(verticeF);
		if (eVi && eVf) {
			if(coste>0) {
				if(!aristaExiste(verticeI, verticeF)){
					for(int i=0; i<vertices.getTamanio();i++) {
						nodoTemp=vertices.getElemento(i);
						if(nodoTemp.getElemento().equals(verticeI)) {
							nodoI=nodoTemp;
						}
						if(nodoTemp.getElemento().equals(verticeF)) {
							nodoF=nodoTemp;
						}
						if(nodoI!=null && nodoF!=null)
							break;
					}
					if(nodoI.equals(nodoF)){
							System.out.println("No se permiten aristas al mismo vertice o Bucles. Arista: "+nodoI.getElemento()+" - "+nodoF.getElemento()+" Descartada.");
					}else{
							nodoI.addAdyacencias(nodoF,coste);
							nodoF.addAdyacencias(nodoI,coste);
						}
				}else{
					System.out.println("La arista "+verticeI.toString()+" - "+verticeF.toString()+ " ya existe");
				}
			}
			else
				System.out.println("La funcion de coste de la arista "+verticeI.toString()+" - "+verticeF.toString()+" no puede ser 0 o negativa");
		}
		else {
			if(!eVi && !eVf)
				System.out.println("El vertice "+verticeI+" y "+ verticeF+" no existen.");
			else if (!eVi)
				System.out.println("El vertice "+verticeI+" no existe.");
			else 
				System.out.println("El vertice "+verticeF+" no existe."); 
		}
	}
	
	public void verticesAdyacencias() {
	  System.out.println("Grafo");
	  System.out.println("Vertices y adyacencias");
	  NodoLista<NodoGrafo> aux = vertices.getCabeza();
	  while(aux!=null) {
		  System.out.print(aux.getDato().getElemento()+" - ");//mostrando vertices
		  aux.getDato().mostrarAdyacencias();
		  aux=aux.getSiguiente();
	  }
  }
}
