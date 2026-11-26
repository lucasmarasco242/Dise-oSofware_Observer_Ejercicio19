public class BusAlertasServidor {
    private String[] tipos = new String[20];
    private ObservadorAlertaServidor[][] oyentes = new ObservadorAlertaServidor[20][20];
    private int[] cantidades = new int[20];
    private int totalTipos = 0;

    public synchronized void suscribir(String tipoAlerta, ObservadorAlertaServidor observador) {
        if (tipoAlerta == null || observador == null) {
            return;
        }
        int indice = obtenerOCrearIndice(tipoAlerta);
        if (indice == -1 || cantidades[indice] >= oyentes[indice].length) {
            return;
        }
        for (int i = 0; i < cantidades[indice]; i++) {
            if (oyentes[indice][i] == observador) {
                return;
            }
        }
        oyentes[indice][cantidades[indice]] = observador;
        cantidades[indice]++;
    }

    public synchronized void desuscribir(String tipoAlerta, ObservadorAlertaServidor observador) {
        int indice = buscarIndice(tipoAlerta);
        if (indice == -1 || observador == null) {
            return;
        }
        for (int i = 0; i < cantidades[indice]; i++) {
            if (oyentes[indice][i] == observador) {
                for (int j = i; j < cantidades[indice] - 1; j++) {
                    oyentes[indice][j] = oyentes[indice][j + 1];
                }
                oyentes[indice][cantidades[indice] - 1] = null;
                cantidades[indice]--;
                return;
            }
        }
    }

    public void publicar(AlertaServidor alerta) {
        if (alerta == null || alerta.getTipoAlerta() == null) {
            return;
        }
        ObservadorAlertaServidor[] copia;
        int total;
        synchronized (this) {
            int indice = buscarIndice(alerta.getTipoAlerta());
            if (indice == -1) {
                return;
            }
            total = cantidades[indice];
            copia = new ObservadorAlertaServidor[total];
            for (int i = 0; i < total; i++) {
                copia[i] = oyentes[indice][i];
            }
        }
        for (int i = 0; i < total; i++) {
            try {
                copia[i].alRecibirAlerta(alerta);
            } catch (Exception e) {
                System.out.println("[BUS ERROR] Fallo en oyente para '" + alerta.getTipoAlerta() + "': " + e.getMessage());
            }
        }
    }

    private int buscarIndice(String tipoAlerta) {
        if (tipoAlerta == null) {
            return -1;
        }
        for (int i = 0; i < totalTipos; i++) {
            if (tipos[i].equals(tipoAlerta)) {
                return i;
            }
        }
        return -1;
    }

    private int obtenerOCrearIndice(String tipoAlerta) {
        int indice = buscarIndice(tipoAlerta);
        if (indice != -1) {
            return indice;
        }
        if (totalTipos >= tipos.length) {
            return -1;
        }
        tipos[totalTipos] = tipoAlerta;
        cantidades[totalTipos] = 0;
        totalTipos++;
        return totalTipos - 1;
    }
}
