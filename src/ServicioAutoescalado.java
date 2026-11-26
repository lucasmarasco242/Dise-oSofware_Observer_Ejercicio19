public class ServicioAutoescalado implements ObservadorAlertaServidor {
    private String tipoEsperado;

    public ServicioAutoescalado(String tipoEsperado) {
        this.tipoEsperado = tipoEsperado;
    }

    public void alRecibirAlerta(AlertaServidor alerta) throws Exception {
        if (alerta.getDetalle() == null || alerta.getDetalle().isEmpty()) {
            throw new Exception("Detalle vacío en ServicioAutoescalado.");
        }
        if (tipoEsperado.equals(alerta.getTipoAlerta())) {
            System.out.println("[AUTOESCALADO] [" + alerta.getSeveridad() + "] Levantando instancia adicional -> " + alerta.getDetalle());
        }
    }
}