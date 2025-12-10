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
    	if (!raiz.getHijos().esVacia()) {
            System.out.println("El grado del arbol n-ario es "+retornarGrado(raiz, new Lista<Integer>()).determinarMayor());
        }
        else {
            System.out.println("no hay mas que la raiz");
        }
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
    public int getAltura() throws PosicionIlegalException {
    	if (raiz != null) {
			return getAltura(raiz);
		}
    	return 0;
    }
    private int getAltura(Nodo<T> raiz) throws PosicionIlegalException {
    	if(raiz.getHijos()==null) {
    		return 1;
    	} else {
    		int maxAltura = 0;
    		for (int i = 0; i < raiz.getHijos().getTamanio(); i++) {
				int auxAltura = getAltura(raiz.getHijos().getValor(i));
				if(auxAltura > maxAltura)
					maxAltura = auxAltura;
			}
    		return maxAltura + 1;
    	}
    }
    public int getNivel(Comparable<T> elemento) throws PosicionIlegalException {
    	if(raiz.getElemento()==elemento) {
    		return 1;
    	} else {
    		return (getAltura(RetornarNodo(elemento))-getAltura()-1)*-1;
    	}
    }
    public void imprimirAnchura() throws PosicionIlegalException {
    	imprimirAnchura(raiz,new Lista<Nodo<T>>());
    }
    private void imprimirAnchura(Nodo<T> raiz,Lista<Nodo<T>> nodos) throws PosicionIlegalException {
    	int alt=getAltura();
    	for(int i=0;i<alt;i++) {
    		if(i==0)
    			System.out.print(raiz.getElemento()+",");
    		nodos = retornarNodosNivel(raiz,i+1,new Lista<Nodo<T>>());
    		for (int k = 0; k < nodos.getTamanio(); k++) {
				System.out.print(nodos.getValor(k).getElemento()+",");
			}
    	}
    	System.out.println("");
    }
    public void retornarNodosNivel(int nivel) throws PosicionIlegalException {
    	if (raiz!=null) {
			if (nivel == 0) {
				System.out.println("Es el nivel de la raiz del arbol y el nodo es " + raiz.getElemento());
			} else if (nivel < 0 || nivel > getAltura(raiz)) {
				System.out.println("No existe este nivel en el arbol.");
			} else {
				Lista<Nodo<T>> nodos = retornarNodosNivel(raiz,nivel,new Lista<Nodo<T>>());
				System.out.print("La cantidad de nodos es " + nodos.getTamanio() + " y los nodos son:");
				for (int i = 0; i < nodos.getTamanio(); i++) {
					System.out.print(" " + nodos.getValor(i).getElemento());
					if (i < nodos.getTamanio() - 1)
						System.out.print(",");
				}
				System.out.println("");
			} 
		} else {
			System.out.println("El arbol esta vacio.");
		}
    }
    private Lista<Nodo<T>> retornarNodosNivel(Nodo<T> raiz, int nivel, Lista<Nodo<T>> nodos) throws PosicionIlegalException{
    	if(!raiz.getHijos().esVacia()) {
    		for (int i = 0; i < raiz.getHijos().getTamanio(); i++) {
				if(getNivel(raiz.getElemento())==nivel-1) {
					nodos.agregar(raiz.getHijos().getValor(i));
				} else {
					retornarNodosNivel(raiz.getHijos().getValor(i), nivel, nodos);
				}
			}
    	}
    	return nodos;
    }
    public void mostrarRamas() throws PosicionIlegalException {
        if (raiz.getHijos().esVacia()==false) {
            System.out.print("las ramas son: ");
            Lista<Comparable<T>> rama = new Lista<Comparable<T>>();
            rama.agregar(raiz.getElemento());
            mostrarRamas(raiz, rama);
        }else {
            System.out.println("El arbol esta compuesto por la raiz, no tiene hijos.");
        }

    }
    private void mostrarRamas(Nodo<T> nodo, Lista<Comparable<T>> rutas) throws PosicionIlegalException {
        if (nodo.getHijos().esVacia()) {
            for (int i = 0; i < rutas.getTamanio(); i++) {
                if(raiz.getElemento()==rutas.getValor(i)) {
                	System.out.println("");
                }
                System.out.print(rutas.getValor(i)+", ");
            }
        }
        for (int i=0;i<nodo.getHijos().getTamanio();i++) {
            rutas.agregar(nodo.getHijos().getValor(i).getElemento());
            mostrarRamas(nodo.getHijos().getValor(i), rutas);
            rutas.remover(rutas.getTamanio()-1);
        }
    }
    public void podarArbol(int nivel) throws PosicionIlegalException {
    	if (nivel==0) {
    		System.out.println("No se puede realizar la acción ya que se eliminaría el árbol.");
		} else if(nivel<0||nivel>getAltura()){
			System.out.println("Este nivel no existe en el arbol.");
    	} else {
			raiz = podarArbol(raiz, nivel);
		}
    }
    private Nodo<T> podarArbol(Nodo<T>raiz, int nivel) throws PosicionIlegalException {
    	if(!raiz.getHijos().esVacia()) {
    		for (int i = 0; i < raiz.getHijos().getTamanio(); i++) {
				if(getNivel(raiz.getElemento())==nivel) {
					raiz.setHijos(new Lista<Nodo<T>>());
				} else {
					podarArbol(raiz.getHijos().getValor(i),nivel);
				}
			}
    	}
    	return raiz;
    }
}