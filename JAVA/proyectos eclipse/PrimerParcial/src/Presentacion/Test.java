package Presentacion;
import Negocio.Arbol;

public class Test {
	// Programa de controlador 
	public static void main(String[] args)  
	{  
	    // formación de árbol binario 
	    Arbol miab = new Arbol();
	    miab.insertar(12);
	    miab.insertar(8);  
	    miab.insertar(1);  
	    miab.insertar(9);  
	    miab.insertar(3);
	    miab.insertar(17);
	    miab.insertar(13);
	    miab.insertar(29);  
	    miab.insertar(21);  
	    
	    miab.caminoEntrenodos(); 
	}  
}
