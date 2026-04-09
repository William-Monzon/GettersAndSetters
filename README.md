# Getters and Setters
Repositorio para la práctica de getters and setter en el encapsulamiento y la utilización de excepciones para la validación de atributos.
### Main
En el `main` se llama a todos los métodos y se accede a ellos mediante un menú de opciones.
### Clase Persona
En la clase `Persona` se ingresan los atributos `nombre`, `apellido` y `edad`, en el `set` se valida la edad para que está no sea negativa y se ingresan n uevos datos.
### Clase Producto 
La clase `Producto` contiene los atributos `codigo`, `nombre`, `precio`y `stock`, en los set se valida el precio y el stock de los productos para que no sea negativo, en el `main` se prube cuando el precio es negativo y caundo el cantidad vendida es mayor al stock.
### Clase Cuenta
En la clase `CuentaBancaria` se ingresan los atributos `titular`, `saldo` y `pin`, en donde se valida el saldo para que no sea negativo y asi el retiro se pueda realizar, además se compara el pin de la clase con el pin ingresado por le usuario.
### Clase Curso
En esta clase se validan las notas con el `set` y con el método `promedio` se retorna el promedio de todas las notas, el método `estado` evalua si el curso se aprobo o no.
### Clase Estudiante
La clase `Estudiante` contiene el carnet, nombre y promedio del estudiante, con el `set` se valida que el promedio este en el rango de 0 a 100 de lo contrario tirará un excepción y dara error, además si el promedio es mayor o igual a 85 el método `esBecado` retornara un `true`.
### Clase Termometro
En está clase se ingresa un atributo `celsius` y con el método `setCelsius` se valida para que los grados farenheit no den menos de 0, moentras que con el método `getFarenheit` se convierten los grados celsius a farenheit.
### Clase Reloj
La clase `Reloj` valida que las horas, minutos y segundos estén en su rango, y con el método `mostrarHora` se retorna el formato con la hora: HH:MMM:SS.
### Clase Contacto
En esta clase se valida que el número de teléfono sea de 8 dígitos conviertiendo el `int` a `String` para poder usar la operación `.lengt()` y validar el el número. Igualmente con la operación `.contains()` valide el email para que este contenga el @. Y por último con el método `mostrarContacto` muestro el contacto de la persona.
### Clase Juego
En esta clase valido el puntaje actual y puntaje máximo para que no sean negativos, con el método `actualizarPuntaje` actuallizo el puntaje máximo si el juador lo supero.
### Clase Factura
En la clase `Factura` valido que la cantidad y el precio unitario del producto sean mayores a 0 utilizando una excepción para cada uno, con el método `calcularTotal` retorno el total de la venta y con el método `mostrarFactura` imprimo la factura.