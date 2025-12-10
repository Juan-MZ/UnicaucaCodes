package solucionPractica2;
import java.util.ArrayList;
import java.util.Scanner;
public class Solucion {
	public static Scanner entrada = new Scanner(System.in);
	public static ArrayList<Integer> ejemplo = new ArrayList<Integer>();
	public static void main(String[] args) {
		int n;
		System.out.println("Digite n");
		n=entrada.nextInt();
        System.out.println("El termino "+n+" es: "+sucesion1(n));
        ejercicio2(n);
        llenar(n);
        /*for(Integer ele:ejemplo) {
        	System.out.println(ele);
        }*/
        mostrar();
	}
	public static int sucesion1(int n) {
		return sucesion1(n, 3, 0);
	}
    private static int sucesion1(int n, int b, int rta) {
    	if(n!=0) {
    		rta=(int)Math.pow(b, 2);
    	   return sucesion1(n-1, b+1, rta);
    	}
    	return rta;
    }
    public static void ejercicio2(int n) {
    	System.out.println("Los "+n+" terminos son: \n");
    	for(int i=1;i<=n;i++) {
    		System.out.print(sucesion2(i)+"; ");
    	}
    }
    private static int sucesion2(int n) {
    	if (n==1)
    		return 5;
    	else if(n%2==0)
    		return n+sucesion2(n-1);
    	else
    		return 1+sucesion2(n-1);
    		
    }
    public static void llenar(int n) {
    	if(n!=0) {
    		System.out.println("Digite elemento");
    		ejemplo.add(entrada.nextInt());
    		llenar(n-1);
    	}
    }
    public static void mostrar() {
    	if (ejemplo!=null && ejemplo.size()!=0)
    		mostrar(ejemplo.size()-1);
    	else
    		System.out.println("Array null/vacio");
    }
    private static void mostrar(int n) {
    	if(n!=-1) {
    		//asc
    		mostrar(n-1);
    		System.out.print(ejemplo.get(n)+" ");
    	}
    }
}
