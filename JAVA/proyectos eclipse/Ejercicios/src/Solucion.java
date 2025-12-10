import java.util.Scanner;

public class Solucion {
	public static void main(String[] args) {
		int n;
		Scanner number = new Scanner (System.in);
		System.out.println("Digite su numero: ");
		n = number.nextInt();
		/* divNumeros(n, n);
		System.out.println("\nTermino ejercicio2"+n+": "+ejercicio2(n));
		System.out.println("\nTermido ejercicio3"+n+": "+ejercicio3(n));
		System.out.println();*/
		System.out.println("\n "+sumatoria(n, 2, 2));
	}
	public static void divNumeros(int cN, int n) {
		if(n!=0) {
			if(cN%n==0)
				System.out.print(n+"; ");
			divNumeros(cN, n-1);
		}
	}
	public static int ejercicio2(int n) {
		if(n==1)
			return 1;
		else
			return n + ejercicio2(n-1);
	}
	public static int ejercicio3(int n) {
		if(n==1)
			return 1;
		else {
			if(n%2==0)
				return 1+ejercicio3(n-1);
			else
				return 3+ejercicio3(n-1);
		}
	}
	public static int ejercicio4(int n) {
		if(n==1)
			return 3;
		else
			return 1;
	}
	public static int potencia(int b, int e) {
		if(e==0)
			return 1;
		else
			return b*potencia(b,e-1);
	}
	public static int factorial (int n) {
		if(n==0)
			return 1;
		else
			return n*factorial(n-1);
	}
	public static int factorialV1(int n) {
		return ((n == 0) ? 1 : n * factorialV1(n-1));
	}
	public static double sumatoria (int n, int a, int r) {
		return sumatoria(n, (double)a, (double)potencia(r, n+1), (double)factorial(r));
	}
	public static double sumatoria (int n, double a, double rP, double rF) {
		if(n==0)
			return (a*rP-a)/rF;
		else
			return (a*rP-a)/rF + sumatoria(n-1, a, rP, rF);
	}
}
