package Presentacion;
import Negocio.*;
public class Test {
	public static void main(String[] args) {
		Arbol myAVL = new Arbol();
		myAVL.insertar(15);
		myAVL.insertar(12);
		myAVL.insertar(14);
		myAVL.insertar(1);
		myAVL.insertar(3);
		myAVL.insertar(8);
		myAVL.insertar(15);
		myAVL.insertar(3);
	}
}
