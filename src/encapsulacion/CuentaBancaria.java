package encapsulacion;

public class CuentaBancaria {

	private String titular;
	private double saldo;
	private int pin;
	public CuentaBancaria(String titular, double saldo, int pin) {
		super();
		this.titular = titular;
		this.saldo = saldo;
		this.pin = pin;
	}
	public CuentaBancaria() {
		super();
	}
	public String getTitular() {
		return titular;
	}
	public void setTitular(String titular) {
		this.titular = titular;
	}
	public double getSaldo() {
		return saldo;
	}
	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}
	public int getPin() {
		return pin;
	}
	public void setPin(int pin) {
		this.pin = pin;
	}
	public double retirar(double monto, int pinIngresado) {
		if (pin!=pinIngresado) {
			throw new IllegalArgumentException("Error: tiene saldo negativo!\n");
		}
		if(saldo<0) {
			throw new IllegalArgumentException("Error: tiene saldo negativo!\n");
		}
		return saldo-monto;
	}
	
}
