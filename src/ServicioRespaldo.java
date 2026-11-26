public class ServicioRespaldo implements ObservadorAlertaServidor {
    private String tipoEsperado;

    public ServicioRespaldo(String tipoEsperado) {
        this.tipoEsperado = tipoEsperado;
    }

    public void alRecibirAlerta(AlertaServidor alerta) throws Exception {
        if (alerta.getDetalle() == null || alerta.getDetalle().isEmpty()) {
            throw new Exception("Detalle vacío en ServicioRespaldo.");
        }
        if (tipoEsperado.equals(alerta.getTipoAlerta())) {
            System.out.println("[RESPALDO] [" + alerta.getSeveridad() + "] Redirigiendo escrituras a nodo espejo -> " + alerta.getDetalle());
        }
    }
}