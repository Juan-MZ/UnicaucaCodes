package dominio;

public class Vertice<T extends Comparable<T>> {
	// Atributos
	private Lista<Vertice<T>> listaAdyacentes;
	private T elemento;

	// Constructores
	public Vertice() {
		this.listaAdyacentes = new Lista<Vertice<T>>();
	}
	public Vertice(T elemento) {
		this.listaAdyacentes = new Lista<Vertice<T>>();
		this.elemento = elemento;
	}
	//Setters y Getter

	public Lista<Vertice<T>> getListaNodos() {
		return listaAdyacentes;
	}

	public void setListaNodos(Vertice<T> grafoAdyacente, int peso) {
		listaAdyacentes.agregar(grafoAdyacente, peso);
	}

	public T getElemento() {
		return elemento;
	}

	public void setElemento(T elemento) {
		this.elemento = elemento;
	}
	
	public void mostrarListaAdyacentes(){
        NodoLista<Vertice<T>> aux =  listaAdyacentes.getCabeza();
         while(aux!=null){
            System.out.print(aux.getDato().getElemento()+"→");//mostramos el dato
            aux=aux.getSiguiente();
        } 
    }
	public String aristasAdyacencia() {
		NodoLista<Vertice<T>> aux =  listaAdyacentes.getCabeza();
        String resultado="";
		while(aux!=null){
           resultado+="("+elemento+","+aux.getDato().getElemento()+") ";
           aux=aux.getSiguiente();
       }
		return resultado;
	}
	public String[] verticesAdyacentes() {
		NodoLista<Vertice<T>> aux =  listaAdyacentes.getCabeza();
        String [] resultado=new String[listaAdyacentes.getTamanio()];
        int cont=0;
		while(aux!=null){
           resultado[cont]="("+elemento+","+aux.getDato().getElemento()+")";
           aux=aux.getSiguiente();
           cont++;
       }
		return resultado;
	}
    public boolean estaEnLista(T vertice){
        NodoLista<Vertice<T>> aux=listaAdyacentes.getCabeza();
         while(aux!=null){
            if (aux.getDato().getElemento()==vertice){
                return true;
            }
            aux=aux.getSiguiente();
             
        }  
        return false;
    }
    public boolean existenAdyacencias() {
    	if(listaAdyacentes.getCabeza()!=null) {
    		return true;
    	}
    	else {
    		return false;
    	}
    }
    public NodoLista<Vertice<T>> aristaMenorPeso() {
    	
    	if(!listaAdyacentes.estaVacia()) {
    		NodoLista<Vertice<T>> aux= listaAdyacentes.getCabeza();
    		NodoLista<Vertice<T>> menor= listaAdyacentes.getCabeza();
        	
        	while(aux!=null) {
        		if(aux.getPeso()<menor.getPeso()) {
        			menor=aux;
        		}
        		aux= aux.getSiguiente();
        	}
        	return menor;
    	}
    	return null;
    }
}// Fin clase NodoGrafo
