package encapsulacion;

import java.util.Scanner;

public class Main {

	static Scanner sc = new Scanner(System.in);
	
	public static void main(String[] args) {
		int opcion;
		do {
			System.out.println("---Getters and Setters---\n");
			System.out.println("1. Clase Persona");
			System.out.println("2. Clase Producto");
			System.out.println("3. Clase Cuenta Bancaria");
			System.out.println("4. Clase Curso");
			System.out.println("5. Clase Estudiante");
			System.out.println("6. Clase Termometro");
			System.out.println("7. Clase Formato");
			System.out.println("8. Clase Contacto");
			System.out.println("9. Clase Jugador");
			System.out.println("10. Clase Factura");
			System.out.println("11. Salir");
			opcion = pedirEntero("Ingrese la opción: ");
			sc.nextLine();
			pausar();
			switch(opcion) {
			case 1: 
				clasePersona();
				pausar();
				break;
			case 2:
				claseProducto();
				pausar();
				break;
			case 3: 
				claseCuentaBancaria();
				pausar();
				break;
			case 4: 
				claseCurso();
				pausar();
				break;
			case 5: 
				claseEstudiante();
				pausar();
				break;
			case 6:
				claseTemometro();
				pausar();
				break;
			case 7: 
				claseReloj();
				pausar();
				break;
			case 8: 
				claseContacto();
				pausar();
				break;
			case 9: 
				claseJugador();
				pausar();
				break;
			case 10: 
				claseFactura();
				pausar();
				break;
			case 11:
				System.out.println("Salir");
				break;
			default: System.out.println("Usted ingreso una opción inválida!");
			}
		}while(opcion!=8);	
	}
	public static int pedirEntero(String mensaje) {
		System.out.print(mensaje);
		return sc.nextInt();
	}
	public static void pausar() {
		System.out.println("\nPresione Enter para continuar...");
		sc.nextLine();
		
	}
	// 1) Persona Encapsulada
	public static void clasePersona() {
		Persona per1 = new Persona("William", "Monzón", 20); 
		per1.mostrar(); 
		Persona per2 = new Persona("José", "López", 25);
		per2.mostrar();
		Persona per3 = new Persona("Vanessa", "Alay", 10);
		per3.mostrar();
		per1.setNombre("Jorge");
		per1.setApellido("Contreras");
		try {
		per1.setEdad(-7);
		}catch(IllegalArgumentException e) {
			System.out.println("\nError: " + e.getMessage());
		}
		System.out.println("\nNombre: " + per1.getNombre() + " " + per1.getApellido());
		System.out.println("Edad anterior: " + per1.getEdad());
		per1.setEdad(21);
		per1.mostrar();
	}
	// 2) Producto con Validaciones
	public static void claseProducto() {
		Producto prod1 = new Producto(1, "Iphone", 5200.00, 9 );
		Producto prod2 = new Producto(2, "Laptop", 7200.00, -1 );
		venta(prod1, 5);
	    
	    prod1.setStock(3);
	    //En el método venta ingreso el la variable con la instancia de clase y la cantidad vendida
	    venta(prod1, 5);
	    venta(prod2, 3);
	    prod2.setStock(5);
	    venta(prod2, 3);
	    
	    try {
		System.out.println("Precio con descuento: Q" + prod1.aplicarDescuento(65));
		System.out.println("Precio con descuento: Q" + prod2.aplicarDescuento(45));
		prod1.setPrecio(-2000.00);
		System.out.println("Precio con descuento: Q" + prod1.aplicarDescuento(65));
		} catch (IllegalArgumentException e) {
			System.out.println(e.getMessage());
		}
	}
	public static void venta(Producto prod, int ventas ) {
		try {
			int inicial = prod.getStock(); //stock inicial
			int restante = prod.vender(ventas); //guardo el stock restante
			System.out.println("La cantidad de " + prod.getNombre() + " es " + inicial
			+ " y al vender quedaron " + restante);
			} catch (IllegalArgumentException e) {
				System.out.println(e.getMessage());
			}
	}
	// 3) Cuenta con PIN
	public static void claseCuentaBancaria() {
		CuentaBancaria cuenta1 = new CuentaBancaria("Juan", 2000.00, 1234);
		retiro(cuenta1,400.00);//Ingreso la variable con la instacia de clase y el monto a retirar
		cuenta1.setTitular("Alex");
		cuenta1.setSaldo(1500.00);
		retiro(cuenta1, 600.00);
		cuenta1.setSaldo(-100.00);
		retiro(cuenta1, 500.00);
	}
	public static void retiro(CuentaBancaria cuenta, double monto) {
		try {//Si el slado es negativo tira la excepción
			System.out.println("\nEl titular " + cuenta.getTitular() + " cuenta con saldo de Q" + cuenta.getSaldo());
			int pin = pedirEntero("\nIngrese el pin: "); //ingreso pin
			double retiro = cuenta.retirar(monto, pin);//guarda que método con el pin y el saldo validado
			System.out.println("Saldo con retiro: Q" + retiro);
			} catch(IllegalArgumentException e) {
				System.out.println(e.getMessage());
				sc.nextLine();
			}
	}
	// 4) Curso y Calificaciones
	public static void claseCurso() {
		Curso curso1 = new Curso("Programación I", 67.5, 89.00, 91.00);
		Curso curso2 = new Curso("Física", 63, 17, 69);
		try {
			notas(curso1);
			notas(curso2);
			curso1.setNota1(102);
			notas(curso1);
		}catch(IllegalArgumentException e) {
		System.out.println(e.getMessage());
		}
	}
	public static void notas(Curso curso) {
		System.out.println("El promedio del curso " + curso.getNombreCurso() + " es "
				+ curso.promedio() + " y su estado es " + curso.estado());
		
	} 
	// 5) Estudiante y Beca
	public static void claseEstudiante() {
		Estudiante estu1 = new Estudiante(16590, "William Monzón", 94);
		Estudiante estu2 = new Estudiante(9732, "Carlos Hernández", 77);
		try {
			beca(estu1);
			beca(estu2);
			estu2.setPromedio(128);
			beca(estu2);
		}catch(IllegalArgumentException e) {
			System.out.println(e.getMessage());
		}
	}
	public static void beca(Estudiante estudiante) {
		System.out.println("El estudiante " + estudiante.getNombre() + " de carnet "
				+ estudiante.getCarnet() + " tiene beca: " + estudiante.esBecado());
	}
	// 6) Termómetro Inteligente
	public static void claseTemometro() {
		Termometro termo1 = new Termometro(36);
		try {
			System.out.println("La temperatura en farenheit es: " + termo1.getFarenheit() + "°");
			termo1.setCelsius(40);
			System.out.println("La temperatura en farenheit es: " + termo1.getFarenheit() + "°");
			termo1.setCelsius(-300);
			System.out.println("La temperatura en farenheit es: " + termo1.getFarenheit() + "°");
		}catch(IllegalArgumentException e){
			System.out.println(e.getMessage());
		}
	}
	// 7) Reloj con Formato
	public static void claseReloj() {
		Reloj reloj1 = new Reloj(5,8,49);
		Reloj reloj2 = new Reloj(22,1,59);
		try {
			System.out.println("La hora es: " + reloj1.mostrarHora());
			System.out.println("La hora es: " + reloj2.mostrarHora());
			reloj1.setMinuto(87);
			System.out.println("La hora es: " + reloj1.mostrarHora());
			reloj1.setHora(-7);
			System.out.println("La hora es: " + reloj1.mostrarHora());
		}catch(IllegalArgumentException e) {
			System.out.println(e.getMessage());
		}
	}
	// 8) Contacto con Teléfono
	public static void claseContacto() {
		Contacto contac1 = new Contacto("William Monzón", 32431254, "wmonzol1@miumg.edu.gt");
		Contacto contac2 = new Contacto("José Mendoza", 32310159, "jose@miumg.edu.gt");
		try {	
			contac1.mostrarContacto();
			contac2.mostrarContacto();
			contac1.setTelefono(233);
			contac1.mostrarContacto();
		} catch (IllegalArgumentException e){
			System.out.println(e.getMessage());
		}
		try {	
			contac2.setEmail("Josemiumg.edu.gt");
			contac2.mostrarContacto();
		} catch (IllegalArgumentException e){
			System.out.println(e.getMessage());
		}
	}
	// 9) Juego con Puntaje Máximo
	public static void claseJugador() {
		Jugador jug1 = new Jugador("Andre", 58, 92);
		Jugador jug2 = new Jugador("Carlo", 65, 95);
		try {
			juego(jug1);
			jug1.actualizarPuntaje(98);
			juego(jug1);
			juego(jug2);
			jug2.actualizarPuntaje(78);
			juego(jug2);
			jug1.actualizarPuntaje(-1);
		} catch(IllegalArgumentException e){
			System.out.println(e.getMessage());
		}
	}
	public static void juego(Jugador gamer) {
		System.out.println("\nEl jugador " + gamer.getNombre() + " tiene un puntaje maximo de " + gamer.getPuntajeMaximo());
	}
	// 10) Factura con Total
	public static void claseFactura() {
		Factura fact1 = new Factura(34, "Huevos", 12, 1.5);
		Factura fact2 = new Factura(12, "Leche", 7, 12);
		try {
			mostrarFactura(fact1);
			mostrarFactura(fact2);
			fact2.setCantidad(-2);
			mostrarFactura(fact2);
		} catch(IllegalArgumentException e){
			System.out.println(e.getMessage());
		}
		
	}
	public static void mostrarFactura(Factura boleta) {
		System.out.println("\nFactura No. " + boleta.getCodigoFactura() + "\nProducto: " + boleta.getDescripción()
		+ "\nCantidad: " + boleta.getCantidad() + "\nPrecioUnitario: Q" + boleta.getPrecioUnitario() + "\nTotal: Q" + boleta.calcularTotal());
	}
}
