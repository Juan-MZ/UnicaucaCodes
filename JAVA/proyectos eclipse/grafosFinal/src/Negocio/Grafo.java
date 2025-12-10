package Negocio;

import java.io.*;
import java.util.Scanner;

import Librerias.Consola;
import Librerias.Convertidor;

public class Grafo<T> {
	private Lista<NodoGrafo> vertices;
	private Lista<Lista<T>> aristas = new Lista<Lista<T>>();
	private int tipoGrafo;
	public Grafo() {
		vertices=new Lista<NodoGrafo>();
	}
	public Lista<NodoGrafo> getVertices(){
		return vertices;
	}
	private NodoGrafo<T> retornarNodo(T elemento) throws PosicionIlegalException {
		NodoGrafo<T> nodoTemp = null;
		for (int i = 0; i < vertices.getTamanio(); i++) {
			nodoTemp=vertices.getValor(i);
			if(nodoTemp.getElemento().equals(elemento))
				return nodoTemp;
		}
		return null;
	}
	//verificar si un nodo ya existe en el grafo
	public boolean verticeExiste(T elemento) throws PosicionIlegalException {
		if(retornarNodo(elemento)!=null)
			return true;
		else
			return false;
	}
	public void agregarVertice(T vertice) throws PosicionIlegalException {
		//cambio para verificar si un vertice existe
		if(verticeExiste(vertice)) {
			System.out.println("El vertice "+vertice+" ya se encuentra en el grafo");
		} else {
			NodoGrafo nVertice=new NodoGrafo(vertice);
			this.getVertices().agregar(nVertice);
		}
	}
	public void agregarAristaNoDirigido(T verticeI,T verticeF, int coste) throws PosicionIlegalException {
		NodoGrafo<T> nodoI=null, nodoF=null, nodoTemp=null;		
		Lista<T> elementosarista = new Lista<T>();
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
		if(verticeI!=verticeF&&nodoI!=null && nodoF!=null) {
			if(nodoI.equals(nodoF)) {
				nodoI.addAdyacensias(nodoF, coste);
			}else {
				nodoI.addAdyacensias(nodoF, coste);
				nodoF.addAdyacensias(nodoI, coste);
			}
			elementosarista.agregar(verticeI);
			elementosarista.agregar(verticeF);
			elementosarista.agregar((T) String.valueOf(coste));
			aristas.agregar(elementosarista);
		}else {
			if(nodoI==null && nodoF==null) 
				System.out.println("El vertice "+verticeI+" y "+verticeF+" no existen. Por tanto no se creo la arista ("+verticeI+","+verticeF+")");
			else if(nodoI==null)
				System.out.println("El vertice "+verticeI+" no existe. Por tanto no se puede crear la arista ("+verticeI+","+verticeF+")");
			else if(verticeI==verticeF)
				System.out.println("No se permiten aristas al mismo vertice o Bucles. Arista: "+nodoI.getElemento()+" - "+nodoF.getElemento()+" Descartada.");
			else if(nodoF==null)
				System.out.println("El vertice "+verticeF+" no existe. Por tanto no se puede crear la arista ("+verticeI+","+verticeF+")");
		}
	}
	public void agregarAristaDirigido(T verticeI,T verticeF, int coste) throws PosicionIlegalException {
		NodoGrafo<T> nodoI=null, nodoF=null, nodoTemp=null;	
		Lista<T> elementosarista = new Lista<T>();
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
		if(verticeI!=verticeF&&nodoI!=null && nodoF!=null) {
			if(nodoI.equals(nodoF)) {
				nodoI.addAdyacensias(nodoF, coste);
			}else {
				nodoI.addAdyacensias(nodoF, coste);
			}
			elementosarista.agregar(verticeI);
			elementosarista.agregar(verticeF);
			elementosarista.agregar((T) String.valueOf(coste));
			aristas.agregar(elementosarista);
		}else {
			if(nodoI==null && nodoF==null) 
				System.out.println("El vertice "+verticeI+" y "+verticeF+" no existen. Por tanto no se creo la arista ("+verticeI+","+verticeF+")");
			else if(nodoI==null)
				System.out.println("El vertice "+verticeI+" no existe. Por tanto no se puede crear la arista ("+verticeI+","+verticeF+")");
			else if(verticeI==verticeF)
				System.out.println("No se permiten aristas al mismo vertice o Bucles. Arista: "+nodoI.getElemento()+" - "+nodoF.getElemento()+" Descartada.");
			else if(nodoF==null)
				System.out.println("El vertice "+verticeF+" no existe. Por tanto no se puede crear la arista ("+verticeI+","+verticeF+")");
		}
	}
	public void eliminarArista(T elemento1, T elemento2) throws PosicionIlegalException {
		NodoGrafo vertice1 = retornarNodo(elemento1);
		NodoGrafo vertice2 = retornarNodo(elemento2);
		if (vertice1 == null || vertice2 == null) {
			System.out.println("Uno de los vertices no existe");
			return;
		}
		if (vertice1.getAdyacensias().esVacia() || vertice2.getAdyacensias().esVacia())
			System.out.println("uno de los nodos no tiene esa adyacencia");
		vertice1.getAdyacensias().eliminarNodo(vertice2);
		vertice2.getAdyacensias().eliminarNodo(vertice1);
	}
	private String buscarCosteArista(T elemento1, T elemento2) throws PosicionIlegalException, UnsupportedEncodingException {
		for (int i = 0; i < aristas.getTamanio(); i++) {
			if(aristas.getValor(i).getValor(0).equals(elemento1)&&aristas.getValor(i).getValor(1).equals(elemento2))
				return aristas.getValor(i).getValor(2).toString();
		}
		return new String(String.valueOf(Character.toString('\u221E')).getBytes("UTF-8"), "UTF-8");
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
	private boolean existeVerticeEnAdyacencia(NodoGrafo<T> elemento, NodoGrafo<T> elemento2) throws PosicionIlegalException {
		if (elemento2.getAdyacensias()!=null) {
			return existeVerticeEnAdyacencia(elemento, 0, elemento2.getAdyacensias());
		}
		return false;
	}
	private boolean existeVerticeEnAdyacencia(NodoGrafo<T> elemento, int i, Lista<NodoGrafo> adyacencias) throws PosicionIlegalException {
		if (i<adyacencias.getTamanio()) {
			NodoGrafo<T> cabeza = adyacencias.getValor(i);
			if (cabeza.getElemento() == elemento.getElemento())
				return true;
			else
				return existeVerticeEnAdyacencia(elemento, i+1, adyacencias);
		}
		return false;
	}
	public void mostraAdyacencias() throws PosicionIlegalException {
		int[][] matriz = buscarAdyacencias(vertices.getTamanio());
		System.out.println("\nMatriz de adyacencias:");
		for(int i=0;i<vertices.getTamanio();i++) {
			for (int j = 0; j < vertices.getTamanio(); j++) {
				System.out.print("["+matriz[i][j]+"]");
				if(j==(vertices.getTamanio()-1))
					System.out.println("");
			}
		}
	}
	private int[][] buscarAdyacencias(int tamanio) throws PosicionIlegalException {
		int[][] matriz = new int[vertices.getTamanio()][vertices.getTamanio()];
		if(vertices!=null) {
			for(int i=0;i<tamanio;i++) {
				for(int j=0;j<tamanio;j++) {
					if(existeVerticeEnAdyacencia(vertices.getValor(j), vertices.getValor(i))) {
						matriz[i][j] = 1;
					} else {
						matriz[i][j]= 0;
					}
				}
			}
		}
		return matriz;
	}
	public void mostraPesos() throws PosicionIlegalException, UnsupportedEncodingException {
		String[][] matriz = buscarPesos(vertices.getTamanio());
		System.out.println("\nMatriz de pesos:");
		for(int i=0;i<vertices.getTamanio();i++) {
			for (int j = 0; j < vertices.getTamanio(); j++) {
				System.out.print("["+matriz[i][j]+"]");
				if(j==(vertices.getTamanio()-1))
					System.out.println("");
			}
		}
	}
	private String[][] buscarPesos(int tamanio) throws PosicionIlegalException, UnsupportedEncodingException {
		String[][] matriz = new String[tamanio][tamanio];
		if(vertices!=null) {
			for(int i=0;i<tamanio;i++) {
				for(int j=0;j<tamanio;j++) {
					if(existeVerticeEnAdyacencia(vertices.getValor(j), vertices.getValor(i))) {
						matriz[i][j] = buscarCosteArista((T) vertices.getValor(i).getElemento(), (T) vertices.getValor(j).getElemento());
					} else if(vertices.getValor(j).getElemento().equals(vertices.getValor(i).getElemento())){
						matriz[i][j]="0";
					}else {
						matriz[i][j]= new String(String.valueOf(Character.toString('\u221E')).getBytes("UTF-8"), "UTF-8");
					}
				}
			}
		}
		return matriz;
	}
	public void lecturaArchivo(String ubicacion) throws IOException, PosicionIlegalException {
		FileReader archivo = new FileReader(ubicacion);
		BufferedReader br = new BufferedReader(archivo);
		Scanner s = new Scanner(archivo);
		if(archivo.equals(null)) {
			System.out.println("El archivo no existe o esta vacio.");
		} else {
			String cadena;
			br.readLine();
			int tipoGrafo=Convertidor.StringToInt(br.readLine());
			this.tipoGrafo=tipoGrafo;
			int datoGrafo=Convertidor.StringToInt(br.readLine());
			if(datoGrafo==1) {
				cadena = br.readLine();
				if(cadena.equals("Vertices")) {
					cadena = br.readLine();
					String[] V=cadena.split(" ");
					for (int i = 0; i < V.length; i++) {
						if (Consola.esNumerico(V[i])) {
							agregarVertice((T) V[i]);
						} else {
							Consola.Escribir(V[i]+" no es un numero, por lo tanto no se agregara.");
						}
					}
				}
			} else if(datoGrafo==0){
				cadena = br.readLine();
				if(cadena.equals("Vertices")) {
					cadena = br.readLine();
					String[] V=cadena.split(",");
					for (int i = 0; i < V.length; i++) {
						if (V[i].length()==1&&!Consola.esNumerico(V[i])) {
							agregarVertice((T) V[i]);
						} else {
							Consola.Escribir(V[i]+" no es una letra, por lo tanto no se agregara.");
						}
					}
				}
			}
			cadena=br.readLine();
			if(cadena.equals("Edges")) {
				cadena=br.readLine();
				while(cadena!=null) {
					String[] aux = cadena.split(",");
					if (tipoGrafo==1) {
						agregarAristaDirigido((T) aux[0], (T) aux[1], Convertidor.StringToInt(aux[2]));
					} else if (tipoGrafo==2) {
						agregarAristaNoDirigido((T) aux[0], (T) aux[1], Convertidor.StringToInt(aux[2]));
					} else {
						System.out.println("el tipo de grafo ingresado no existe, por lo tanto no se pueden agregar aristas.");
					}
					cadena=br.readLine();
				}
			}
		}
		if (s != null) {
            s.close();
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
	public void mostrarGrafo() throws PosicionIlegalException{
		System.out.println("tipoGrafo:");
		if(tipoGrafo==1)
			System.out.println("Grafo dirigido");
		else
			System.out.println("Grafo no dirigido");
		System.out.println("Vertices");
		System.out.print("V={");
		for (int i = 0; i<vertices.getTamanio() ; i++) {
			System.out.print(vertices.getValor(i).getElemento());
			if(i!=vertices.getTamanio()-1)
				System.out.print(",");
		}
		System.out.println("}");
		ordenarAristas();
		System.out.println("Aristas");
		System.out.print("E={");
		listaAristas().mostrarLista();
		System.out.println("}");
	}
	private Lista<String> listaAristas() throws PosicionIlegalException {
		Lista<String> Aristas = new Lista<String>();
		for (int i = 0; i < aristas.getTamanio(); i++) {
			Aristas.agregar("{" + aristas.getValor(i).getValor(0) + "," +aristas.getValor(i).getValor(1)+ "," + aristas.getValor(i).getValor(2) + "}");
		}
		return Aristas;
	}
	private void ordenarAristas() throws PosicionIlegalException {
		int i, j;
		Lista<T> aux;
        for (i = 0; i < aristas.getTamanio() - 1; i++) {
            for (j = 0; j < aristas.getTamanio() - i - 1; j++) {
                if (((Comparable) aristas.getValor(j+1).getValor(0)).compareTo((Comparable) aristas.getValor(j).getValor(0))<0) {
                    aux = aristas.getValor(j+1);
                    aristas.setValor(j+1, aristas.getValor(j));
                    aristas.setValor(j, aux);
                }
            }
        }
        for (i = 0; i < aristas.getTamanio() - 1; i++) {
            for (j = 0; j < aristas.getTamanio() - i - 1; j++) {
                if (((Comparable) aristas.getValor(j+1).getValor(0)).compareTo((Comparable) aristas.getValor(j).getValor(0))==0
                	&&((Comparable) aristas.getValor(j+1).getValor(1)).compareTo((Comparable) aristas.getValor(j).getValor(1))<0) {
                    aux = aristas.getValor(j+1);
                    aristas.setValor(j+1, aristas.getValor(j));
                    aristas.setValor(j, aux);
                }
            }
        }
	}
	public void encontrarCaminoCorto(T vinicial, T vfinal, String[][] matrizPeso) throws PosicionIlegalException, UnsupportedEncodingException {
		int tamanio=vertices.getTamanio();
		int peso=0;
		//transforma los infinitos a enteros negativos para que luego permita castear a entero
		for (int i = 0; i < tamanio; i++) {
			for (int j = 0; j < tamanio; j++) {
				if(!Consola.esNumerico(matrizPeso[i][j]))
					matrizPeso[i][j]="-1";
			}
		}
		Lista<T> camino = new Lista<T>();
		int v = matrizPeso.length;
        boolean visited[] = new boolean[v];
        int distancia[] = new int[v];
        int[] ultimo= new int[v];
        distancia[0] = 0;
        //llenamos un vector auxiliar con nuestra posicion inicial para luego recuperar el camino
        for (int k = 0; k < v; k++) {
			ultimo[k]=vertices.getPos(retornarNodo(vinicial));
		}
        //se llena el vector de distancia con infinitos
        for(int i=1; i<v; i++){
            distancia[i] = Integer.MAX_VALUE;
        }
        for(int i=0; i<v-1; i++){
            //busca el vertice con la minima distancia
            int minVert = buscarVerticeMinimo(distancia,visited);
            visited[minVert] = true;
            //busca en los vecinos 
            for(int j=0 ; j<v; j++){
                if(Integer.parseInt(matrizPeso[minVert][j]) != -1 && Integer.parseInt(matrizPeso[minVert][j]) != 0 &&!visited[j] && distancia[minVert] != Integer.MAX_VALUE){
                    int newDist = distancia[minVert]+Integer.parseInt(matrizPeso[minVert][j]);
                    if(newDist<distancia[j]){
                        distancia[j] = newDist;
                        //ingresamos a nuestro vector auxiliar el vertice con la minima distancia en cada actualizacion
                        ultimo[j]=minVert;
                    }
                }
            }
        }
        camino=recuperaCamino(vertices.getPos(retornarNodo(vfinal)),ultimo,vertices.getPos(retornarNodo(vinicial)),camino);
        //coste de camino
        for (int i = 1; i < camino.getTamanio(); i++) {
			peso=peso+Integer.parseInt(matrizPeso[vertices.getPos(retornarNodo(camino.getValor(i-1)))][vertices.getPos(retornarNodo(camino.getValor(i)))]);
		}
        System.out.println("DIJKSTRA");
		System.out.print("Camino: ");
        if (peso>=0) {
			//imprimimos
			camino.mostrarLista();
			System.out.println("");
			System.out.println("Longitud de camino: " + peso);
		} else {
			System.out.println("No existe camino, el grafo debido a que el grafo no es conexo/fuertemente conexo.");
		}
	}
	private int buscarVerticeMinimo(int[] distancia, boolean visited[]){
        int minVert = -1;
        for(int i=0; i<distancia.length; i++){
            if(!visited[i] && (minVert == -1 || distancia[i]<distancia[minVert])){
                minVert = i;
            }
        }
        return minVert;
    }
	public Lista<T> recuperaCamino(int v,int [] ultimo, int ini,Lista<T> camino) throws PosicionIlegalException {
		int anterior=ultimo[v];
		if(v!=ini) {
			camino=recuperaCamino(anterior,ultimo,ini,camino);
			camino.agregar((T)vertices.getValor(v).getElemento());
		}
		else {
			camino.agregar((T)vertices.getValor(ini).getElemento());
		}
		return camino;
	}
	public void dijkstra(T vinicial,T vfinal) throws PosicionIlegalException, UnsupportedEncodingException {
		if (verticeExiste(vinicial)&&verticeExiste(vfinal)) {
			encontrarCaminoCorto(vinicial, vfinal, buscarPesos(vertices.getTamanio()));
		} else if(!verticeExiste(vinicial)&&!verticeExiste(vfinal)) 
			System.out.println("¡Error! No existe el vértice inicial y final.");
		else if(!verticeExiste(vinicial))
			System.out.println("¡Error! No existe el vértice inicial.");
		else if(!verticeExiste(vfinal))
			System.out.println("¡Error! No existe el vértice final.");
	}
}