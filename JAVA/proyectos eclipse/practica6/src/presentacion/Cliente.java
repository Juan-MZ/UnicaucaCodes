package presentacion;
import negocio.Arbol;
import java.util.Scanner;

public class Cliente {
	public static<T> void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		Arbol miABB = new Arbol();
		miABB.insertar(39);
        miABB.insertar(50);
        miABB.insertar(45);
        miABB.insertar(87);
        miABB.insertar(80);
        miABB.insertar(89);
        miABB.insertar(40);
        miABB.insertar(47);
        miABB.insertar(43);
        miABB.insertar(27);
        miABB.insertar(7);
        miABB.insertar(37);
        miABB.insertar(38);
        miABB.insertar(2);
        miABB.insertar(15);
        miABB.insertar(3);
		System.out.println("Ingrese el elemento que desea encontrar: ");
		String elemento = teclado.nextLine();
		try {
			miABB.mostrarFamilia(elemento);
		} catch (ClassCastException exception) {
			miABB.mostrarFamilia(Integer.parseInt(elemento));
		}
	}
}
