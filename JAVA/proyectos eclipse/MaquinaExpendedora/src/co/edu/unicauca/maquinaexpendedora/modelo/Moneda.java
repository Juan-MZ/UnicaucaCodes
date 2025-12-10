package co.edu.unicauca.maquinaexpendedora.modelo;

public class Moneda {
	
	private int denominacion;
	private int cantidad;
	private int saldo;
	
	public Moneda() {
		
	}
	public Moneda(int denominacion, int cantidad, int saldo) {
		this.denominacion = denominacion;
		this.cantidad = cantidad;
		this.saldo = saldo;
	}
	public int getDenominacion() {
		return denominacion;
	}
	public void setDenominacion(int denominacion) {
		this.denominacion = denominacion;
	}
	public int getCantidad() {
		return cantidad;
	}
	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}
	public int getSaldo() {
		return saldo;
	}
	public void setSaldo(int saldo) {
		this.saldo = saldo;
	}
}
