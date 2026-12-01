package data;

import model.ExcursionCultural;
import model.PaseoLacustre;
import model.RutaGastronomica;
import model.ServicioTuristico;

/** Crea los datos de ejemplo para probar la jerarquía de servicios. */
public class GestorServicios {

    /** Devuelve un arreglo con dos servicios de cada subclase. */
    public static ServicioTuristico[] crearServiciosDePrueba() {
        return new ServicioTuristico[] {
            new RutaGastronomica("Sabores de Llanquihue", 3.0, 4),
            new RutaGastronomica("Cocina de Frutillar", 4.0, 5),
            new PaseoLacustre("Navegacion Lago Llanquihue", 2.0, "Catamaran"),
            new PaseoLacustre("Atardecer en el lago", 1.5, "Lancha"),
            new ExcursionCultural("Patrimonio de Frutillar", 2.5, "Museo Colonial Aleman"),
            new ExcursionCultural("Historia de Puerto Varas", 3.0, "Iglesia del Sagrado Corazon")
        };
    }
}
