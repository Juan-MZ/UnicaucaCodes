package Presentacion;
import Negocio.*;

public class Test {

	public static void main(String[] args) throws PosicionIlegalException {
		Grafo miGrafo = new Grafo<>();
		
		//vertices del grafo
		miGrafo.agregarVertice("A");
        miGrafo.agregarVertice("B");
        miGrafo.agregarVertice("C");
        miGrafo.agregarVertice("E");
        miGrafo.agregarVertice("F");
        miGrafo.agregarVertice("G");

        //Arista
        miGrafo.agregarArista("A", "E");
        miGrafo.agregarArista("A", "F");
        miGrafo.agregarArista("A", "G");
        miGrafo.agregarArista("B", "E");
        miGrafo.agregarArista("B", "F");
        miGrafo.agregarArista("B", "G");
        miGrafo.agregarArista("C", "E");
        miGrafo.agregarArista("C", "F");
        miGrafo.agregarArista("C", "G");
        miGrafo.agregarArista("E", "A");
        miGrafo.agregarArista("E", "B");
        miGrafo.agregarArista("E", "C");
        miGrafo.agregarArista("F", "A");
        miGrafo.agregarArista("F", "B");
        miGrafo.agregarArista("F", "C");
        miGrafo.agregarArista("G", "A");
        miGrafo.agregarArista("G", "B");
		
		//mostrar el grafo resultante
		miGrafo.verticesAdyacencias();
		
		//punto 1
		miGrafo.mostraAdyacencias();
		//punto 2 inexistente
		//.........................
		miGrafo.Escompleta();
	}

}
