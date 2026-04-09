package encapsulacion;

public class Contacto {
	private String nombre;
	private int telefono;
	private String email;
	public Contacto(String nombre, int telefono, String email) {
		super();
		this.nombre = nombre;
		this.setTelefono(telefono);
		this.setEmail(email);
	}
	public Contacto() {
		super();
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public int getTelefono() {
		return telefono;
	}
	public void setTelefono(int telefono) {
		String telefonodig = String.valueOf(telefono);
		if(telefonodig.length() != 8) {
			throw new IllegalArgumentException("Error: Número de teléfono inválido!");
		} else {
			this.telefono = telefono;
		}
		
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		if(!email.contains("@")) {
			throw new IllegalArgumentException("Error: email inválido");
		} else {
			this.email = email;
		}
	}
	public void mostrarContacto() {
			System.out.println("Nombre: " + nombre + "\nTeléfono: " + telefono + "\nEmail: " + email + "\n");
	}
}
