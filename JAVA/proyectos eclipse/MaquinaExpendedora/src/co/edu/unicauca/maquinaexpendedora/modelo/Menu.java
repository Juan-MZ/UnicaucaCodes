package co.edu.unicauca.maquinaexpendedora.modelo;

import co.edu.unicauca.maquinaexpendedora.librerias.*;

public class Menu {
	
	private static Opcion opcion1 = new Opcion(1, "1. Crear moneda.");
	private static Opcion opcion2 = new Opcion(2, "2. Consultar moneda. ");
	private static Opcion opcion3 = new Opcion(3, "3. Modificar monedas");
	private static Opcion opcion4 = new Opcion(4, "4. Eliminar monedas por denominacion.");
	private static Opcion opcion5 = new Opcion(5, "5. Recibir cambio de la maquina expendedora.");
	private static Opcion opcion6 = new Opcion(6, "6. Salir");
	private static Lista<Opcion> menu = new Lista<>();
	
	public Menu() {
		
	}
	public static void run() throws PosicionIlegalException {
		llenarMenu();
		MenuPrincipal();
	}
	public static void MenuPrincipal() throws PosicionIlegalException {
		int varOpcion = generarMenu();
		switch(varOpcion) {
			case 1:
				Maquinaexpendedora.crearMoneda();
				Consola.esperarTecla();
				break;
			case 2:
				Consola.Escribir("Ingrese la denominacion de moneda a consultar:");
				int varMoneda = Consola.LeerEntero();
				Maquinaexpendedora.consultarMoneda(varMoneda);
				Consola.esperarTecla();
				break;
			case 3:
				Maquinaexpendedora.actualizarMoneda();
				Consola.esperarTecla();
				break;
			case 4:
				Maquinaexpendedora.eliminarMoneda();
				Consola.esperarTecla();
				break;
			case 5:
				Maquinaexpendedora.pedirCambio();
				break;
			case 6:
				Consola.esperarTecla();
				Consola.Salir();
				break;
		}
		MenuPrincipal();
	}
	public static void llenarMenu() {
		menu.agregar(opcion1);
		menu.agregar(opcion2);
		menu.agregar(opcion3);
		menu.agregar(opcion4);
		menu.agregar(opcion5);
		menu.agregar(opcion6);
	}
	public static int generarMenu() throws PosicionIlegalException {
		Consola.Escribir("Bienvenido a la maquina expendedora");
		for(int i=0;i<menu.getTamanio();i++) {
			Consola.Escribir(menu.getValor(i).getEnunciado());
		}
		Consola.Escribir("Por favor seleccione una opcion: ");
		int varOpcion;
		varOpcion = Consola.LeerEntero();
		while(varOpcion > 6 || varOpcion < 1) {
			Consola.Escribir("Opcion no valida, por favor intentelo de nuveo: ");
			varOpcion = Consola.LeerEntero();
		}
		return varOpcion;
	}
	public static Lista<Opcion> getMenu() {
		return menu;
	}
	public static void setMenu(Lista<Opcion> menu) {
		Menu.menu = menu;
	}
}
