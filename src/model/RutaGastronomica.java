package model;

/** Servicio que agrega la cantidad de paradas de una ruta gastronómica. */
public class RutaGastronomica extends ServicioTuristico {
    private int numeroDeParadas;

    public RutaGastronomica(String nombre, double duracionHoras, int numeroDeParadas) {
        super(nombre, duracionHoras);
        this.numeroDeParadas = numeroDeParadas;
    }

    public int getNumeroDeParadas() {
        return numeroDeParadas;
    }

    @Override
    public String toString() {
        return "RutaGastronomica | " + super.toString()
                + " | Paradas: " + numeroDeParadas;
    }
}
