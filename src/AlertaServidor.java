public class AlertaServidor {
    private String tipoAlerta;
    private String severidad;
    private String detalle;

    public AlertaServidor(String tipoAlerta, String severidad, String detalle) {
        this.tipoAlerta = tipoAlerta;
        this.severidad = severidad;
        this.detalle = detalle;
    }

    public String getTipoAlerta() {
        return tipoAlerta;
    }

    public String getSeveridad() {
        return severidad;
    }

    public String getDetalle() {
        return detalle;
    }
}