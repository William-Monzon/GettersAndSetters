package encapsulacion;

public class Reloj {
	private int hora;
	private int minuto;
	private int segundo;
	public Reloj(int hora, int minuto, int segundo) {
		super();
		this.hora = hora;
		this.minuto = minuto;
		this.segundo = segundo;
	}
	public Reloj() {
		super();
	}
	public int getHora() {
		return hora;
	}
	public void setHora(int hora) {
		if(hora<0 || hora>23) {
			throw new IllegalArgumentException("Error: Hora inválida!");
		}else{
			this.hora = hora;
		}
		
	}
	public int getMinuto() {
		return minuto;
	}
	public void setMinuto(int minuto) {
		if(minuto<0 || minuto>59) {
			throw new IllegalArgumentException("Error: Minuto inválido!");
		} else {
			this.minuto = minuto;
		}
		
	}
	public int getSegundo() {
		return segundo;
	}
	public void setSegundo(int segundo) {
		if (segundo<0 || segundo>59) {
			throw new IllegalArgumentException("Error: Segundo inválido!");
		}else {
			this.segundo = segundo;
		}
	}
	public String mostrarHora() {
			return hora + ":" + minuto + ":" + segundo;
	}
	
}
