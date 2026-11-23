// Sigo dentro del paquete 'model' para mantener las clases agrupadas (Criterio 1).
package model;

/**
 * Esta clase es la CLase Base general para representar a cualquier persona dentro de LLanquihue Tour (Criterio 2).
 */
public class Persona {

    // Atributos privados para cumplir con el encapsulamiento (Criterio 2).
    private String rut;
    private String nombre;
    private String email;

    // Aqui aplico COMPOSICION: la clase Persona incluye un atributo de tipo Direccion {Criterio 3).
    // Esto representa logicamente que "toda Persona tiene una Direccion".
    private Direccion direccion;

    // Constructor de la clase Persona para inicializar todos sus atributos, incluyendo la Direccion (Criterio 2).

    // Creo este constructor para inicializar los atributos
    // de una persona cuando se crea un nuevo objeto.
    // En lugar de asignar los valores directamente, utilizo los setters que programe anteriormente.
    // De esta manera tambien aplico las validaciones
    // desde el momento en que se crea la persona.

    public Persona(String rut, String nombre,
                   String email, Direccion direccion) {

        // Utilizo setRut para guardar el RUT y comprobar
        // que no sea nulo ni este vacio.
        setRut(rut);

        // Utilizo setNombre para comprobar que el nombre
        // sea valido antes de guardarlo.
        setNombre(nombre);

        // Utilizo setEmail para comprobar que el correo
        // no este vacio y contenga el simbolo @.
        setEmail(email);

        // Utilizo setDireccion para comprobar que
        // la persona tenga un objeto Direccion asociado.
        setDireccion(direccion);

    } // Aqui cierro el constructor de Persona.


    // Metodos Getters y Setters de la clase Persona (Criterio 2).

    public String getRut() {
        return rut;
    }


    // Utilizo este setter para modificar el RUT de una persona.
    // Agrego una validacion basica para evitar que se guarden
    // valores nulos, vacios o que solo contengan espacios.

    public void setRut(String rut) {

        // Primero compruebo que el RUT no sea null ni contenga solamente espacios en blanco.
        // Utilizo el operador || porque basta con que una de las condiciones sea verdadera.
        if (rut == null || rut.isBlank()) {

            // Si el RUT no cumple con la validacion, lanzo una excepcion para informar el error
            // y evitar guardar informacion incorrecta.
            throw new IllegalArgumentException(
                    "El RUT no puede estar vacio."
            );

        } // Aqui cierro la condicion if.

        // Si el RUT supera la validacion anterior,
        // finalmente lo guardo en el atributo de Persona.
        this.rut = rut;

    } // Aqui cierro el metodo setRut.

public String getNombre() {
        return nombre;
}
    // Utilizo este setter para modificar el nombre de una persona.
    // Agrego una validacion para evitar que se guarden nombres
    // nulos, vacios o que solamente contengan espacios.
    public void setNombre(String nombre) {

        // Primero compruebo si el nombre es null o esta en blanco.
        // Utilizo el operador || porque basta con que se cumpla
        // una de las dos condiciones para considerar el dato invalido.
        if (nombre == null || nombre.isBlank()) {

            // Si el nombre no es valido, lanzo una excepcion
            // para informar que no se puede guardar ese dato.
            // De esta manera evito almacenar informacion incorrecta.
            throw new IllegalArgumentException(
                    "El nombre no puede estar vacio."
            );

        } // Aqui cierro la condicion if.

        // Si el nombre supera la validacion anterior,
        // finalmente lo guardo en el atributo de la persona.
        this.nombre = nombre;

    } // Aqui cierro el metodo setNombre.
public String getEmail() {
        return email;
}

// Utilizo este setter para modificar el correo electronico de una persona cuando sea necesario.

    // Utilizo este setter para modificar el correo electronico
    // de una persona. Agrego una validacion basica para evitar
    // guardar correos vacios o que no tengan el simbolo @.
    public void setEmail(String email) {

        // Primero compruebo que el correo no sea null,
        // que no este vacio y que contenga el simbolo @.
        // Utilizo || porque basta con que una de estas
        // condiciones se cumpla para rechazar el dato.
        if (email == null || email.isBlank()
                || !email.contains("@")) {

            // Si el correo no cumple con las condiciones,
            // lanzo una excepcion para informar el error
            // y evitar guardar informacion incorrecta.
            throw new IllegalArgumentException(
                    "El correo electronico no es valido."
            );

        } // Aqui cierro la condicion if.

        // Si el correo supera la validacion anterior,
        // finalmente lo guardo en el atributo de Persona.
        this.email = email;

    } // Aqui cierro el metodo setEmail.

public Direccion getDireccion() {
        return direccion;
}


    // Este setter me permite modificar la direccion asociada a una persona mediante un objeto Direccion.

    // Utilizo este setter para modificar la direccion
    // asociada a una persona mediante un objeto Direccion.
    // Agrego una validacion para evitar que se guarden
    // referencias nulas que puedan causar errores.

    public void setDireccion(Direccion direccion) {

        // Primero compruebo si el objeto Direccion
        // recibido es null, es decir, si no existe
        // una referencia a una direccion.

        if (direccion == null) {

            // Si la direccion es null, lanzo una excepcion
            // para informar que no se puede guardar
            // una persona sin una direccion asociada.

            throw new IllegalArgumentException(
                    "La direccion no puede ser nula."
            );

        } // Aqui cierro la condicion if.

        // Si el objeto Direccion supera la validacion,
        // finalmente lo guardo en el atributo de Persona.

        this.direccion = direccion;

    } // Aqui cierro el metodo setDireccion.

// Sobrescribo toString() para mostrar los datos de la Persona e invocar el toString de Direccion (Criterio 2 y 4).
    @Override
    public  String toString() {
        return "RUT: " + rut + " | Nombre: " + nombre + " | Email: " + email + " | Direccion: " + direccion.toString();
    }
}
