package Negocio;
import Librerias.*;

public class Arbol <T>{
	private Nodo raiz;
	public Arbol() {
		this.raiz = null;
	}
	public Nodo getRaiz() {
		return raiz;
	}
	public void insertar(Comparable elemento ) {
		raiz = insertar(raiz,elemento );
	}
	public static int factorEquilibrio(Nodo arbol){
		if (arbol==null)
			return 0;
		else
			return (arbol.getFactorEquilibrio()+1);
	}
	private static int mFE( int alturaIzquierdo, int alturaDerecho ) {
		if (alturaIzquierdo > alturaDerecho)
			return alturaIzquierdo;
		else
			return alturaDerecho;
	}
	private Nodo insertar(Nodo arbol,Comparable elemento){
		if( arbol == null ){
			arbol = new Nodo(elemento, null, null);
		}
		else if (elemento.compareTo(arbol.getElemento()) < 0 )  {
			arbol.setIzq(insertar(arbol.getIzq(), elemento));
			if (factorEquilibrio(arbol.getDer()) - factorEquilibrio(arbol.getIzq()) == -2 ){
				if (elemento.compareTo(arbol.getIzq().getElemento()) < 0 )
					arbol = RotacionSimpleDer(arbol); 
				else
					arbol = RotacionDobleIzq_Der(arbol); 
			}
		}
		else if (elemento.compareTo(arbol.getElemento()) >= 0 ){
			//mediante estos cambios de > a >= en las lineas 39 y 44 podremos cosiderar
			//los repetidos. El error en la clase fue no colocarla en la linea 44. Hacer pruebas.
			arbol.setDer(insertar(arbol.getDer(), elemento));
			if( factorEquilibrio(arbol.getDer()) - factorEquilibrio(arbol.getIzq()) == 2){
				if( elemento.compareTo(arbol.getDer().getElemento()) >= 0 )
					arbol = RotacionSimpleIzq(arbol); 
				else
					arbol = RotacionDobleDer_Izq(arbol);
			}
		}
		arbol.setFactorEquilibrio(mFE(factorEquilibrio(arbol.getIzq()), factorEquilibrio(arbol.getDer())));
		return arbol;
	}
	private static Nodo RotacionSimpleDer(Nodo arbol)  {
		Nodo subArbol = arbol.getIzq();
		arbol.setIzq(subArbol.getDer());
		subArbol.setDer(arbol);
		arbol.setFactorEquilibrio(mFE(factorEquilibrio(arbol.getIzq()), factorEquilibrio(arbol.getDer())));
		subArbol.setFactorEquilibrio(mFE(factorEquilibrio(subArbol.getIzq()), arbol.getFactorEquilibrio()));
		return subArbol;
	}
	private static Nodo RotacionSimpleIzq(Nodo arbol){
		Nodo subArbol = arbol.getDer();
		arbol.setDer(subArbol.getIzq());
		subArbol.setIzq(arbol);
		arbol.setFactorEquilibrio(mFE(factorEquilibrio(arbol.getIzq()), factorEquilibrio(arbol.getDer())));
		subArbol.setFactorEquilibrio(mFE(factorEquilibrio(subArbol.getDer()), arbol.getFactorEquilibrio()));
		return subArbol;
	}
	private static Nodo RotacionDobleIzq_Der(Nodo arbol){
		arbol.setIzq(RotacionSimpleIzq(arbol.getIzq()));
		return RotacionSimpleDer( arbol );
	}
	private static Nodo RotacionDobleDer_Izq(Nodo subArbol){
		subArbol.setDer(RotacionSimpleDer(subArbol.getDer()));
		return RotacionSimpleIzq(subArbol);
	}
	public void imprimirArbol() {
		imprimirArbol(raiz, 0);
	}
	private void imprimirArbol(Nodo aux, int nivel) {
		if(aux !=null) {
			imprimirArbol(aux.getIzq(), nivel+1);
			System.out.println(nivel+" \t"+aux.getElemento());
			imprimirArbol(aux.getDer(), nivel+1);
		}
	}
	public void ImprimirArriba() {

		Nodo[] Derecha;
		Derecha = new Nodo[altura()];
		Nodo[] Izquierda;
		Izquierda = new Nodo[altura()];
		ImprimirArriba(GuardarNodosDerecho(raiz,Derecha,0,altura()), GuardarNodosIzquierda(raiz, Izquierda, 0, altura()), 0, altura());

	}
	private void ImprimirArriba (Nodo[] Derecha, Nodo[] Izquierda, int pos, int Altura) {
		if (pos != Altura) {
			if (pos == 0) {
				System.out.print(Izquierda[pos].getElemento() + ", ");
				ImprimirArriba(Derecha, Izquierda, pos+1 ,  Altura);
			}
			else {
				System.out.print(Izquierda[pos].getElemento() + ", " + Derecha[pos].getElemento() + ",  ");
				ImprimirArriba(Derecha, Izquierda, pos+1, Altura);
			}
		}

	}
	private Nodo[] GuardarNodosDerecho(Nodo aux, Nodo[] Derecha, int Pos , int altura) {
		if (aux!=null && Pos!=altura) {
			Derecha[Pos] = aux;
			GuardarNodosDerecho(aux.getDer(), Derecha, Pos+1 , altura);
			return Derecha;
		}
		else {
			return null;
		}
	}    private Nodo[] GuardarNodosIzquierda(Nodo aux, Nodo[] Izquierda, int Pos , int altura) {
		if (aux!=null || Pos!=altura) {
			Izquierda[Pos] = aux;
			GuardarNodosIzquierda(aux.getIzq(), Izquierda, Pos+1 , altura);
			return Izquierda;
		}
		else {
			return null;
		}
	}


	public int altura() {
		return altura(raiz);
	}
	private int altura(Nodo aux) {
		if (aux==null)
			return 0;
		else {
			int pIzq=altura(aux.getIzq());
			int pDer=altura(aux.getDer());
			return (pIzq>pDer)?pIzq+1:pDer+1;
			//if(pIzq>pDer) return pIzq+1;
			//else return pDer+1;
		}
	}
	public boolean esIgual(Arbol arbol) {
		return esIgual(raiz, arbol.getRaiz());
	}
	private boolean esIgual(Nodo raiz, Nodo arbol) {
		if(raiz == null && arbol == null)
			return true;
		if(raiz == null || arbol == null)
			return false;
		if(raiz.getElemento() == arbol.getElemento() && esIgual(raiz.getIzq(),arbol.getIzq()) && esIgual(raiz.getDer(), arbol.getDer()))
			return true;
		return false;
	}
	public static void determinarIguales(Lista<Arbol> arboles) throws PosicionIlegalException {
		int[] iguales = new int[arboles.getTamanio()];
		determinarIguales(arboles, 0, 1, iguales, 0, iguales);
	}
	private static void imprimirIguales(int[] iguales) {
		System.out.print("Los arboles iguales al A"+iguales[0]+" son: ");
		for(int i=1;i<iguales.length;i++) {
			if (iguales[i]!=0) {
				System.out.print("A" + iguales[i] + " ");
			}
		}
		System.out.println();
	}
	private static void determinarIguales(Lista<Arbol> arboles, int i, int j, int[] iguales, int aux, int[] comp) throws PosicionIlegalException {
		if(i<arboles.getTamanio()) {
			if(j<arboles.getTamanio()) {
				if(arboles.getValor(i).esIgual(arboles.getValor(j))) {
					if (aux==0) {
						iguales[aux] = i + 1;
						comp[aux] = i + 1;
						aux = aux + 1;
					}
					comp[aux]=j + 1;
					iguales[aux] = j + 1;
					aux = aux + 1;
				}
				determinarIguales(arboles, i, j+1, iguales, aux, comp);
			}
			if (j == arboles.getTamanio()) {
				if(aux!=0&&comp[aux]!=iguales[aux-1]) {
					imprimirIguales(iguales);
				}
				aux=0;
				determinarIguales(arboles, i + 1, i + 2, new int[arboles.getTamanio()], aux, comp);
			}
		}
	}
}