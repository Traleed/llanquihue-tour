// Creo un paquete independiente llamado 'app' para separar la ejecucion del modelo (Criterio 1).
package app;

// Importo GestorDatos para utilizar el metodo que lee los tours desde el archivo de texto.
import data.GestorDatos;

// Importo Tour para trabajar con los objetos que representan los servicios turisticos.
import model.Tour;

// Importo ArrayList para almacenar y recorrer la lista de tours que devuelve GestorDatos.
import java.util.ArrayList;

// Importo las clases que diseñé en el paquete 'model' para poder usarlas aqui
import model.Direccion;
import model.Empleado;
import model.Persona;

import javax.swing.*;

/**
 * Clase principal desde donde ejecuto y pruebo el proyecto (Criterio 4).
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println(" SISTEMA DE GESTION - AGENCIA LLANQUIHUE TOUR");
        System.out.println("==================================================\n");

        // Creo las instancias de Direccion que usare como componentes de las personas (Criterio 3).
        Direccion dirCliente = new Direccion("Baquedano", "123", "Llanquihue");
        Direccion dirGuia = new Direccion("San Martin", "456", "Puerto Varas");
        Direccion dirAdmin = new Direccion("Pedro Montt", "789", "Frutillar");

        // Creo 3 instancias de objetos para probar el sistema (Criterio 4).

        // Objeto 1: Una persona normal (Cliente) a la que le paso la direccion dirCLiente
        Persona cliente = new Persona("15.123.456-7", "Carlos Mendoza", "carlos@gmail.com", dirCliente);

        // Objeto 2: Un Empleado (Guia Turistico) que hereda de Persona
        Empleado guia = new Empleado("18.987.654-3", "Sofia Valenzuela", "sofia@llanquihuetour.cl", dirGuia, "Guia de Montaña", 750000);

        // Objeto 3: Otro Empleado (Administradora) que tambien hereda Persona.
        Empleado administradora = new Empleado("12.345.678-9", "Loreto Silva", "lsilva@llanquihuetour.cl", dirAdmin, "Jefa de Operaciones", 1200000);

        // Imprimo los objetos en consola usando su metodo toString() para verificar la salida (Criterio 4)
        // --- IMPRESION ORGANIZADA EN CONSOLA ---

        System.out.println("==================================================");
        System.out.println("            REGISTRO DE CLIENTES                  ");
        System.out.println("==================================================");
        System.out.println(cliente.toString());
        System.out.println();

        System.out.println("==================================================");
        System.out.println("            REGISTRO DE EMPLEADOS                 ");
        System.out.println("==================================================");
        System.out.println(guia.toString());
        System.out.println(administradora.toString());
        System.out.println("==================================================");
        System.out.println();

        System.out.println("Prueba de clases ejecutada correctamente.");

        //==================================================================================================================
        //
        //                                  REGISTRO DE TOURS
        //
        //==================================================================================================================

        // Obtengo la lista de tours utilizando el metodo cargarTours que programe en GestorDatos.
        ArrayList<Tour> listaTours =
                GestorDatos.cargarTours();

        // Utilizo un ciclo for-each para recorrer todos los objetos Tour almacenados en el ArrayList.
        for (Tour tour : listaTours) {

            // Utilizo println para mostrar los datos de cada tour mediante su metodo toString.
            System.out.println(tour);
        }

        //==================================================================================================================
        //
        //                                  FILTRO DE TOURS GASTRONOMICOS
        //
        //==================================================================================================================

        System.out.println();
        System.out.println("=============================================================================================");
        System.out.println("                             TOURS GASTRONOMICOS                                             ");
        System.out.println("=============================================================================================");

        // Recorro nuevamente la lista para buscar solamente los tours de tipo Gastronomicos.
        for (Tour tour : listaTours) {
            // Uso equalIgnoreCase para comparar el tipo sin importar las mayusculas o minusculas.
            if (tour.getTipo().equalsIgnoreCase("Gastronomico")) {

                //Si cumple la condicion, muestro el tour.
                System.out.println(tour);
            }
        }

        //========================================================
        //            PRUEBA DE VALIDACION CON TRY-CATCH
        //========================================================

        // Realizo esta prueba para comprobar que el sistema
        // detecta un tour con un precio negativo.
        // Utilizo try-catch para controlar la excepcion
        // sin interrumpir la ejecucion del programa.
        System.out.println();
        System.out.println("========== PRUEBA DE VALIDACION ==========");

        try {

            // Intento crear un tour con un precio invalido para comprobar la validacion del constructor.
            Tour tourPrueba = new Tour(
                    "Tour de Prueba", "Lacustre", -5000
            );

            // Esta linea solo se ejecutaria si los datos fueran aceptados por el constructor.
            System.out.println(tourPrueba);

        } catch (IllegalArgumentException e) {

            // Capturo la excepcion que genera el precio negativo y muestro el mensaje del error.
            System.out.println(
                    "Validacion detectada: " + e.getMessage()
            );

        } // Aqui cierro el bloque catch.

    }
}
