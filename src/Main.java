public class Main {
    public static void main(String[] args) {
        BusAlertasServidor bus = new BusAlertasServidor();

        ObservadorAlertaServidor escalado = new ServicioAutoescalado("CPU al 90%");
        ObservadorAlertaServidor respaldo = new ServicioRespaldo("Fallo de Disco");
        ObservadorAlertaServidor telemetria = new ServicioTelemetria();

        bus.suscribir("CPU al 90%", escalado);
        bus.suscribir("CPU al 90%", telemetria);
        bus.suscribir("Fallo de Disco", respaldo);
        bus.suscribir("Fallo de Disco", telemetria);

        bus.publicar(new AlertaServidor("CPU al 90%", "CRITICA", "Nodo srv-01 al 92% de uso"));
        bus.publicar(new AlertaServidor("Fallo de Disco", "ALTA", "Sector dañado en /dev/sdb1"));
    }
}