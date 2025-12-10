package Negocio;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.Scanner;

import Librerias.*;

public class Arbol<T> {
	
	private Nodo<T> raiz;
	public Arbol() {
		this.raiz = null;
	}
	public Nodo<T> getRaiz() {
		return raiz;
	}
	public void insertar(Comparable<T> elementoPadre, Comparable<T> elemento) throws PosicionIlegalException {
		if(existeElemento(elemento)) {
			Consola.Escribir("ERROR:El elemento "+elemento+" ya se encuentra en el arbol, por lo tanto no se agrego.");
		} else {
			raiz = insertar(raiz,elementoPadre,elemento,null);
		}
	}
	private Nodo<T> insertar(Nodo<T> arbol,Comparable<T> elementoPadre,Comparable<T> elemento, Nodo<T> nuevo) throws PosicionIlegalException{
		if( arbol == null ){
			arbol = new Nodo<T>(elemento);
		} else if(arbol.getElemento()==elementoPadre){
			Lista<Nodo<T>> hijos = new Lista<Nodo<T>>();
			nuevo = new Nodo<T>(elemento);
			hijos = arbol.getHijos();
			nuevo.setElemento(elemento);
			hijos.agregar(nuevo);
			ordenarHijos(hijos);
			arbol.setHijos(hijos);
		} else {
			for(int i=0;i<arbol.getHijos().getTamanio();i++) {
				insertar(arbol.getHijos().getValor(i),elementoPadre,elemento,nuevo);
			}
		}
		return arbol;
	}
	public boolean existeElemento(Comparable<T> elemento) throws PosicionIlegalException {
		return existeElemento(raiz, elemento);
	}
	private boolean existeElemento(Nodo<T> raiz, Comparable<T> elemento) throws PosicionIlegalException {
		if (raiz!=null) {
			if (elemento == raiz.getElemento()) {
				return true;
			} else if(raiz.getHijos()!=null){
				for (int i = 0; i < raiz.getHijos().getTamanio(); i++) {
					if (existeElemento(raiz.getHijos().getValor(i), elemento)) {
						return true;
					}
				}
			} 
		}
		return false;
	}
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public void lecturaArchivo(String ubicacion) throws FileNotFoundException {
		FileReader archivo = new FileReader(ubicacion);
		BufferedReader br = new BufferedReader(archivo);
		Scanner s = new Scanner(archivo);
		try {
			if(archivo.equals(null)) {
				Consola.Escribir("El archivo no existe.");
			} else {
				String cadena;
				int tipoArbol=Convertidor.StringToInt(br.readLine());
				if(tipoArbol==1) {
					while((cadena = br.readLine()) != null) {
						if(raiz == null)
							insertar(null, (Comparable) Convertidor.StringToInt(cadena));
						else {
							String parts[] = cadena.split("-");
							insertar((Comparable)Convertidor.StringToInt(parts[0]),(Comparable)Convertidor.StringToInt(parts[1]));
						}
					}
				} else if(tipoArbol==0){
					while((cadena = br.readLine()) != null) {
						if(raiz == null)
							insertar(null, (Comparable) Convertidor.StringtoChar(cadena));
						else {
							String parts[] = cadena.split("-");
							insertar((Comparable)Convertidor.StringtoChar(parts[0]),(Comparable)Convertidor.StringtoChar(parts[1]));
						}
					}
				}
				
			}
        } catch (Exception ex) {
        		System.out.println("Mensaje: "+ex.getMessage()); 
        } finally {
            try {
                if (s != null) {
                    s.close();
                }
            } catch (Exception ex2) {
            	System.out.println("Mensaje 2: "+ex2.getMessage()); 
            }
        }
	}
	public void ordenarHijos(Lista<Nodo<T>> hijos) throws PosicionIlegalException{ 
		ordenarHijos(hijos,hijos.getTamanio()); 
	} 
	@SuppressWarnings("unchecked")
	private void ordenarHijos(Lista<Nodo<T>> hijos, int tamanio) throws PosicionIlegalException { 
		for (int i = 0 ; i <hijos.getTamanio();i++) { 
			for (int j = i+1 ; j < hijos.getTamanio(); j++) { 
				if(hijos.getValor(i).getElemento().compareTo((T) hijos.getValor(j).getElemento()) > 0) { 
					Nodo<T> aux =	hijos.getValor(i); 
					hijos.setValor(i,hijos.getValor(j));
					hijos.setValor(j, aux); 
				}
			}
		}
	}
	public Nodo<T> RetornarNodo(Comparable<T> elemento) throws PosicionIlegalException {
		return RetornarNodo(raiz, elemento);
	}
	private Nodo<T> RetornarNodo(Nodo<T> raiz, Comparable<T> elemento) throws PosicionIlegalException {	
		if (raiz!=null) {
			if (elemento == raiz.getElemento()) {
				return raiz;
			} else if(raiz.getHijos().esVacia()){
				if (elemento==raiz.getElemento()) {
					return raiz;
				}
				else {
					return null;
				}
			}
			else {
				for (int i = 0; i < raiz.getHijos().getTamanio(); i++) {
					if (RetornarNodo(raiz.getHijos().getValor(i), elemento)!=null) {
						return RetornarNodo(raiz.getHijos().getValor(i), elemento);
					}		
				}
			}	
		}
		return null;
	}
    public void RetornarHijos(Comparable<T> elemento) throws PosicionIlegalException {
        if (RetornarNodo(elemento)!=null) {
            Nodo<T> aux=RetornarNodo(elemento);
            if (!aux.getHijos().esVacia()) {
                System.out.print("El "+ aux.getElemento() + " tiene " + aux.getHijos().getTamanio() + " hijos y son:" );
                for (int i = 0; i < aux.getHijos().getTamanio(); i++) {
                    System.out.print(" " + aux.getHijos().getValor(i).getElemento());
                    if(i!=aux.getHijos().getTamanio()-1)
                    	System.out.print(",");
                }
            }
            else  {
                System.out.println("El " + aux.getElemento() + " Es una hoja y no tiene hijos.");
            }
        }
        else {
            System.out.println("El nodo no esta en el arbol.");
        }
    }
    public void retornarHojasArbol() throws PosicionIlegalException {
    	if (raiz!=null) {
    		Lista<Nodo<T>> hojas;
			if (raiz.getHijos() == null)
				System.out.println("La raíz del arbol es la unica hoja.");
			else {
				hojas = retornarHojasArbol(raiz.getHijos(), new Lista<>());
				System.out.println("");
				System.out.print("El arbol tiene "+hojas.getTamanio()+" hojas y estas son:");
				for (int i = 0; i < hojas.getTamanio(); i++) {
					System.out.print(" "+hojas.getValor(i).getElemento());
					if(i!=hojas.getTamanio()-1) {
						System.out.print(",");
					}
				}
			}
		} else {
			System.out.println("El arbol está vacía.");
		}
    }
    private Lista<Nodo<T>> retornarHojasArbol(Lista<Nodo<T>> hijos, Lista<Nodo<T>> hojas) throws PosicionIlegalException {
		for (int i = 0; i < hijos.getTamanio(); i++) {
			if (!hijos.getValor(i).getHijos().esVacia()) {
				retornarHojasArbol(hijos.getValor(i).getHijos(), hojas);
			} else {
				hojas.agregar(hijos.getValor(i));
			}
		}
		return hojas;
    }
    public void retornarHermanos(Comparable<T> elemento) throws PosicionIlegalException {
    	if (raiz!=null) {
    		System.out.println();
			if (existeElemento(elemento)) {
				if (elemento == raiz.getElemento()) {
					System.out.println("No tiene hermanos es la raiz.");
				} else {
					Lista<Nodo<T>> hermanosLista = retornarHermanos(raiz, elemento, null);
					if (hermanosLista.getTamanio()!=1) {
						System.out.print("Los hermanos son:");
						for (int i = 0; i < hermanosLista.getTamanio(); i++) {
							if (hermanosLista.getValor(i).getElemento() != elemento) {
								System.out.print(" " + hermanosLista.getValor(i).getElemento() + ",");
							}
						} 
					} else {
						System.out.println("El nodo no tiene hermanos.");
					}
				} 
			} else {
				System.out.println("El nodo no esta en el arbol.");
			}
		} else 
			System.out.println("El arbol está vacio.");
    }
    private Lista<Nodo<T>> retornarHermanos(Nodo<T> raiz, Comparable<T> elemento,Lista<Nodo<T>> hermanos) throws PosicionIlegalException{
    	if (!raiz.getHijos().esVacia()) {
			for (int i = 0; i < raiz.getHijos().getTamanio(); i++) {
				if (raiz.getHijos().getValor(i).getElemento() != elemento) {
					hermanos=retornarHermanos(raiz.getHijos().getValor(i), elemento, hermanos);
				} else {
					return raiz.getHijos();
				}
			} 
		}
		return hermanos;
    }
    public void numeroNodos() throws PosicionIlegalException {
    	System.out.println("");
    	if (raiz!=null)
			System.out.println("El numero de nodos en el arbol es:" + numeroNodos(raiz, 1));
		else
			System.out.println("El numero de nodos en el arbol es: 0");
    }
    private int numeroNodos(Nodo<T> raiz, int numero) throws PosicionIlegalException {
    	for(int i=0;i<raiz.getHijos().getTamanio();i++) {
    		numero++;
    		if(!raiz.getHijos().getValor(i).getHijos().esVacia())
    			numero = numeroNodos(raiz.getHijos().getValor(i), numero);
    	}
    	return numero;
    }
    public void retornarGrado() throws PosicionIlegalException {
    	System.out.println("El grado del arbol n-ario es "+retornarGrado(raiz, new Lista<Integer>()).determinarMayor());
    }
    private Lista<Integer> retornarGrado(Nodo<T> raiz, Lista<Integer> grado) throws PosicionIlegalException {
    	if (!raiz.getHijos().esVacia())
			grado.agregar(raiz.getHijos().getTamanio());
    	for(int i=0;i<raiz.getHijos().getTamanio();i++) {
    		if (!raiz.getHijos().esVacia()) {
				grado = retornarGrado(raiz.getHijos().getValor(i), grado);
			}
    	}
    	return grado;
    }
}