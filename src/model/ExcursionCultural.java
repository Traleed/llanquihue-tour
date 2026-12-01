package model;

/** Servicio que incorpora el lugar histórico de la excursión. */
public class ExcursionCultural extends ServicioTuristico {
    private String lugarHistorico;

    public ExcursionCultural(String nombre, double duracionHoras, String lugarHistorico) {
        super(nombre, duracionHoras);
        this.lugarHistorico = lugarHistorico;
    }

    public String getLugarHistorico() {
        return lugarHistorico;
    }

    @Override
    public String toString() {
        return "ExcursionCultural | " + super.toString()
                + " | Lugar historico: " + lugarHistorico;
    }
}
