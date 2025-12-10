package presentacion;
import java.lang.System;
import java.util.ArrayList;
import java.util.Scanner;

import dominio.*;
/***
 * 
 * @author DAVID GARCIA & FERNANDA JARAMILLO
 *
 */
public class Principal {

	public static Scanner scan= new Scanner(System.in);
	@SuppressWarnings({ "rawtypes" })
	public static void main(String[] args) {
		
		GrafoDirigido dirigido= new GrafoDirigido();
		GrafoBipartito bipartito= new GrafoBipartito<>();
		GrafoNoDirigido noDirigido= new GrafoNoDirigido<>();
		int tipo=agregarDelArchivo(dirigido,noDirigido,bipartito);
		menu(tipo,dirigido,noDirigido,bipartito);
	}
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public static int agregarDelArchivo(GrafoDirigido dirigido,GrafoNoDirigido noDirigido,GrafoBipartito bipartito){
	
		try {
			Archivo file= new Archivo();
			ArrayList<String[]> contenedorArchivo= file.leerArchivo();
			String opcion=contenedorArchivo.get(1)[2];
			String[] vertices= contenedorArchivo.get(3);
			if(opcion.equals("1")) {
				for(int j=1; j<vertices.length; j++){
					dirigido.agregarVertice(vertices[j]);
				}
				for (int i = 5; i < contenedorArchivo.size(); i++) {
					String [] linea= contenedorArchivo.get(i);
					//agregar las aristas
					dirigido.agregarArista(linea[1], linea[2],Integer.parseInt(linea[3]));
				}
			}
			else if(opcion.equals("2")) {
				for(int j=1; j<vertices.length; j++){
					noDirigido.agregarVertice(vertices[j]);
				}
				for (int i = 5; i < contenedorArchivo.size(); i++) {
					String [] linea= contenedorArchivo.get(i);
					//agregar las aristas
					noDirigido.agregarArista(linea[1], linea[2],Integer.parseInt(linea[3]));
				}
			}
			else {
				for(int j=1; j<=vertices.length/2; j++){
					bipartito.agregarVertice(vertices[j],1);
				}
				for(int j=vertices.length/2+1; j<vertices.length; j++){
					bipartito.agregarVertice(vertices[j],2);
				}
				for (int i = 5; i < contenedorArchivo.size(); i++) {
					String [] linea= contenedorArchivo.get(i);
					//agregar las aristas
					bipartito.agregarArista(linea[1], linea[2],Integer.parseInt(linea[3]));
				}
			}
			return Integer.parseInt(opcion);
		} catch (Exception e) {
			System.out.println("¡Oh no! Ha ocurrido un error inesperado");
		}
		return 0;
	}
	@SuppressWarnings("rawtypes")
	public static void menu(int tipo,GrafoDirigido dirigido,GrafoNoDirigido noDirigido,GrafoBipartito bipartito) {
		if(tipo==1) {
			menuDirigido(dirigido);
		}
		else if(tipo==2){
			System.out.println("Hola");
			menuNoDirigido(noDirigido);
		}
		else if(tipo==3) {
			menuBipartito(bipartito);
		}
		else {
			System.out.println("El tipo de grafo no es correcto en el archivo");
		}
		
	}
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public static void menuDirigido(GrafoDirigido grafo) {
		int opcion= 0;
		do {
			System.out.println("------Menu--------");
			System.out.println("1.Imprimir el grafo:Esquema General, Lista y Matriz");
			System.out.println("2.Complemento del grafo");
			System.out.println("3. Crear un SubGrafo");
			System.out.println("4. Matriz de caminos de longitud N");
			System.out.println("5. Algoritmo Prim");
			System.out.println("6. Algoritmo Dijsktra");
			System.out.println("7. Profundidad");
			System.out.println("8. Anchura");
			System.out.println("9. Dijkstra con Destino");
			System.out.println("10. Salir");	
			opcion= scan.nextInt();
			switch (opcion) {
			case 1:
				grafo.imprimirVerticesGrafo();
				grafo.mostrarAdyacencias();
				grafo.mostrarListaAdyacencia();
				grafo.matrizAdy();
				break;
			case 2:
				System.out.println("Grafo Complemento:");
				grafo.complementoGrafo();
				break;
			case 3:
				GrafoDirigido<String> sub= new GrafoDirigido<String>();
				int cont=0;
				System.out.println("Ingrese los vertices: (Digite -1 para dejar de ingresar)");
				String elemento= "0";
				while(!elemento.equals("-1") && cont<grafo.getListaVertices().getTamanio()) {
					System.out.println("Ingrese: ");
					elemento=scan.next();
					if(!elemento.equals("-1")) {
						sub.agregarVertice(elemento);
					}
					cont++;
				}
				String vInicial="0", vFinal="0";
				System.out.println("Ingrese las aristas: (Digite -1 como vertice Inicial para salir)");
				do {
					System.out.println("Inicial: ");
					vInicial=scan.next();
					if(!vInicial.equals("-1")) {
						System.out.println("Final: ");
						vFinal=scan.next();
						sub.agregarArista(vInicial, vFinal, 0);
					}
				}while(!vInicial.equals("-1"));
				System.out.println("SubGrafo: ");
				sub.imprimirVerticesGrafo();
				sub.mostrarAdyacencias();
				grafo.verificar_subGrafo(sub);
				break;
			case 4:
				System.out.println("Ingrese n");
				int n=scan.nextInt();
				grafo.matrizCaminosLongN(n);
				break;
			case 5:
				System.out.println("Ingrese el vertice inicial: ");
				String inicial=scan.next();
				grafo.algoritmoPrim(inicial);
				break;
			case 6:
				System.out.println("Ingrese el vertice inicial: ");
				String inic=scan.next();
				grafo.dijkstra(inic);
				break;
			case 7:
				System.out.println("Ingrese el vertice inicial: ");
				String inicia=scan.next();
				grafo.profundidad(inicia);
				System.out.println();
				break;
			case 8:
				System.out.println("Ingrese el vertice inicial: ");
				String inici=scan.next();
				grafo.anchura(inici);
				System.out.println();
				break;
			
			case 9:
				System.out.println("Ingrese el vertice inicial: ");
				String ini=scan.next();
				System.out.println("Ingrese el vertice final: ");
				String fin=scan.next();
				grafo.dijkstra(ini,fin);
				break;
			default:
				break;
			}
			
		} while (opcion!=10);
		
	}
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public static void menuNoDirigido(GrafoNoDirigido grafo) {
		int opcion= 0;
		do {
			System.out.println("------Menu--------");
			System.out.println("1.Imprimir el grafo:Esquema General, Lista y Matriz");
			System.out.println("2.Complemento del grafo");
			System.out.println("3. Crear un SubGrafo");
			System.out.println("4. Matriz de caminos de longitud N");
			System.out.println("5. Algoritmo Dijsktra");
			System.out.println("6. Profundidad");
			System.out.println("7. Anchura");
			System.out.println("8. Dijkstra con Destino");
			System.out.println("9. Salir");	
			opcion= scan.nextInt();
			switch (opcion) {
			case 1:
				grafo.imprimirVerticesGrafo();
				grafo.mostrarAdyacencias();
				grafo.mostrarListaAdyacencia();
				grafo.matrizAdy();
				grafo.algoritmoPrim("6");
				break;
			case 2:
				System.out.println("Grafo Complemento:");
				grafo.complementoGrafo();
				break;
			case 3:
				GrafoNoDirigido<String> sub= new GrafoNoDirigido<String>();
				int cont=0;
				System.out.println("Ingrese los vertices: (Digite -1 para dejar de ingresar)");
				String elemento= "0";
				while(!elemento.equals("-1") && cont<grafo.getListaVertices().getTamanio()) {
					System.out.println("Ingrese: ");
					elemento=scan.next();
					if(!elemento.equals("-1")) {
						sub.agregarVertice(elemento);
					}
					cont++;
				}
				String vInicial="0", vFinal="0";
				System.out.println("Ingrese las aristas: (Digite -1 como vertice Inicial para salir)");
				do {
					System.out.println("Inicial: ");
					vInicial=scan.next();
					if(!vInicial.equals("-1")) {
						System.out.println("Final: ");
						vFinal=scan.next();
						sub.agregarArista(vInicial, vFinal, 0);
					}
				}while(!vInicial.equals("-1"));
				System.out.println("SubGrafo: ");
				sub.imprimirVerticesGrafo();
				sub.mostrarAdyacencias();
				grafo.verificar_subGrafo(sub);
				break;
			case 4:
				System.out.println("Ingrese n");
				int n=scan.nextInt();
				grafo.matrizCaminosLongN(n);
				break;
			case 5:
				System.out.println("Ingrese el vertice inicial: ");
				String inic=scan.next();
				grafo.dijkstra(inic);
				break;
			case 6:
				System.out.println("Ingrese el vertice inicial: ");
				String inicia=scan.next();
				grafo.profundidad(inicia);
				System.out.println();
				break;
			case 7:
				System.out.println("Ingrese el vertice inicial: ");
				String inici=scan.next();
				grafo.anchura(inici);
				System.out.println();
				break;
			
			case 8:
				System.out.println("Ingrese el vertice inicial: ");
				String ini=scan.next();
				System.out.println("Ingrese el vertice final: ");
				String fin=scan.next();
				grafo.dijkstra(ini,fin);
				break;
			default:
				break;
			}
			
		} while (opcion!=9);
		/*int opcion= 0;
		do {
			opcion= scan.nextInt();
			System.out.println("------Menu--------");
			System.out.println("1.Imprimir el grafo:Esquema General, Lista y Matriz");
			System.out.println("2.Complemento del grafo");
			System.out.println("3. Crear un SubGrafo");
			System.out.println("4. Matriz de caminos de longitud N");
			System.out.println("5. Algoritmo Dijsktra");
			System.out.println("6. Profundidad");
			System.out.println("7. Anchura");
			System.out.println("8. Dijkstra con Destino");
			System.out.println("9. Salir");
			switch (opcion) {
			case 1:
				grafo.imprimirVerticesGrafo();
				grafo.mostrarAdyacencias();
				grafo.mostrarListaAdyacencia();
				grafo.matrizAdy();
				break;
			case 2:
				grafo.complementoGrafo();
				break;
			case 3:
				GrafoDirigido<String> sub= new GrafoDirigido<String>();
				int cont=0;
				System.out.println("Ingrese los vertices: (Digite -1 para dejar de ingresar)");
				String elemento= "0";
				while(!elemento.equals("-1") && cont<grafo.getListaVertices().getTamanio()) {
					System.out.println("Ingrese: ");
					elemento=scan.next();
					if(!elemento.equals("-1")) {
						sub.agregarVertice(elemento);
					}
					cont++;
				}
				String vInicial="0", vFinal="0";
				System.out.println("Ingrese las aristas: (Digite -1 como vertice Inicial para salir)");
				do {
					System.out.println("Inicial: ");
					vInicial=scan.next();
					if(!vInicial.equals("-1")) {
						System.out.println("Final: ");
						vFinal=scan.next();
						sub.agregarArista(vInicial, vFinal, 0);
					}
				}while(!vInicial.equals("-1"));
				System.out.println("SubGrafo: ");
				sub.imprimirVerticesGrafo();
				sub.mostrarAdyacencias();
				grafo.verificar_subGrafo(sub);
				break;
			case 4:
				System.out.println("Ingrese n");
				int n=scan.nextInt();
				grafo.matrizCaminosLongN(n);
				break;
			case 5:
				System.out.println("Ingrese el vertice inicial: ");
				String inic=scan.next();
				grafo.dijkstra(inic);
				break;
			case 6:
				System.out.println("Ingrese el vertice inicial: ");
				String inicia=scan.next();
				grafo.profundidad(inicia);
				System.out.println();
				break;
			case 7:
				System.out.println("Ingrese el vertice inicial: ");
				String inici=scan.next();
				grafo.anchura(inici);
				System.out.println();
				break;
			case 8:
				System.out.println("Ingrese el vertice inicial: ");
				String ini=scan.next();
				System.out.println("Ingrese el vertice final: ");
				String fin=scan.next();
				grafo.dijkstra(ini,fin);
				break;
			default:
				break;
			}
		} while (opcion!=9);
		*/
		
	}
	@SuppressWarnings({ "rawtypes" })
	public static void menuBipartito(GrafoBipartito grafo) {
		/*int opcion= 0;
		do {
			opcion= scan.nextInt();
			System.out.println("------Menu--------");
			System.out.println("1.Imprimir el grafo:Esquema General, Lista y Matriz");
			System.out.println("2.Complemento del grafo");
			System.out.println("3. Crear un SubGrafo");
			System.out.println("4. Matriz de caminos de longitud N");
			System.out.println("5. Profundidad");
			System.out.println("6. Anchura");
			System.out.println("7. Salir");
			switch (opcion) {
			case 1:
				grafo.imprimirVerticesGrafo();
				grafo.mostrarAdyacencias();
				grafo.mostrarListaAdyacencia();
				grafo.matrizAdy();
				break;
			case 2:
				grafo.complementoGrafo();
				break;
			case 3:
				
				break;
			case 4:
				System.out.println("Ingrese n");
				int n=scan.nextInt();
				grafo.matrizCaminosLongN(n);
				break;
			case 5:
				System.out.println("Ingrese el vertice inicial: ");
				String inicia=scan.next();
				grafo.profundidad(inicia);
				break;
			case 6:
				System.out.println("Ingrese el vertice inicial: ");
				String inici=scan.next();
				grafo.anchura(inici);
				break;

			default:
				break;
			}
		}while(opcion!=7);
		
	*/
		int opcion= 0;
		do {
			System.out.println("------Menu--------");
			System.out.println("1.Imprimir el grafo:Esquema General, Lista y Matriz");
			System.out.println("2. Matriz de caminos de longitud N");
			System.out.println("3. Salir");	
			opcion= scan.nextInt();
			switch (opcion) {
			case 1:
				grafo.imprimirVerticesGrafo();
				grafo.mostrarAdyacencias();
				grafo.mostrarListaAdyacencia();
				grafo.matrizAdy();
				break;
			case 2:
				System.out.println("Ingrese n");
				int n=scan.nextInt();
				grafo.matrizCaminosLongN(n);
				break;
		
			default:
				break;
			}
			
		} while (opcion!=3);
	}
		
}