package encapsulacion;

public class Jugador {
	private String nombre;
	private int puntajeActual;
	private int puntajeMaximo;
	public Jugador(String nombre, int puntajeActual, int puntajeMaximo) {
		super();
		this.nombre = nombre;
		this.puntajeActual = puntajeActual;
		this.puntajeMaximo = puntajeMaximo;
	}
	public Jugador() {
		super();
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public int getPuntajeActual() {
		return puntajeActual;
	}
	public void setPuntajeActual(int puntajeActual) {
		if(puntajeActual<0) {
			throw new IllegalArgumentException("\nError: puntaje inválido!");
		} else {
		this.puntajeActual = puntajeActual;
		}
	}
	public int getPuntajeMaximo() {
		return puntajeMaximo;
	}
	public void setPuntajeMaximo(int puntajeMaximo) {
		if(puntajeActual<0) {
			throw new IllegalArgumentException("\nError: puntaje inválido!");
		} else {
		this.puntajeMaximo = puntajeMaximo;
		}
	}
	
	public void actualizarPuntaje(int nuevoPuntaje) {
		if (nuevoPuntaje < 0) {
            throw new IllegalArgumentException("\nError: puntaje inválido!.");
        } else if(nuevoPuntaje>puntajeMaximo) {
			puntajeMaximo = nuevoPuntaje;
			 System.out.println("¡Nuevo récord! Puntaje máximo de " + nombre + " actualizado a: " + puntajeMaximo);
		} else {
			puntajeActual = nuevoPuntaje;
		    System.out.println("Puntaje actual de " + nombre + ": " + puntajeActual);
		} 
	}
}
