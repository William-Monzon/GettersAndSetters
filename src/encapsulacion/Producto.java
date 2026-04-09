package encapsulacion;

public class Producto {
	private int codigo;
	private String nombre;
	private double precio;
	private int stock;
	public Producto(int codigo, String nobre, double precio, int stock) {
		super();
		this.codigo = codigo;
		this.nombre = nobre;
		this.precio = precio;
		this.stock = stock;
	}
	public Producto() {
		super();
	}
	public int getCodigo() {
		return codigo;
	}
	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nobre) {
		this.nombre = nobre;
	}
	public double getPrecio() {
		return precio;
	}
	public void setPrecio(double precio) {
		if(precio<0) {
			throw new IllegalArgumentException("\nError: El precio no puede ser 0!");
		}
		this.precio = precio;
	}
	public int getStock() {
		return stock;
	}
	public void setStock(int stock) {
		if(stock<=0) {
			throw new IllegalArgumentException("Error: No hay productos!");
		}
		this.stock = stock;
	}
	public int vender(int cantidad) {
		if(stock<=0) {
			throw new IllegalArgumentException("Error: No hay productos!");
		}
		if (stock<cantidad) {
			throw new IllegalArgumentException("Error: No hay suficientes productos!");		
		}
		return stock -= cantidad;
	}
	public double aplicarDescuento(int descuento) {
		System.out.println("\nEl precio del producto '" + codigo + "' " + nombre + " es Q." + precio);
		return precio - precio*descuento/100;
	}	
	
	
}
