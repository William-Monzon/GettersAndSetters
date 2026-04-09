package encapsulacion;

public class Factura {
	private int codigoFactura;
	private String descripción;
	private int cantidad;
	private double precioUnitario;
	public Factura(int codigoFactura, String descripción, int cantidad, double precioUnitario) {
		super();
		this.codigoFactura = codigoFactura;
		this.descripción = descripción;
		this.cantidad = cantidad;
		this.precioUnitario = precioUnitario;
	}
	public Factura() {
		super();
	}
	public int getCodigoFactura() {
		return codigoFactura;
	}
	public void setCodigoFactura(int codigoFactura) {
		this.codigoFactura = codigoFactura;
	}
	public String getDescripción() {
		return descripción;
	}
	public void setDescripción(String descripción) {
		this.descripción = descripción;
	}
	public int getCantidad() {
		return cantidad;
	}
	public void setCantidad(int cantidad) {
		if (cantidad<=0) {
			throw new IllegalArgumentException("\nError: cantidad inválida!");
		}
		this.cantidad = cantidad;
	}
	public double getPrecioUnitario() {
		return precioUnitario;
	}
	public void setPrecioUnitario(double precioUnitario) {
		if (precioUnitario<=0) {
			throw new IllegalArgumentException("\nError: precio inválido!");
		}
		this.precioUnitario = precioUnitario;
	}
	public double calcularTotal() {
		return cantidad*precioUnitario;
	}
	public void mostrarFactura() {
		
	}
	
}
