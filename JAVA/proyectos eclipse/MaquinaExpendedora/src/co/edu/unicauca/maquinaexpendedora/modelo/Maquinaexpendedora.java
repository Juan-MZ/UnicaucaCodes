package co.edu.unicauca.maquinaexpendedora.modelo;

import co.edu.unicauca.maquinaexpendedora.librerias.Consola;
import co.edu.unicauca.maquinaexpendedora.librerias.Lista;
import co.edu.unicauca.maquinaexpendedora.librerias.PosicionIlegalException;

public class Maquinaexpendedora {
	
	private static Lista<Moneda> monedas = new Lista<Moneda>();	
	public Maquinaexpendedora() {
		monedas = new Lista<>();
	}
	public static void pedirCambio() throws PosicionIlegalException {
		Consola.Escribir("Ingrese a continuacion la cantidad de cambio que desea recibir:");
		int varMonto = Consola.LeerEntero();
		Lista<Moneda> devuelta= Cambio(varMonto, new Lista<Moneda>());
		if(varMonto > saldoTotal(monedas))			
			Consola.Escribir("No hay saldo suficiente, se le dara "+saldoTotal(monedas)+" pesos.");
		Consola.Escribir("Cantidad de monedas a retornar");
		if(saldoTotal(monedas)==0)
			Consola.Escribir("0 monedas.");
		for (int i= 0; i < devuelta.getTamanio(); i++) {
			Consola.Escribir("["+ devuelta.getValor(i).getCantidad()+"] de "+devuelta.getValor(i).getDenominacion()+" pesos.");
		}
		actualizarSaldo(monedas);
		mostrarRegistro();
		Consola.esperarTecla();
	}
	public static Lista<Moneda> Cambio (int monto, Lista<Moneda> devuelta) throws PosicionIlegalException {
		int i=0;
		Moneda moneda = new Moneda(0, 0, 0);
		for(int j=0;j<monedas.getTamanio();j++) {
			devuelta.agregar(moneda);
			devuelta.getValor(j).setDenominacion(monedas.getValor(i).getDenominacion());
		}
		while( i< monedas.getTamanio()) {
			if(monto >= monedas.getValor(i).getDenominacion()&&monedas.getValor(i).getCantidad()>0){
				monto-=monedas.getValor(i).getDenominacion();
				monedas.getValor(i).setCantidad(monedas.getValor(i).getCantidad()-1);
				devuelta.getValor(i).setCantidad(devuelta.getValor(i).getCantidad()+1);
			} else {
				i++;
			}
		}
		return devuelta;
	}
	public static int saldoTotal(Lista<Moneda> prmLista) throws PosicionIlegalException {
		int varSaldo = 0;
		for(int i=0;i<prmLista.getTamanio();i++)
			varSaldo = prmLista.getValor(i).getSaldo() + varSaldo;
		return varSaldo;
	}
	public static void actualizarMoneda() throws PosicionIlegalException {
		int varDenominacion;
		int i = 0;
		Consola.Escribir("A continuación ingrese la denominación a modificar: ");
		varDenominacion = Consola.LeerEntero();
		while(i<monedas.getTamanio()) {
			if(monedas.getValor(i).getDenominacion()==varDenominacion) {
				Consola.Escribir("Ingrese las monedas que quiere aumentar de esta denominacion: ");
				int varCantidad = Consola.LeerEntero();
				monedas.getValor(i).setCantidad(monedas.getValor(i).getCantidad()+varCantidad);
				monedas.getValor(i).setSaldo(varCantidad*monedas.getValor(i).getDenominacion());
				consultarMoneda(monedas.getValor(i).getDenominacion());
				i = monedas.getTamanio()+1;
			} else 
				i++;
		}
		if(i==monedas.getTamanio()) 
			Consola.Escribir("La denominacion que quiere modificar no existe, porfavor creela antes de modificarla.");
	}	
	public static void crearMoneda() throws PosicionIlegalException {
    	int i = 0;
    	Moneda moneda = new Moneda(0, 0, 0);
    	Consola.Escribir("Ingrese la denominacion que desea añadir:");
    	int varMoneda = Consola.LeerEntero();
    	moneda.setDenominacion(varMoneda);
    	while(i<monedas.getTamanio()) {
    		if(monedas.getValor(i).getDenominacion() == varMoneda) {
    			Consola.Escribir("Esta denominacion ya existe.");
    			i = monedas.getTamanio()+1;
    		} 
    		i++;
    	}
    	if(i==monedas.getTamanio()) {
    		moneda.setDenominacion(varMoneda);
    		monedas.agregar(moneda);
			Consola.Escribir("Ingrese las monedas que quiere aumentar de esta denominacion: ");
			int varCantidad = Consola.LeerEntero();
			monedas.getValor(i).setCantidad(monedas.getValor(i).getCantidad()+varCantidad);
			monedas.getValor(i).setSaldo(varCantidad*monedas.getValor(i).getDenominacion());
    		Consola.Escribir("Denominación agregada con exito.");
    	}
	}
	public static void eliminarMoneda() throws PosicionIlegalException {
		int i = 0;
		Consola.Escribir("Ingrese la denominacion que desea eliminar:");
		int varMoneda = Consola.LeerEntero();
		while(i<monedas.getTamanio()) {
    		if(monedas.getValor(i).getDenominacion() == varMoneda) {
    			monedas.remover(i);
    			i = monedas.getTamanio()+1;
    			Consola.Escribir("Denominación eliminada con exito.");
    		} 
    		i++;
		}
		if(i==monedas.getTamanio())
			Consola.Escribir("La denominacion ingresada no existe.");
	}
	public static void consultarMoneda(int prmMoneda) throws PosicionIlegalException {
		int i = 0;
		while(i<monedas.getTamanio()) {
			if(monedas.getValor(i).getDenominacion() == prmMoneda) {
				Consola.Escribir("La denominacion de "+prmMoneda+" tiene "+monedas.getValor(i).getCantidad()+" monedas.");
				i = monedas.getTamanio()+1;
			}
			i++;
		}
		if(i==monedas.getTamanio()) 
			Consola.Escribir("La denominacion ingresada no existe.");
	}
	public static void mostrarRegistro() throws PosicionIlegalException {
		Consola.Escribir("REGISTRO:");
		if(monedas.esVacia())
			Consola.Escribir("No hay denominaciones registradas.");
		for(int i=0;i<monedas.getTamanio();i++)
			Consola.Escribir("["+monedas.getValor(i).getDenominacion()+"x"+monedas.getValor(i).getCantidad()+"]");
	}
	public static void actualizarSaldo(Lista<Moneda> prmLista) throws PosicionIlegalException {
		for(int i=0;i<prmLista.getTamanio();i++)
			prmLista.getValor(i).setSaldo(prmLista.getValor(i).getCantidad()*prmLista.getValor(i).getDenominacion());
	}
	public static Lista<Moneda> getMonedas() {
		return monedas;
	}
	public static void setMonedas(Lista<Moneda> prmMonedas) {
		monedas = prmMonedas;
	}
}
