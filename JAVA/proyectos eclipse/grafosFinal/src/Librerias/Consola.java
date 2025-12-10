package Librerias;

import java.io.UnsupportedEncodingException;
import java.util.Scanner;

public class Consola {

    //Herramientas
    public static void Esperar(int prmSegundos) {
        try {
            //Ponemos a "Dormir" el programa durante los ms que queremos
            Thread.sleep(prmSegundos * 1000);
        } catch (Exception e) {
            System.out.println(e);
        }
    }
    public static void Salir() {
    	System.exit(0);
    }
    public static void limpiarConsola() {
    	for (int i = 0; i < 50; ++i) 
    		System.out.println();
    }
    public static void esperarTecla() {
    	@SuppressWarnings("unused")
		String seguir;
        @SuppressWarnings("resource")
		Scanner teclado = new Scanner(System.in);
        System.out.println("Presione enter para continuar...");
        try
        {
            seguir = teclado.nextLine();
        }
        catch(Exception e)
        {}
    }
    
    //Leer
    public static String LeerCadena() {
        @SuppressWarnings("resource")
		Scanner teclado = new Scanner(System.in);
        return teclado.nextLine();
    }
    public static int LeerEntero() {
        @SuppressWarnings("resource")
		Scanner Numero = new Scanner(System.in);
        return Numero.nextInt();
    }
    
    //Escribir
    public static void Escribir(String prmTexto) {
        System.out.println(prmTexto);
    }
    public static boolean esNumerico(String cadena){
    	try {
    		Integer.parseInt(cadena);
    		return true;
    	} catch (NumberFormatException nfe){
    		return false;
    	}
    }
}
