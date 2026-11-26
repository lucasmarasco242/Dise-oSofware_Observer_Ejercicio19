public class ServicioTelemetria implements ObservadorAlertaServidor {
    public void alRecibirAlerta(AlertaServidor alerta) throws Exception {
        if (alerta.getDetalle() == null || alerta.getDetalle().isEmpty()) {
            throw new Exception("Detalle vacío en ServicioTelemetria.");
        }
        System.out.println("[TELEMETRIA] Tipo: " + alerta.getTipoAlerta() + " | Severidad: " + alerta.getSeveridad() + " | " + alerta.getDetalle());
    }
}