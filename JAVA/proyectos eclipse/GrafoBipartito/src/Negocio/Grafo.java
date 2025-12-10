package Negocio;

import java.io.*;
import java.util.Scanner;

import Librerias.Consola;
import Librerias.Convertidor;

public class Grafo<T> {
	private Lista<NodoGrafo> vertices;
	private Lista<T> v1 = new Lista<T>();
	private Lista<T> v2 = new Lista<T>();
	public Grafo() {
		vertices=new Lista<NodoGrafo>();
	}
	public Lista<NodoGrafo> getVertices(){
		return vertices;
	}
	private void agregarV1(T elemento) {
		v1.agregar(elemento);
	}
	private void agregarV2(T elemento) {
		v2.agregar(elemento);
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
	public void agregarVertice(T vertice, int conjunto) throws PosicionIlegalException {
		//cambio para verificar si un vertice existe
		if(verticeExiste(vertice)) {
			System.out.println("El vertice "+vertice+" ya se encuentra en el grafo");
		} else {
			if(conjunto==1)
				agregarV1(vertice);
			else if(conjunto==2)
				agregarV2(vertice);
			NodoGrafo nVertice=new NodoGrafo(vertice);
			this.getVertices().agregar(nVertice);
		}
	}
	public void agregarArista(T verticeI,T verticeF, int coste) throws PosicionIlegalException {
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
		if(verticeI!=verticeF&&nodoI!=null && nodoF!=null &&
		!existeVerticeEnAdyacencia(retornarNodo(nodoI.getElemento()), retornarNodo(nodoF.getElemento()))) {
			if(nodoI.equals(nodoF)) {
				nodoI.addAdyacensias(nodoF, coste);
			}else {
				nodoI.addAdyacensias(nodoF, coste);
				nodoF.addAdyacensias(nodoI, coste);
			}
		}else {
			if(nodoI==null && nodoF==null) 
				System.out.println("El vertice "+verticeI+" y "+verticeF+" no existen. Por tanto no se creo la arista ("+verticeI+","+verticeF+")");
			else if(nodoI==null)
				System.out.println("El vertice "+verticeI+" no existe. Por tanto no se puede crear la arista ("+verticeI+","+verticeF+")");
			else if(existeVerticeEnAdyacencia(retornarNodo(nodoI.getElemento()), retornarNodo(nodoF.getElemento())))
				System.out.println("La arista de "+nodoI.getElemento()+" a "+nodoF.getElemento()+" ya existe en el grafo por lo tanto no se agregara.");
			else if(verticeI==verticeF)
				System.out.println("No se permiten aristas al mismo vertice o Bucles. Arista: "+nodoI.getElemento()+" - "+nodoF.getElemento()+" Descartada.");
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
					String[] V1=cadena.split(" ");
					cadena = br.readLine();
					String[] V2=cadena.split(" ");
					for (int i = 0; i < V1.length; i++) {
						if (Consola.esNumerico(V1[i])) {
							agregarVertice((T) V1[i], 1);
						} else {
							Consola.Escribir(V1[i]+" no es un numero, por lo tanto no se agregara.");
						}
					}
					for (int i = 0; i < V2.length; i++) {
						if (Consola.esNumerico(V2[i])) {
							agregarVertice((T) V2[i], 2);
						} else {
							Consola.Escribir(V2[i]+" no es un numero, por lo tanto no se agregara.");
						}
					}
				}
			} else if(tipoGrafo==0){
				cadena = br.readLine();
				if(cadena.equals("Vertices")) {
					cadena = br.readLine();
					String[] V1=cadena.split(" ");
					cadena = br.readLine();
					String[] V2=cadena.split(" ");
					for (int i = 0; i < V1.length; i++) {
						if (V1[i].length()==1&&!Consola.esNumerico(V1[i])) {
							agregarVertice((T) V1[i], 1);
						} else {
							Consola.Escribir(V1[i]+" no es una letra, por lo tanto no se agregara.");
						}
					}
					for (int i = 0; i < V2.length; i++) {
						if (V2[i].length()==1&&!Consola.esNumerico(V2[i])) {
							agregarVertice((T) V2[i], 2);
						} else {
							Consola.Escribir(V2[i]+" no es una letra, por lo tanto no se agregara.");
						}
					}
				}
			}
			cadena=br.readLine();
			if(cadena.equals("Edges")) {
				cadena=br.readLine();
				while(cadena!=null) {
					String[] aux = cadena.split(" ");
					agregarArista((T) aux[0], (T) aux[1], Convertidor.StringToInt(aux[2]));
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
		System.out.println("Grupo de vertices");
		System.out.print("GV1={");
		v1.mostrarLista();
		System.out.println("}");
		System.out.print("GV2={");
		v2.mostrarLista();
		System.out.println("}");
		System.out.println("Aristas");
		listaAristas().mostrarLista();
	}
	public void escribirGrafoArchivo(String nombre) throws PosicionIlegalException {
		Lista<String> listaAristas = listaAristas();
		File f;
		FileWriter w;
		BufferedWriter bw;
		PrintWriter wr;
		try {
			long millis=System.currentTimeMillis();  
			java.util.Date date=new java.util.Date(millis);  
			f = new File(nombre);
			w = new FileWriter(f);
			bw = new BufferedWriter(w);
			wr = new PrintWriter(bw);
			wr.write("% Grafo guardado el "+date);
			wr.append("\nVertices");
			wr.append("\nV ");
			for(int i=0;i<v1.getTamanio();i++) {
				wr.append(v1.getValor(i)+ " ");
			}
			wr.append("\n");
			wr.append("V ");
			for(int j=0;j<v2.getTamanio();j++) {
				wr.append(v2.getValor(j)+ " ");
			}
			wr.append("\nEdges");
			for(int k=0;k<listaAristas.getTamanio();k++) {
				wr.append("\n");
				wr.append(listaAristas.getValor(k)+"");
			}
			wr.close();
			bw.close();
		}catch(Exception e) {
			System.out.println("¡Ha ocurrido un error!");
		}
	}
	private Lista<String> listaAristas() throws PosicionIlegalException {
		Lista<String> Aristas = new Lista<String>();
		for (int i = 0; i < vertices.getTamanio(); i++) {
			NodoLista<NodoGrafo> aux = vertices.getValor(i).getAdyacensias().getCabeza();
			while (aux != null) {
				Aristas.agregar("E "+vertices.getValor(i).getElemento() + " " + aux.getValor().getElemento().toString() + " " + aux.getCoste());
				aux=aux.getSiguiente();
			}
		}
		return Aristas;
	}
}