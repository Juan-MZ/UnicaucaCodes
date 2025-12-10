package Negocio;

//Clase Árbol
public class Arbol<T>{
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
		else if (elemento.compareTo(arbol.getElemento()) < 0 ) {
			arbol.setIzq(insertar(arbol.getIzq(), elemento));
			if (factorEquilibrio(arbol.getDer()) - factorEquilibrio(arbol.getIzq()) == -2 ){
				if (elemento.compareTo(arbol.getIzq().getElemento()) < 0 )
					arbol = RotacionSimpleDer(arbol);
				else
					arbol = RotacionDobleIzq_Der(arbol);
			}
		}
		else if (elemento.compareTo(arbol.getElemento()) > 0 ){
			arbol.setDer(insertar(arbol.getDer(), elemento));
			if( factorEquilibrio(arbol.getDer()) - factorEquilibrio(arbol.getIzq()) == 2){
				if( elemento.compareTo(arbol.getDer().getElemento()) > 0 )
					arbol = RotacionSimpleIzq(arbol);
				else
					arbol = RotacionDobleDer_Izq(arbol);
			}
		}
		arbol.setFactorEquilibrio(mFE(factorEquilibrio(arbol.getIzq()),
				factorEquilibrio(arbol.getDer())));
		return arbol;
	}
	private static Nodo RotacionSimpleDer(Nodo arbol) {
		Nodo subArbol = arbol.getIzq();
		arbol.setIzq(subArbol.getDer());
		subArbol.setDer(arbol);
		arbol.setFactorEquilibrio(mFE(factorEquilibrio(arbol.getIzq()),
				factorEquilibrio(arbol.getDer())));
		subArbol.setFactorEquilibrio(mFE(factorEquilibrio(subArbol.getIzq()),
				arbol.getFactorEquilibrio()));
		return subArbol;
	}
	private static Nodo RotacionSimpleIzq(Nodo arbol){
		Nodo subArbol = arbol.getDer();
		arbol.setDer(subArbol.getIzq());
		subArbol.setIzq(arbol);
		arbol.setFactorEquilibrio(mFE(factorEquilibrio(arbol.getIzq()),
				factorEquilibrio(arbol.getDer())));
		subArbol.setFactorEquilibrio(mFE(factorEquilibrio(subArbol.getDer()),
				arbol.getFactorEquilibrio()));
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
}
