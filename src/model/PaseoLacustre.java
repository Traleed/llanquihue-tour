package model;

/** Servicio que identifica la embarcación utilizada en el paseo. */
public class PaseoLacustre extends ServicioTuristico {
    private String tipoEmbarcacion;

    public PaseoLacustre(String nombre, double duracionHoras, String tipoEmbarcacion) {
        super(nombre, duracionHoras);
        this.tipoEmbarcacion = tipoEmbarcacion;
    }

    public String getTipoEmbarcacion() {
        return tipoEmbarcacion;
    }

    @Override
    public String toString() {
        return "PaseoLacustre | " + super.toString()
                + " | Embarcacion: " + tipoEmbarcacion;
    }
}
