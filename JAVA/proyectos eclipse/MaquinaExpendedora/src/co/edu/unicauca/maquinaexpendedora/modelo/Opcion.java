package co.edu.unicauca.maquinaexpendedora.modelo;

public class Opcion {
	
	private int opcion;
	private String enunciado;
	
	public Opcion() {
		
	}
	public Opcion(int opcion, String enunciado) {
		this.opcion = opcion;
		this.enunciado = enunciado;
	}
	public int getOpcion() {
		return opcion;
	}
	public void setOpcion(int opcion) {
		this.opcion = opcion;
	}
	public String getEnunciado() {
		return enunciado;
	}
	public void setEnunciado(String enunciado) {
		this.enunciado = enunciado;
	}
}
