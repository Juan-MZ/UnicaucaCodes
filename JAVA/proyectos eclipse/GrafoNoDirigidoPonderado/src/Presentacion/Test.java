package Presentacion;
import Negocio.*;
public class Test {

	public static void main(String[] args) {
		Grafo miGrafo = new Grafo<>();
		
		//vertices del grafo
		miGrafo.agregarVertice("A");
		miGrafo.agregarVertice("B");
		miGrafo.agregarVertice("C");
		miGrafo.agregarVertice("D");
		miGrafo.agregarVertice("E");
		//Caso para verificar que no se pueda ingresar un vertice ya existente
		miGrafo.agregarVertice("E");
		
		//Aristas
		miGrafo.agregarArista("A", "B",1);
		miGrafo.agregarArista("A", "C",4);
		miGrafo.agregarArista("B", "C",3);
		miGrafo.agregarArista("B", "D",2);
		miGrafo.agregarArista("C", "D",2);
		miGrafo.agregarArista("C", "E",2);
		miGrafo.agregarArista("D", "E",4);
		
		//Casos para verificar lo que no se puede realizar
		miGrafo.agregarArista("A", "A",4);
		miGrafo.agregarArista("D", "E",4);
		miGrafo.agregarArista("A", "X",4);
		miGrafo.agregarArista("H", "A",4);
		miGrafo.agregarArista("A", "A",4);
		miGrafo.agregarArista("A", "D",0);
		miGrafo.agregarArista("A", "D",-1);
		miGrafo.agregarArista("X", "V",-1);
		miGrafo.agregarArista("D", "B",9);
		
	
        //mostra el grafo resultante
		miGrafo.verticesAdyacencias();
	}

}
