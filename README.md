Trabajo tipo prueba 1: Colaboración de clases.

En Java, tenemos que hacer una biblioteca con sus libros, usuarios y trabajadores, la biblioteca va a contener objetos de las otras 3 clases y estas tendrán que interactuar entre ellas, algunas tendrán que contener objetos de otra clase (como usuario al pedir libros) y otras como trabajador tendrán que llamar a métodos de objetos de otras cases para cumplir su función.

Clases:
Libro:
Atributos: nro identificador, título, autor, estado.

Trabajador:
Atributos: nro identificador, nombre completo.

Usuario:
Atributos: nro identificador, nombre, libro_pedido.

Reglas de negocios:
1.- Cada Usuario solo puede pedir 1 libro a la vez, si quiere pedir otro libro debe devolver el primero.
2.- Los posibles estados del libro son “disponible” y “en uso”, esto cambia acorde si está prestado o no
3.- El usuario parte sin un libro y queda sin libro después de pedir y devolver uno, el atributo libro_pedido debe permitir recibir valores nulos.

Actividades.
1.- Crear el modelo.
Crear el modelo con las clases y sus atributos correspondientes, cada clase debe tener 1 constructor que recibe todos los atributos de la clase y otro constructor que no reciba atributos, los atributos deben ser seguros (privados) y tener sus getters y setters correspondientes.

2.- Crear los métodos de cada clase:

2.1- Libro:
-	RevisarEstado(): Retorna el estado del libro.
-	CambiarEstado(): Cambia el estado del libro, estos estados pueden ser: “disponible” o “en uso”, si el libro está “en uso” cambia el estado a “disponible” y viceversa.
-	Imprimir(): imprime en terminal los datos del libro.
     2.2- Usuario:
-	revisarPrestamo(): retorna true si existe un libro en libro_pedido y false si no.
-	Imprimir(): imprime en terminal los datos del usuario.

2.3- Trabajador:
-	PrestarLibro(usuario, libro): Llama al método .revisarEstado() del libro dado como argumento para revisar que el libro esté disponible, luego, llama al método .revisarPrestamo() del usuario para revisar que no tenga un libro en su posesión.
     Si el libro está disponible y el usuario no tiene libro, llama al método .cambiarEstado() del libro y agrega el libro al atributo libro_pedido de usuario.

-	retornarLibro(usuario,libro): Llama al método .revisarPrestamo() del usuario dado como argumento, si tiene un libro, compara el libro del usuario con el libro dado como argumento, si coincide, elimina el libro de libro_pedido del usuario y llama al método .cambiarEstado() del libro.
-	Imprimir(): imprime en terminal los datos del trabajador.


3.- Instanciar objetos de las clases.
Crear la biblioteca, un trabajador, un usuario, 2 libros y hacer que el usuario pida una copia de cada uno de los libros, para eso va a tener que pedir uno, devolverlo y luego pedir otro, también se puede revisar que las opciones negativas generan las salidas de terminal programadas.
