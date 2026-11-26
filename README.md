Ejercicio 19 - Motor Asíncrono de Eventos para Monitoreo de Servidores

Explicación del programa

En este ejercicio se implementó el patrón de diseño Observer mediante un bus centralizado de alertas indexado por tipo de incidencia, con suscripciones sincronizadas y aislamiento de excepciones por oyente, sin utilizar librerías externas ni imports.
El programa cuenta con:
- Una clase AlertaServidor que encapsula el tipo de alerta, la severidad y el detalle.
- Una interfaz ObservadorAlertaServidor con el método alRecibirAlerta(AlertaServidor alerta).
- Tres clases observadoras (ServicioAutoescalado, ServicioRespaldo y ServicioTelemetria) que ejecutan acciones ante las alertas recibidas.
- Una clase BusAlertasServidor que indexa los observadores por tipo de alerta, sincroniza el acceso y captura errores de forma individual.

Luego, dentro del método main, se suscriben servicios a tipos de alerta y se publican eventos de CPU y disco.

Lógica utilizada

La lógica del programa consiste en:
- Indexar los observadores por tipo de alerta en BusAlertasServidor para despachar solo a los oyentes registrados en esa categoría.
- Sincronizar suscripciones y copiar el arreglo de oyentes antes de notificar para evitar fallos ante cambios concurrentes.
- Aislar cada llamada a alRecibirAlerta con try-catch para que el error de un oyente no impida notificar al resto.

Resultado de la ejecución

La ejecución del programa muestra en la consola lo siguiente:
[AUTOESCALADO] [CRITICA] Levantando instancia adicional -> Nodo srv-01 al 92% de uso
[TELEMETRIA] Tipo: CPU al 90% | Severidad: CRITICA | Nodo srv-01 al 92% de uso
[RESPALDO] [ALTA] Redirigiendo escrituras a nodo espejo -> Sector dañado en /dev/sdb1
[TELEMETRIA] Tipo: Fallo de Disco | Severidad: ALTA | Sector dañado en /dev/sdb1

Captura de pantalla

<img width="1064" height="230" alt="image" src="https://github.com/user-attachments/assets/22cb0f9b-6a13-4919-9f72-ade3e1cc04ec" />
