package Negocio;

import java.io.*;
import java.util.Scanner;

import Librerias.Consola;
import Librerias.Convertidor;

public class Grafo<T> {
	private Lista<NodoGrafo> vertices; 
	private Lista<Lista<T>> aristas = new Lista<Lista<T>>();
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
	public void agregarArista(T verticeI,T verticeF) throws PosicionIlegalException {
		Lista<T> elementosarista = new Lista<T>();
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
			elementosarista.agregar(verticeI);
			elementosarista.agregar(verticeF);
			aristas.agregar(elementosarista);
		}else {
			if(nodoI==null && nodoF==null) 
				System.out.println("El vertice "+verticeI+" y "+verticeF+" no existen. Por tanto no se creo la arista ("+verticeI+","+verticeF+")");
			else if(nodoI==null)
				System.out.println("El vertice "+verticeI+" no existe. Por tanto no se puede crear la arista ("+verticeI+","+verticeF+")");
			else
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
	public void editarCosteArista(T elemento1, T elemento2, int coste) throws PosicionIlegalException {
		NodoGrafo vertice1 = retornarNodo(elemento1);
		NodoGrafo vertice2 = retornarNodo(elemento2);
		if (vertice1 == null || vertice2 == null) {
			System.out.println("Uno de los vertices no existe");
			return;
		}
		if (vertice1.getAdyacensias().esVacia() || vertice2.getAdyacensias().esVacia())
			System.out.println("uno de los nodos no tiene esa adyacencia");
		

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
			if(tipoGrafo==1) {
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
			} else if(tipoGrafo==0){
				cadena = br.readLine();
				if(cadena.equals("Vertices")) {
					cadena = br.readLine();
					String[] V=cadena.split(" ");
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
					agregarArista((T) aux[0], (T) aux[1]);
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
	public void mostrarMatrizIncidencia() throws PosicionIlegalException {
		ordenarAristas();
		int[][] matrizIncidencia = matrizIncidencia();
		System.out.println("\nMatriz de Incidencias:");
		for(int i=0;i<vertices.getTamanio();i++) {
			for (int j = 0; j < aristas.getTamanio(); j++) {
				System.out.print("["+matrizIncidencia[i][j]+"]");
				if(j==(aristas.getTamanio()-1))
					System.out.println("");
			}
		}
	}
	private int[][] matrizIncidencia() throws PosicionIlegalException {
		int[][] matrizIncidencia= new int[vertices.getTamanio()][aristas.getTamanio()];
		for (int i = 0; i < vertices.getTamanio(); i++) {
			for (int j = 0; j < aristas.getTamanio(); j++) {
				if(vertices.getValor(i).getElemento().equals(aristas.getValor(j).getValor(0))||vertices.getValor(i).getElemento().equals(aristas.getValor(j).getValor(1)))
					matrizIncidencia[i][j] = 1;
				else
					matrizIncidencia[i][j] = 0;
			}
		}
		return matrizIncidencia;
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
}