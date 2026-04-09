package encapsulacion;

public class Termometro {
	private double celsius;

	public Termometro(double celsius) {
		super();
		this.celsius = celsius;
	}

	public Termometro() {
		super();
	}

	public double getFarenheit() {
		return (celsius*9/5)+32;
	}

	public void setCelsius(double temperatura) {
		if(temperatura<-273.15) {
			throw new IllegalArgumentException("Error: la temperatura es inválida");
		} else {
			this.celsius = temperatura;
		}
	}
	
	
}
