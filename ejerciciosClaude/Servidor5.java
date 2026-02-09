package ejerciciosClaude;

import java.net.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * SERVIDOR5 - Servidor UDP de Informacion del Sistema
 *
 * ================================================================
 * DIFERENCIAS CLAVE ENTRE TCP (Ejemplos 1-4) y UDP (Ejemplo 5):
 * ================================================================
 *
 * TCP (Transmission Control Protocol):
 * - Orientado a CONEXION (como una llamada telefonica)
 * - Confiable: garantiza entrega de datos
 * - Orden garantizado: los paquetes llegan en orden
 * - Control de flujo y congestion
 * - Mas lento debido a overhead de conexion
 * - Usa Socket y ServerSocket
 * - Ejemplo: HTTP, FTP, Email
 *
 * UDP (User Datagram Protocol):
 * - SIN CONEXION (como enviar una carta postal)
 * - No confiable: no garantiza entrega
 * - Sin orden garantizado: pueden llegar desordenados
 * - Sin control de flujo
 * - Mas rapido y ligero
 * - Usa DatagramSocket y DatagramPacket
 * - Ejemplo: DNS, streaming de video, juegos online
 *
 * ================================================================
 *
 * Funcionalidad de este servidor:
 * - Escucha en puerto 5004 usando UDP
 * - Responde a comandos:
 *   * HORA -> Devuelve la hora actual
 *   * FECHA -> Devuelve la fecha actual
 *   * PING -> Devuelve PONG con timestamp
 *   * INFO -> Devuelve informacion del servidor
 * - NO mantiene conexion con clientes
 * - Cada mensaje es independiente (datagrama)
 */
public class Servidor5 {
    private static final int PUERTO = 5004;
    private static final int TAMANIO_BUFFER = 1024;

    public static void main(String[] args) {
        System.out.println("=========================================================");
        System.out.println("[SERVIDOR5-UDP] Servidor de Informacion del Sistema");
        System.out.println("=========================================================");
        System.out.println("[SERVIDOR5-UDP] Protocolo: UDP (sin conexion)");
        System.out.println("[SERVIDOR5-UDP] Puerto: " + PUERTO);
        System.out.println("[SERVIDOR5-UDP] Iniciando servidor...\n");

        try {
            // Crear DatagramSocket (NO ServerSocket como en TCP)
            // DatagramSocket puede enviar Y recibir paquetes
            DatagramSocket socket = new DatagramSocket(PUERTO);
            System.out.println("[SERVIDOR5-UDP] Servidor UDP activo");
            System.out.println("[SERVIDOR5-UDP] Esperando datagramas...\n");

            // Buffer para recibir datos
            byte[] bufferRecepcion = new byte[TAMANIO_BUFFER];

            int contadorPeticiones = 0;

            // Bucle infinito para procesar datagramas
            while (true) {
                // Crear paquete para recibir datos
                // En UDP no hay "accept()" como en TCP
                DatagramPacket paqueteRecibido = new DatagramPacket(
                    bufferRecepcion,
                    bufferRecepcion.length
                );

                // RECIBIR datagrama (se bloquea hasta recibir uno)
                socket.receive(paqueteRecibido);
                contadorPeticiones++;

                // Obtener informacion del cliente que envio el datagrama
                InetAddress direccionCliente = paqueteRecibido.getAddress();
                int puertoCliente = paqueteRecibido.getPort();

                // Extraer el mensaje del paquete
                String mensajeRecibido = new String(
                    paqueteRecibido.getData(),
                    0,
                    paqueteRecibido.getLength()
                ).trim();

                System.out.println("-----------------------------------------------------");
                System.out.println("  [PETICION #" + contadorPeticiones + "]");
                System.out.println("  Origen: " + direccionCliente + ":" + puertoCliente);
                System.out.println("  Comando: " + mensajeRecibido);

                // Procesar el comando y generar respuesta
                String respuesta = procesarComando(mensajeRecibido);

                // Preparar respuesta para enviar
                byte[] bufferEnvio = respuesta.getBytes();

                // Crear paquete de respuesta
                // IMPORTANTE: Debemos especificar la direccion y puerto del cliente
                DatagramPacket paqueteEnvio = new DatagramPacket(
                    bufferEnvio,
                    bufferEnvio.length,
                    direccionCliente,  // Direccion del cliente
                    puertoCliente      // Puerto del cliente
                );

                // ENVIAR respuesta al cliente
                socket.send(paqueteEnvio);

                System.out.println("  Respuesta: " + respuesta);
                System.out.println("-----------------------------------------------------\n");

                // Limpiar buffer para proxima recepcion
                bufferRecepcion = new byte[TAMANIO_BUFFER];
            }

            // Nota: Este codigo nunca se alcanza en este ejemplo
            // socket.close();

        } catch (Exception e) {
            System.err.println("[SERVIDOR5-UDP] Error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Procesa los comandos recibidos y genera la respuesta apropiada
     *
     * @param comando Comando recibido del cliente
     * @return Respuesta a enviar al cliente
     */
    private static String procesarComando(String comando) {
        comando = comando.toUpperCase().trim();

        switch (comando) {
            case "HORA":
                // Retornar hora actual
                DateTimeFormatter formatoHora = DateTimeFormatter.ofPattern("HH:mm:ss");
                return "HORA: " + LocalDateTime.now().format(formatoHora);

            case "FECHA":
                // Retornar fecha actual
                DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                return "FECHA: " + LocalDateTime.now().format(formatoFecha);

            case "PING":
                // Responder con PONG y timestamp
                long timestamp = System.currentTimeMillis();
                return "PONG " + timestamp;

            case "INFO":
                // Informacion del servidor
                return "Servidor UDP Java - Puerto 5004 - Activo";

            case "AYUDA":
            case "HELP":
                // Lista de comandos disponibles
                return "Comandos: HORA | FECHA | PING | INFO | AYUDA | SALIR";

            case "SALIR":
            case "EXIT":
                return "Adios! (El servidor sigue activo para otros clientes)";

            default:
                // Comando no reconocido
                return "ERROR: Comando no reconocido. Envia AYUDA para ver comandos disponibles.";
        }
    }
}
