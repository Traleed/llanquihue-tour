package ui;

import data.GestorServicios;
import model.ServicioTuristico;

/** Ejecuta la demostración de herencia simple de la semana 6. */
public class Main {
    public static void main(String[] args) {
        System.out.println("LLANQUIHUE TOUR - SERVICIOS TURISTICOS");
        System.out.println("Semana 6: herencia simple\n");

        ServicioTuristico[] servicios = GestorServicios.crearServiciosDePrueba();

        // Cada objeto utiliza el toString() definido en su propia subclase.
        for (ServicioTuristico servicio : servicios) {
            System.out.println(servicio.toString());
        }
    }
}
