// Creo el paquete 'model' para organizar todas las clases que forman parte del dominio del sistema (Criterio 1).
package model;

/**
* Esta clase representa la Direccion fisica de una persona.
 * La diseño para usarla luego dentro de la clase Persona, aplicando así la COMPOSICION (Criterio 3)
*/
public class Direccion {
    // Aplico encapsulamiento declarando los atributos como privados (Criterio 2)
    private String calle;
            private String numero;
            private String ciudad;

            // Defino el constructor para inicializar los atributos cuando cree una nueva Direccion (Criterio 2).

    // Creo este constructor para inicializar los atributos de una direccion cuando se crea un nuevo objeto.
    // En lugar de asignar directamente los valores, utilizo los setters que programe anteriormente.
    // De esta manera aplico las validaciones desde el momento en que se crea una direccion.

    public Direccion(String calle, String numero, String ciudad) {

        // Utilizo setCalle para comprobar que el nombre de la calle no sea nulo ni este vacio.
        setCalle(calle);

        // Utilizo setNumero para comprobar que el numero de la direccion contenga informacion valida.
        setNumero(numero);

        // Utilizo setCiudad para comprobar que el nombre de la ciudad no sea nulo ni este en blanco.
        setCiudad(ciudad);

    } // Aqui cierro el constructor de Direccion.


    // Creo los metodos Getters y Setters para poder acceder y modificar los atributos encapsulados (Criterio 2)
            public String getCalle() {
                return calle;
            }

    // Utilizo este setter para modificar el nombre de la calle que pertenece a una direccion.
    // Agrego una validacion para evitar guardar valores nulos, vacios o que solamente contengan espacios.
    public void setCalle(String calle) {

        // Primero compruebo si la calle es null o esta en blanco.
        // Utilizo el operador || porque basta con que una
        // de las condiciones se cumpla para rechazar el dato.
        if (calle == null || calle.isBlank()) {

            // Si el nombre de la calle no es valido,
            // lanzo una excepcion para informar el error
            // y evitar que se almacene informacion incorrecta.
            throw new IllegalArgumentException(
                    "El nombre de la calle no puede estar vacio."
            );

        } // Aqui cierro la condicion if.

        // Si el nombre de la calle supera la validacion,
        // finalmente lo guardo en el atributo de Direccion.
        this.calle = calle;

    } // Aqui cierro el metodo setCalle.

    public String getNumero() {
                return numero;
}

    // Utilizo este setter para modificar el numero correspondiente a una direccion.
    // Agrego una validacion basica para evitar que se guarden numeros nulos, vacios o con solo espacios.
    public void setNumero(String numero) {

        // Primero compruebo si el numero es null o si solamente contiene espacios en blanco.
        // Utilizo el operador || porque basta con que una de las condiciones sea verdadera.
        if (numero == null || numero.isBlank()) {

            // Si el numero no cumple con la validacion,
            // lanzo una excepcion para informar el error
            // y evitar almacenar informacion incorrecta.
            throw new IllegalArgumentException(
                    "El numero de la direccion no puede estar vacio."
            );

        } // Aqui cierro la condicion if.

        // Si el numero supera la validacion anterior,
        // finalmente lo guardo en el atributo de Direccion.
        this.numero = numero;

    } // Aqui cierro el metodo setNumero.

public String getCiudad() {
                return ciudad;
}

    // Utilizo este setter para modificar el nombre de la ciudad que pertenece a una direccion.
    // Agrego una validacion para evitar guardar ciudades nulas, vacias o que solamente contengan espacios.
    public void setCiudad(String ciudad) {

        // Primero compruebo si la ciudad es null o esta en blanco.
        // Utilizo el operador || porque basta con que se cumpla una condicion para rechazar el dato.
        if (ciudad == null || ciudad.isBlank()) {

            // Si el nombre de la ciudad no es valido, lanzo una excepcion para informar el error
            // y evitar almacenar informacion incorrecta.
            throw new IllegalArgumentException(
                    "El nombre de la ciudad no puede estar vacio."
            );

        } // Aqui cierro la condicion if.

        // Si la ciudad supera la validacion anterior,
        // finalmente guardo el valor en el atributo.
        this.ciudad = ciudad;

    } // Aqui cierro el metodo setCiudad.

// Sobrescribo el metodo toString() para retornar la direccion formateada al imprimirla en la consola (Criterio 2 Y 4).
@Override
    public String toString() {
                return calle + "#" + numero + ", " + ciudad;
}
}
