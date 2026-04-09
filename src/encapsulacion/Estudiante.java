package encapsulacion;

public class Estudiante {
	private int carnet;
	private String nombre;
	private double promedio;
	public Estudiante(int carnet, String nombre, double promedio) {
		super();
		this.carnet = carnet;
		this.nombre = nombre;
		this.promedio = promedio;
	}
	public Estudiante() {
		super();
	}
	public int getCarnet() {
		return carnet;
	}
	public void setCarnet(int carnet) {
		this.carnet = carnet;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public double getPromedio() {
		return promedio;
	}
	public void setPromedio(double promedio) {
		if(promedio<0 || promedio>100) {
			throw new IllegalArgumentException("Error: El promedio es inválido!");
		}else {
			this.promedio = promedio;
		}
	}
	public boolean esBecado() {
		if(promedio>=85) {
			return true;
		}else {
			return false;
		}
	}
}
