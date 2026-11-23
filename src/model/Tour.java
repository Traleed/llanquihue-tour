package model;
// En esta clase voy a representar los tours que ofrece la agencia LLanquihue Tour.
// Cada Tour tendra un nombre, un tipo y un precio.

public class Tour {
    // Declaro los atributos como privados para proteger los datos y acceder a ellos mediante metodos.
    private String nombre;
    private String tipo;
    private int precio;

    // Creo un constructor para asignar los datos al momento de crear un nuevo tour.

    // Creo este constructor para inicializar los atributos de un tour cuando se crea un nuevo objeto.
    // En lugar de asignar los valores directamente, utilizo los setters que programe anteriormente.
    // De esta manera aplico las validaciones desde el momento en que se crea un tour.
    public Tour(String nombre, String tipo, int precio) {

        // Utilizo setNombre para comprobar que el nombre del tour no sea nulo ni este vacio.
        setNombre(nombre);

        // Utilizo setTipo para comprobar que la categoria del tour contenga informacion valida.
        setTipo(tipo);

        // Utilizo setPrecio para evitar que se guarden precios negativos en el sistema.
        setPrecio(precio);

    } // Aqui cierro el constructor de Tour.


    // Los getters permiten consultar los datos del tour.
    public String getNombre() {
        return nombre;
    }
    public String getTipo() {
        return tipo;
    }
    public int getPrecio() {
        return precio;
    }

    // Los setters permiten modificar los datos de un tour despues de haberlo creado.

    // Utilizo este setter para modificar el nombre de un tour que ofrece la agencia Llanquihue Tour.
    // Agrego una validacion para evitar guardar nombres nulos, vacios o que solamente contengan espacios.
    public void setNombre(String nombre) {

        // Primero compruebo que el nombre no sea null ni contenga solamente espacios en blanco.
        // Utilizo el operador || porque basta con que una de las condiciones se cumpla para rechazar el dato.
        if (nombre == null || nombre.isBlank()) {

            // Si el nombre del tour no es valido, lanzo una excepcion para informar el error
            // y evitar almacenar informacion incorrecta.
            throw new IllegalArgumentException(
                    "El nombre del tour no puede estar vacio."
            );

        } // Aqui cierro la condicion if.

        // Si el nombre supera la validacion anterior, finalmente lo guardo en el atributo de Tour.
        this.nombre = nombre;

    } // Aqui cierro el metodo setNombre.


    // Utilizo este setter para modificar el tipo de tour que ofrece la agencia Llanquihue Tour.
    // Agrego una validacion para evitar guardar categorias nulas, vacias o que solamente contengan espacios.
    public void setTipo(String tipo) {

        // Primero compruebo que el tipo de tour no sea null ni contenga solamente espacios en blanco.
        // Utilizo el operador || porque basta con que una de las condiciones se cumpla para rechazar el dato.
        if (tipo == null || tipo.isBlank()) {

            // Si el tipo de tour no cumple con la validacion, lanzo una excepcion para informar el error
            // y evitar almacenar informacion incorrecta.
            throw new IllegalArgumentException(
                    "El tipo de tour no puede estar vacio."
            );

        } // Aqui cierro la condicion if.

        // Si el tipo de tour supera la validacion anterior, finalmente lo guardo en el atributo de Tour.
        this.tipo = tipo;

    } // Aqui cierro el metodo setTipo.


    // Utilizo este setter para modificar el precio de un tour que ofrece la agencia Llanquihue Tour.
    // Agrego una validacion para evitar guardar precios negativos, ya que no tendrian sentido en este sistema.
    public void setPrecio(int precio) {

        // Primero compruebo si el precio es menor que cero.
        // Utilizo el operador < para comparar el valor recibido con el numero cero.
        if (precio < 0) {

            // Si el precio es negativo, lanzo una excepcion para informar el error y evitar almacenar
            // un valor incorrecto en el objeto Tour.
            throw new IllegalArgumentException(
                    "El precio del tour no puede ser negativo."
            );

        } // Aqui cierro la condicion if.

        // Si el precio supera la validacion anterior, finalmente lo guardo en el atributo del tour.
        this.precio = precio;

    } // Aqui cierro el metodo setPrecio.


    // Sobrescribo toString para mostrar los datos del tour de forma ordenada en la consola.
    @Override
    public String toString() {
        return "Nombre: " + nombre +
                " | Tipo: " + tipo +
                " | Precio: $" + precio;
    }
}
