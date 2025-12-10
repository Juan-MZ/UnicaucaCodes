package co.unicauca.taller1.modelo;
import java.util.Scanner;
public class EsPalindromoRecursivo {
	public static void main(String[] args) {
		@SuppressWarnings("resource")
		Scanner numero = new Scanner(System.in);
        int varNumero = numero.nextInt();
        if(!esPalindromo(varNumero))
        	System.out.println("El número no es palindromo.");
        else
        	System.out.println("El número es palindromo.");
	}
	public static boolean esPalindromo(int prmNumero) {
		if(prmNumero == Integer.parseInt(ivertirNumero(prmNumero)))
			return true;
		else
			return false;
    }
	public static String ivertirNumero(int prmNumero) {
        if ( prmNumero == 0 )
            return "";
        else
        	return ( ( prmNumero % 10 ) + ivertirNumero( prmNumero / 10 )  );
	}
	public static int longitudNumero(int prmNumero){  
		int varLongitud = 1;
		if (prmNumero > 0) {
		    for (varLongitud = 0; prmNumero > 0; varLongitud++) {
		    	prmNumero = prmNumero / 10;
		    }
		}
		return varLongitud;
	 }
}
