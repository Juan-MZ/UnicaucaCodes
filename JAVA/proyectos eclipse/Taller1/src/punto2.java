

public class punto2 {
	private static Lista<Integer> Sucesion = new Lista<Integer> ();
	public static void sucesion(int prmLongitud) throws PosicionIlegalException {
		Sucesion.insertar(1, 0);
		Sucesion.insertar(1, 1);
		for (int i = 2; i < prmLongitud; i++) {
			if(Sucesion.getValor(i-1)%2==0) {
				Sucesion.insertar(Sucesion.getValor(i-2)+Sucesion.getValor(i-1), i);
			} else {
				Sucesion.insertar(Sucesion.getValor(i-2)+Sucesion.getValor(i-1)+Sucesion.getValor(i-3), i);
			}
				
		}
	}
	public static void imprimirSucesion() throws PosicionIlegalException {
		for (int i = 0; i < Sucesion.getTamanio(); i++) {
			System.out.println(Sucesion.getValor(i));
		}
	}
}
