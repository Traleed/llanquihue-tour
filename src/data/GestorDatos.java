package data;
//======================================================================================================================
//
//                                        IMPORTACIONES DE JAVA
//
//======================================================================================================================
// Importo la clase Tour que cree en el paquete model.
// La necesito para poder crear objetos de tipo Tour utilizando los datos que leere desde el archivo.
import  model.Tour;

// Importo BufferedReader porque me permite leer el archivo de texto una linea a la vez.
import java.io.BufferedReader;

// Importo FileReader para abrir y leer el contenido del archivo tours.txt que tengo en resources.
import java.io.FileReader;

// Importo IOException para poder manejar los errores que podrian ocurrir al intentar leer el archivo.
import java.io.IOException;

// Importo Arraylist para guardar los objetos Tour en una lista que puede aumentar su tamano
import java.util.ArrayList;
//======================================================================================================================
//
//                                         CLASE GESTORDATOS
//
//======================================================================================================================

public class GestorDatos {
    //==================================================================================================================
    // METODO PARA CARGAR LOS TOURS
    //==================================================================================================================

    // Creo este metodo para leer la informacion del archivo tours.txt y convertir cada registro en un objeto
    // de la clase Tour.
    // Utilizo static para llamarlo desde Main sin tener que crear un objeto en GestorDatos.
    public static ArrayList<Tour>
    cargarTours() {
        // Creo un Arraylist vacio para almacenar todos los tours que lea el archivo.
        ArrayList<Tour> listaTours = new ArrayList<>();

        // Guardo la ruta del archivo de texto donde se encuentra la informacion.
        String ruta = "resources/tours.txt";


        // Utilizo try para intentar abrir y leer el archivo.
        // FileReader se encarga de abrirlo y BufferedReader me permite leer su contenido linea por linea.
        // Al usar esta estructura, el archivo se cierra automaticamente cuando termina la lectura.
        try (BufferedReader lector =
                     new BufferedReader(new FileReader(ruta))) {

            // Declaro una variable String para guardar temporalmente cada linea que vaya leyendo.
            String linea;

            // Creo un contador para identificar el numero de linea que estoy leyendo del archivo.
            // Esto me ayudara a mostrar donde ocurre un error si encuentro un registro incorrecto.
            int numeroLinea = 0;


            // Recorro el archivo linea por linea mientras existan registros disponibles.
            while ((linea = lector.readLine()) != null) {

                // Aumento el contador cada vez que leo una nueva linea del archivo.
                numeroLinea++;

                // Si encuentro una linea vacia, utilizo continue para pasar a la siguiente.
                if (linea.isBlank()) {
                    continue;
                }

                // Separo los datos utilizando el punto y coma.
                // Uso -1 para conservar tambien los campos vacios.
                String[] datos = linea.split(";", -1);

                // Compruebo que cada registro tenga
                // exactamente tres datos.
                if (datos.length != 3) {
                    System.out.println(
                            "Formato incorrecto en linea " + numeroLinea
                    );
                    continue;
                }

                // Utilizo try para controlar los posibles errores al convertir y validar los datos.
                try {

                    // Obtengo el nombre y el tipo del tour.
                    // Con trim elimino espacios innecesarios al principio y al final del texto.
                    String nombre = datos[0].trim();
                    String tipo = datos[1].trim();

                    // Convierto el precio de texto a entero.
                    int precio = Integer.parseInt(datos[2].trim());

                    // Creo un objeto Tour utilizando su constructor.
                    // El constructor aplicara las validaciones que programe anteriormente.
                    Tour tour = new Tour(nombre, tipo, precio);

                    // Si los datos son validos, agrego el objeto a mi ArrayList.
                    listaTours.add(tour);

                } catch (IllegalArgumentException e) {

                    // Capturo errores de conversion o validacion.
                    // Muestro la linea y el motivo del problema.
                    // Asi puedo continuar leyendo los demas tours.
                    System.out.println(
                            "Error en linea " + numeroLinea
                                    + ": " + e.getMessage()
                    );

                } // Aqui cierro el catch de validacion.

            } // Aqui cierro el ciclo while.


        } catch (IOException e) {

            // Utilizo catch para controlar posibles errores al abrir o leer el archivo de texto.
            // getMessage() me permite conocer la causa.
            System.out.println("Error al leer el archivo: "
                    + e.getMessage());

        } // Aqui cierro el bloque catch.


        // Devuelvo la lista con todos los tours que logre cargar correctamente desde el archivo.
        // Los registros invalidos fueron descartados para evitar errores durante la ejecucion.
        return listaTours;


    } // Aqui cierro el metodo cargarTours.

} // Aqui cierro la clase GestorDatos.
