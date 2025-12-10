package dominio;
import java.lang.System;
import java.util.ArrayList;

public class Grafo<T extends Comparable<T>> {
	// Atributos
	protected Lista<Vertice<T>> listaVertices;

	// Constructores
	public Grafo() {
		listaVertices = new Lista<Vertice<T>>();
	}

	// Métodos getters and setter
	public Lista<Vertice<T>> getListaVertices() {
		return listaVertices;
	}

	public void setListaVertices(Lista<Vertice<T>> listaVertices) {
		this.listaVertices = listaVertices;
	}

	
	/*public void agregarArista(T vertice, T Adyacente) {
		if (vertice == Adyacente) {
			System.out.println("No se admiten bucles");
		} else {
			Vertice<T> vInicial = retornaVertice(vertice);
			Vertice<T> vFinal = retornaVertice(Adyacente);
			if (!existeArista(vInicial, vFinal)) {
				if (vInicial != null && vFinal != null) {
					vInicial.setListaNodos(vFinal);
					// vFinal.setListaNodos(vInicial);
				} else
					System.out.println("EL vertice inicial o final no existen");
			}
			else {
				System.out.println("Ya existe una arista entre "+vertice+" y"+Adyacente);
			}
		}
	}*/

	// buscar un y retornar un nodo del grafo
	protected Vertice<T> retornaVertice(T vertice) {
		NodoLista<Vertice<T>> aux = listaVertices.getCabeza();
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
	
	//Obtiene los vertices adyacentes a un vertice en específico
	public void adyacenciasVertice(T vertice) {
		Vertice<T> v = retornaVertice(vertice);
		if (v != null) {
			System.out.println("Nodos Adyacentes a " + v.getElemento());
			v.mostrarListaAdyacentes();
		} else {
			System.out.println("El vertice no existe.");
		}
	}

	//Muesta todos los vertices de un grafo
	public void mostrarverticesGrafo() {

		NodoLista<Vertice<T>> aux = listaVertices.getCabeza();
		System.out.print("   ");
		while (aux != null) {
			System.out.print(aux.getDato().getElemento() + "  ");
			aux = aux.getSiguiente();
		}
		System.out.println();

	}
	//Muesta todos los vertices de un grafo de manera formal
	public void imprimirVerticesGrafo() {
		System.out.print("Vertices={ ");
		NodoLista<Vertice<T>> aux = listaVertices.getCabeza();
		while (aux != null) {
			System.out.print(aux.getDato().getElemento() + " ");
			aux = aux.getSiguiente();
		}
		System.out.print("}\n");
	}
	//Muestra las aristas de un grafo de manera formal
	public void mostrarAdyacencias() {
		NodoLista<Vertice<T>> aux = listaVertices.getCabeza();
		int cont = 0;
		System.out.print("Aristas={ ");
		while (aux != null) {
			if (cont % 2 == 0) {
				System.out.print(aux.getDato().aristasAdyacencia());
			} else {
				System.out.print("\n" + aux.getDato().aristasAdyacencia());
			}
			cont++;
			aux = aux.getSiguiente();
			if (aux == null) {
				System.out.print("}\n");
			}
		}
	}

	//Mostrar en forma de Lista de Adyacencia
	public void mostrarListaAdyacencia() {
		System.out.println("La lista de Adyacencias del grafo es: ");
		NodoLista<Vertice<T>> aux= listaVertices.getCabeza();
		
		while(aux!=null) {
			System.out.print(aux.getDato().getElemento()+"→");
			aux.getDato().mostrarListaAdyacentes();
			System.out.println();
			System.out.println("↓");
			aux= aux.getSiguiente();
		}
		System.out.println();
		
	}

	protected boolean existeArista(Vertice<T> vInicial, Vertice<T> vFinal) {
		if (vInicial.estaEnLista(vFinal.getElemento()) == true) {
			return true;
		} else {
			return false;
		}
	}
	//Obtiene la matriz de adyacencias
	public int[][] matrizAdyacencias() {
		int[][] matrizAdy = new int[listaVertices.getTamanio()][listaVertices.getTamanio()];
		NodoLista<Vertice<T>> aux1 = listaVertices.getCabeza();
		Lista<Vertice<T>> listTemp = listaVertices;
		NodoLista<Vertice<T>> aux2 = new NodoLista<Vertice<T>>();
		for (int i = 0; i < matrizAdy.length; i++) {
			aux2 = listTemp.getCabeza();
			for (int j = 0; j < matrizAdy.length; j++) {
				if (existeArista(aux1.getDato(), aux2.getDato())) {
					matrizAdy[i][j] = 1;
				} else {
					matrizAdy[i][j] = 0;
				}
				aux2 = aux2.getSiguiente();
			}
			aux1 = aux1.getSiguiente();
		}
		return matrizAdy;
	}
	public void matrizAdy() {
		String [][] matrizAdy = new String [listaVertices.getTamanio()][listaVertices.getTamanio()];
		NodoLista<Vertice<T>> aux1 = listaVertices.getCabeza();
		Lista<Vertice<T>> listTemp = listaVertices;
		NodoLista<Vertice<T>> aux2 = new NodoLista<Vertice<T>>();
		for (int i = 0; i < matrizAdy.length; i++) {
			aux2 = listTemp.getCabeza();
			for (int j = 0; j < matrizAdy.length; j++) {
				if(i==j) {
					matrizAdy[i][j] = "0";
				}
				else {
					if (existeArista(aux1.getDato(), aux2.getDato())) {
						matrizAdy[i][j] = Integer.toString((pesoArista(aux1.getDato(),aux2.getDato())));
					} else {
						matrizAdy[i][j] = "∞";
					}
				}			
				aux2 = aux2.getSiguiente();
			}
			aux1 = aux1.getSiguiente();
		}
		imprimirMatriz(matrizAdy);
	}
	
	private void imprimirMatriz(String [][] matriz) {
		NodoLista<Vertice<T>> aux1 = listaVertices.getCabeza();
		System.out.println("La matriz de adyacencias del grafo es: ");
		mostrarverticesGrafo();
		for (int i = 0; i < matriz.length; i++) {
			System.out.print(aux1.getDato().getElemento()+"  ");
			for (int j = 0; j < matriz.length; j++) {
				System.out.print(matriz[i][j] + "  ");
			}
			System.out.println();
			aux1=aux1.getSiguiente();
		}
		System.out.println();
	}
	//obtiene el recorrido en profundidad
	public void profundidad(T elemento) {
		Vertice<T> element = retornaVertice(elemento);
		if (element != null) {
			if (element.existenAdyacencias()) {
				ArrayList<Vertice<T>> verVisitados = new ArrayList<Vertice<T>>();
				NodoLista<Vertice<T>> inicial = listaVertices.getCabeza();
				for (int i = 0; i < listaVertices.getTamanio(); i++) {
					if (elemento.compareTo(inicial.getDato().getElemento()) == 0) {
						break;
					}
					inicial = inicial.getSiguiente();
				}
				profundidad(verVisitados, inicial, null);
				System.out.println("\nVERTICE INICIAL: " + elemento);
				mostrarAmplitud(verVisitados);
			} else {
				System.out.println("No existen adyacencias");
			}
		} else {
			System.out.println("No existe el vertice " + elemento + " en el grafo");
		}
	}

	private void profundidad(ArrayList<Vertice<T>> listaV, NodoLista<Vertice<T>> inicial, Vertice<T> anterior) {
		if (inicial != null) {
			if (listaV.size() == 0) {
				listaV.add(inicial.getDato());
				profundidad(listaV, inicial.getDato().getListaNodos().getCabeza(), inicial.getDato());
			} else {
				if (!existeEnLista(listaV, inicial.getDato().getElemento())) {
					listaV.add(anterior);
					listaV.add(inicial.getDato());
					profundidad(listaV, inicial.getDato().getListaNodos().getCabeza(), inicial.getDato());
				}
			}
			profundidad(listaV, inicial.getSiguiente(), anterior);
		}
	}

	private void mostrarAmplitud(ArrayList<Vertice<T>> list) {
		System.out.println("RECORRIDO EN PROFUNDIDAD:");
		for (int i = 1; i < list.size(); i++) {
			if (i == list.size() - 2) {
				System.out.print("(" + list.get(i).getElemento() + "->" + list.get(i + 1).getElemento() + ")");
			} else if (i % 2 == 1) {
				System.out.print("(" + list.get(i).getElemento() + "->" + list.get(i + 1).getElemento() + "),");
			}
		}
	}

	private boolean existeEnLista(ArrayList<Vertice<T>> lista, T elemento) {
		for (int i = 0; i < lista.size(); i++) {
			if (elemento.compareTo(lista.get(i).getElemento()) == 0) {
				return true;
			}
		}
		return false;
	}
	

	//Obtiene el peso de una arista
	private int pesoArista(Vertice <T>vInicial, Vertice<T> vFinal) {
		Lista<Vertice<T>> listaAdyacentes= vInicial.getListaNodos();
		NodoLista<Vertice<T>> aux= listaAdyacentes.getCabeza();
		while(aux!=null) {
			if(aux.getDato()==vFinal) {
				return aux.getPeso();
			}
			aux=aux.getSiguiente();
		}
		return -1;
	}
	public void verificar_subGrafo(Grafo<T> subGrafo) {
		if(estanContenidosVertices(subGrafo.listaVertices) && estanContenidasAristas(subGrafo.listaVertices)) {
			System.out.println("El grafo ingresado es SUBGRAFO del grafo principal");
		}
		else {
			System.out.println("El grafo ingresado NO es SUBGRAFO del grafo principal");
		}
	}
	private boolean estanContenidosVertices(Lista<Vertice<T>> lisVertices) {
		NodoLista<Vertice<T>> aux= lisVertices.getCabeza();
		while(aux!=null){
			if(!estaEnVertices(aux.getDato())) {
				return false;
			}
			aux=aux.getSiguiente();
		}
		return true;
	}
	private boolean estaEnVertices(Vertice<T> vertice) {
		NodoLista<Vertice<T>> aux= listaVertices.getCabeza();
		while(aux!=null) {
			if(aux.getDato().getElemento().equals(vertice.getElemento())) {
				return true;
			}
			aux=aux.getSiguiente();
		}
		return false;
	}

	private boolean estanContenidasAristas(Lista<Vertice<T>> lisVertices) {
		ArrayList<String> adyacenciasPrincipal= enlistarAristas(listaVertices);
		ArrayList<String> adyacenciasSubGrafo= enlistarAristas(lisVertices);
		for (int i = 0; i < adyacenciasSubGrafo.size(); i++) {
			if(!adyacenciasPrincipal.contains(adyacenciasSubGrafo.get(i))) {
				return false;
			}
		}
		return true;
	}
	private ArrayList<String> enlistarAristas(Lista<Vertice<T>> listaVert){
		NodoLista<Vertice<T>> aux = listaVert.getCabeza();
		ArrayList<String> adyacencias= new ArrayList<String>();
		while (aux != null) {
			String[] adyacentes= aux.getDato().verticesAdyacentes();
			for (int i = 0; i < adyacentes.length; i++) {
				adyacencias.add(adyacentes[i]);
			}
			aux = aux.getSiguiente();
		}
		return adyacencias;
	}
	public void matrizCaminosLongN(int n) {
		int[][] resultado=calcularMatrizResultado(n);
		System.out.println("Matriz Adyacencias");
		mostrarMatriz(matrizAdyacencias());
		System.out.println("Matriz de Caminos de Longitud n");
		mostrarMatriz(resultado);
	}
	private int[][] calcularMatrizResultado(int n) {
		int[][] matrizAdy= matrizAdyacencias();
		int[][] matrizResul= matrizAdy;
		ArrayList<int[][]> nuevo= new ArrayList<int[][]>();
		ArrayList<int[][]> matrices= obtenerMatricesM_N(n, matrizAdy, matrizAdy, nuevo);
		for (int i = 0; i < matrices.size(); i++) {
			matrizResul=sumarMatrices(matrizResul, matrices.get(i));
		}
		return matrizResul;
	}
	private int[][] sumarMatrices(int[][] matrizA, int[][] matrizB) {
		int[][] matrizResultado= new int[matrizA.length][matrizB.length];
		for (int i = 0; i < matrizA.length; i++) {
			for (int j = 0; j < matrizA.length; j++) {
				matrizResultado[i][j]= matrizA[i][j]+matrizB[i][j];
			}
		}
		return matrizResultado;
	}
	private ArrayList<int[][]> obtenerMatricesM_N(int n, int[][] matrizA, int[][] matrizB, ArrayList<int[][]> matrices) {
		if(n==1) {
			return matrices;
		}
		else {
			int [][] resul= multiplicarMatrices(matrizA, matrizB);
			matrices.add(resul);
			return obtenerMatricesM_N(n-1, matrizA, resul, matrices);
		}
	}
	private int[][] multiplicarMatrices(int[][] matrizA, int[][] matrizB){
		int[][] matrizResultado= new int[matrizA.length][matrizB.length];
		for (int i = 0; i < matrizA.length; i++) {
			for (int j = 0; j < matrizA.length; j++) {
				for (int k = 0; k < matrizA.length; k++) {
					matrizResultado[i][j]+=matrizA[i][k]*matrizB[k][j];
				}
			}
		}
		return matrizResultado;
	}
	private void mostrarMatriz(int [][] matriz) {
		NodoLista<Vertice<T>> aux1 = listaVertices.getCabeza();
		mostrarverticesGrafo();
		for (int i = 0; i < matriz.length; i++) {
			System.out.print(aux1.getDato().getElemento()+"  ");
			for (int j = 0; j < matriz.length; j++) {
				System.out.print(matriz[i][j] + "  ");
			}
			System.out.println();
			aux1=aux1.getSiguiente();
		}
		System.out.println();
	}
	public int[][] matrizPonderados() {
		int [][] matrizAdy = new int [listaVertices.getTamanio()][listaVertices.getTamanio()];
		NodoLista<Vertice<T>> aux1 = listaVertices.getCabeza();
		Lista<Vertice<T>> listTemp = listaVertices;
		NodoLista<Vertice<T>> aux2 = new NodoLista<Vertice<T>>();
		for (int i = 0; i < matrizAdy.length; i++) {
			aux2 = listTemp.getCabeza();
			for (int j = 0; j < matrizAdy.length; j++) {
					if (existeArista(aux1.getDato(), aux2.getDato())) {
						matrizAdy[i][j] =pesoArista(aux1.getDato(),aux2.getDato());
					} else {
						matrizAdy[i][j] = 0;
					}	
				aux2 = aux2.getSiguiente();
			}
			aux1 = aux1.getSiguiente();
		}
		return matrizAdy;
	}

	public void algoritmoPrim(T vInicial) {
	
		Vertice<T> inicial= retornaVertice(vInicial);
		if(inicial!=null) {
			GrafoNoDirigido<T> grafoPrim= new GrafoNoDirigido<T>();
			int[][] matrizAdy= matrizPonderados();
			int[][] matrizPrim= new int[matrizAdy.length][matrizAdy.length];
			int fila= listaVertices.indexOf(inicial);
			ArrayList<Integer> columnasVisitadas= new ArrayList<Integer>();
			ArrayList<Integer> FilasVisitadas= new ArrayList<Integer>();
			prim(fila, columnasVisitadas, matrizAdy, matrizPrim,FilasVisitadas);
			//Agregar los Vertices
			for (int i = 0; i < matrizPrim.length; i++) {
				Vertice<T> nuevo= listaVertices.devolverNodo(i).getDato();
				grafoPrim.agregarVertice(nuevo.getElemento());
			}
			//Agregar las Aristas
			for (int i = 0; i < matrizPrim.length; i++) {
				for (int j = 0; j < matrizPrim.length; j++) {
					if(matrizPrim[i][j]>0) {
						Vertice<T> vInic= listaVertices.devolverNodo(i).getDato();
						Vertice<T> vFina= listaVertices.devolverNodo(j).getDato();
						grafoPrim.agregarArista(vInic.getElemento(), vFina.getElemento(), matrizPrim[i][j]);
					}
				}
			}
			grafoPrim.imprimirVerticesGrafo();;
			grafoPrim.mostrarAdyacencias();
			grafoPrim.matrizAdy();
		
		}
		else {
			System.out.println("El vertice inicial ingresado no existe en el grafo");
		}
		
		
	}
	private void prim(int fila, ArrayList<Integer>visitados,int[][] matrizAdy, int[][] matrizPrim, ArrayList<Integer> filasV) {
		if(visitados.size()<matrizAdy.length-1) {
			int[] pesos= new int[matrizAdy.length];
			for (int i = 0; i < matrizAdy.length; i++) {
				pesos[i]=matrizAdy[fila][i];
			}
			
			int posMenor=Integer.MAX_VALUE;
			int menor=Integer.MAX_VALUE; 
			for (int i = 0; i < pesos.length; i++) {
				if(pesos[i]>0) {
					if(pesos[i]<menor && !visitados.contains(i)) {
						menor=pesos[i];
						posMenor=i;
					}
				}
			}
			int menorVis=Integer.MAX_VALUE;
			int posMenorVis=Integer.MAX_VALUE;
			int filaMenorVis=Integer.MAX_VALUE;
			int [] temp= new int[pesos.length];
			for (int i = 0; i < filasV.size(); i++) {
				for (int j = 0; j < temp.length; j++) {
					temp[j]=matrizAdy[filasV.get(i)][j];
					if(temp[j]>0) {
						if(temp[j]<menorVis) {
							menorVis=temp[j];
							posMenorVis=j;
							filaMenorVis=filasV.get(i);
						}
					}
				}
			}
			if(menorVis<menor) {
				menor=menorVis;
				posMenor=posMenorVis;
				fila=filaMenorVis;
			}
			visitados.add(posMenor);
			filasV.add(fila);
			matrizPrim[fila][posMenor]=menor;
			matrizAdy[fila][posMenor]=0;
			matrizAdy[posMenor][fila]=0;
			prim(posMenor, visitados,matrizAdy,matrizPrim,filasV);
		}
	}
	public void anchura(T verticeInicial) {
		
		Vertice<T> inicial=new Vertice<T>(verticeInicial);
		if (estaEnVertices(inicial)) {
			ArrayList<Vertice<T>> verVisitados = new ArrayList<Vertice<T>>();
			NodoLista<Vertice<T>> elemento= getListaVertices().getCabeza();
			for (int i = 0; i < listaVertices.getTamanio(); i++) {
				if(verticeInicial.compareTo(elemento.getDato().getElemento()) == 0) {
					break;
				}
				elemento = elemento.getSiguiente();
			}
			anchura(verVisitados,elemento);
			anchura(verVisitados,getListaVertices().getCabeza());
			for (int i = 0; i < verVisitados.size(); i++) {
				System.out.print(verVisitados.get(i).getElemento()+" ");			}
		}
		
	}
	private void anchura(ArrayList<Vertice<T>> listaV, NodoLista<Vertice<T>> inicial) {

		if (inicial != null) {
			if (listaV.size() == 0) {
				listaV.add(inicial.getDato());
				anchura(listaV, inicial.getDato().getListaNodos().getCabeza());
			} else {
				NodoLista<Vertice<T>> aux = inicial.getDato().getListaNodos().getCabeza();
				do {
					if (!listaV.contains(inicial.getDato())) {

						listaV.add(inicial.getDato());
						
					}
					aux=aux.getSiguiente();
				} while (aux != null);
			}
			anchura(listaV, inicial.getSiguiente());
		}
	}
	public void dijkstra(T vInicial) {
		int [][]mPesos= matrizPonderados();
		int n=listaVertices.getTamanio();
		
		Vertice<T> inicial= retornaVertice(vInicial);
		int posInicial=listaVertices.indexOf(inicial);
		
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				if(mPesos[i][j]==0) {
					mPesos[i][j]=12222222;
				}
			}
		}
		
		int[] ultimo= new int[n];
		int[] d= new int[n];
		boolean [] f= new boolean[n];
		
		for (int i = 0; i < n; i++) {
			f[i]=false;
			d[i]=mPesos[posInicial][i];
			ultimo[i]=posInicial;
		}
		
		f[posInicial]=true;
		d[posInicial]=0;
	
		for (int i = 0; i < n; i++) {
			int v=minimo(d,f);
			f[v]=true;
			for (int w = 0; w < n; w++) {
				if(!f[w]) {
					if(d[w]>(d[v]+mPesos[v][w])) {
						d[w]=d[v]+mPesos[v][w];
						ultimo[w]=v;
						
					}
				}
			}
		}
		
		for (int i = 0; i < n; i++) {
			Vertice<T> vFinal= listaVertices.devolverNodo(i).getDato();
			System.out.println("Peso a "+ vFinal.getElemento() +": "+d[i]);
		}
		
		
	}

	public int minimo(int[] d,boolean[] f) {
		int mx= 12222222;
		int v=0;
		for (int i = 0; i < d.length; i++) {
			if(!f[i] && d[i]<=mx) {
				mx=d[i];
				v=i;
			}
		}
		return v;
	}
	public void recuperaCamino(int v,int [] ultimo, int ini) {
		 
		int anterior=ultimo[v];
		if(v!=ini) {
			recuperaCamino(anterior,ultimo,ini);
			System.out.print("->"+listaVertices.devolverNodo(v).getDato().getElemento());
		}
		else {
			System.out.print(listaVertices.devolverNodo(ini).getDato().getElemento());
		}
		
	}
	public void dijkstra(T vInicial,T fin) {
		int [][]mPesos= matrizPonderados();
		int n=listaVertices.getTamanio();
		Vertice<T> inicial= retornaVertice(vInicial);
		int posInicial=listaVertices.indexOf(inicial);
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				if(mPesos[i][j]==0) {
					mPesos[i][j]=12222222;
				}
			}
		}
		int[] ultimo= new int[n];
		int[] d= new int[n];
		boolean [] f= new boolean[n];
		for (int i = 0; i < n; i++) {
			f[i]=false;
			d[i]=mPesos[posInicial][i];
			ultimo[i]=posInicial;
		}
		
		f[posInicial]=true;
		d[posInicial]=0;
		for (int i = 0; i < n; i++) {
			int v=minimo(d,f);
			f[v]=true;
			for (int w = 0; w < n; w++) {
				if(!f[w]) {
					if(d[w]>(d[v]+mPesos[v][w])) {
						d[w]=d[v]+mPesos[v][w];
						ultimo[w]=v;
					}
				}
			}
		}
		
		int posFin=listaVertices.indexOf(retornaVertice(fin));
		recuperaCamino(posFin, ultimo, posInicial);
		System.out.println();
		for (int i = 0; i < n; i++) {
			Vertice<T> vFinal= listaVertices.devolverNodo(i).getDato();
			System.out.println("Peso a "+ vFinal.getElemento() +": "+d[i]);
		}
		
		
	}
	

	
}// Fin clase Grafo
