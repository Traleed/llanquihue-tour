// Sigo en el paquete 'model' (Criterio 1).
package model;

/**
 * Creo la clase Empleado usando 'extends Persona' para aplicar HERENCIA (Criterio 2).
 * De esta forma reutilizo la estructura de Persona y agrego atributos propios del trabajo.
 */
public class Empleado extends Persona {

    // Atributos privados propios de un Empleado (Criterio 2).
    private String cargo;
    private double sueldoBase;

    // Constructor de Empleado (Criterio 2).

    // Creo este constructor para inicializar los datos de un empleado cuando se crea un nuevo objeto.
    // Como Empleado hereda de Persona, utilizo super para aprovechar su constructor y sus validaciones.
    // Tambien utilizo los setters para validar los atributos propios del empleado antes de guardarlos.
    public Empleado(String rut, String nombre, String email,
                    Direccion direccion, String cargo, double sueldoBase) {

        // Utilizo super para llamar al constructor de Persona.
        // De esta forma inicializo y valido los datos heredados: RUT, nombre, correo y direccion.
        super(rut, nombre, email, direccion);

        // Utilizo setCargo para comprobar que el cargo no sea nulo ni contenga solamente espacios.
        setCargo(cargo);

        // Utilizo setSueldoBase para comprobar que el sueldo no sea negativo y sea un numero valido.
        setSueldoBase(sueldoBase);

    } // Aqui cierro el constructor de Empleado.


    // Getters y Setters de los atributos propios de Empleado (Criterio 2).
    public String getCargo() {
        return cargo;
    }


    // Utilizo este setter para modificar el cargo que desempeña un empleado dentro de la agencia.
    // Agrego una validacion para evitar guardar cargos nulos, vacios o que solamente contengan espacios.
    public void setCargo(String cargo) {

        // Primero compruebo que el cargo no sea null ni contenga solamente espacios en blanco.
        // Utilizo || porque basta con que una de las condiciones se cumpla para rechazar el dato.
        if (cargo == null || cargo.isBlank()) {

            // Si el cargo no cumple con la validacion, lanzo una excepcion para informar el error
            // y evitar almacenar informacion incorrecta.
            throw new IllegalArgumentException(
                    "El cargo del empleado no puede estar vacio."
            );

        } // Aqui cierro la condicion if.

        // Si el cargo supera la validacion anterior, finalmente lo guardo en el atributo de Empleado.
        this.cargo = cargo;

    } // Aqui cierro el metodo setCargo.


    public double getSueldoBase() {
        return sueldoBase;
    }


    // Utilizo este setter para modificar el sueldo base que recibe un empleado dentro de la agencia.
    // Agrego una validacion para evitar guardar sueldos negativos o valores numericos que no sean validos.
    public void setSueldoBase(double sueldoBase) {

        // Primero compruebo si el sueldo es menor que cero.
        // Tambien utilizo Double.isFinite para verificar que el valor sea un numero finito.
        // Utilizo || porque basta con que una de las condiciones se cumpla para rechazar el dato.
        if (sueldoBase < 0 || !Double.isFinite(sueldoBase)) {

            // Si el sueldo no cumple con la validacion,
            // lanzo una excepcion para informar el error
            // y evitar almacenar informacion incorrecta.
            throw new IllegalArgumentException(
                    "El sueldo base debe ser un numero valido y no negativo."
            );

        } // Aqui cierro la condicion if.

        // Si el sueldo supera la validacion anterior, finalmente lo guardo en el atributo de Empleado.
        this.sueldoBase = sueldoBase;

    } // Aqui cierro el metodo setSueldoBase.


    // Sobrescribo toString() reutilizando los datos de la clase Persona con super.toString() (Criterio 2 y 4).
    @Override
    public String toString() {
        return super.toString() + " | Cargo: " + cargo + " | Sueldo: $" + sueldoBase;
    }
}