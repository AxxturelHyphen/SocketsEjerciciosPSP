package ejerciciosClaude;

import java.net.*;
import java.util.Scanner;

/**
 * CLIENTE5 - Cliente UDP de Informacion del Sistema
 *
 * ================================================================
 * COMPARACION: Cliente TCP vs Cliente UDP
 * ================================================================
 *
 * Cliente TCP (Ejemplos 1-4):
 * 1. Crear Socket y CONECTAR al servidor
 * 2. Establecer conexion (handshake de 3 vias)
 * 3. Obtener streams de entrada/salida
 * 4. Enviar/recibir datos a traves de los streams
 * 5. Cerrar conexion
 *
 * Cliente UDP (Este ejemplo):
 * 1. Crear DatagramSocket (sin conectar)
 * 2. Crear DatagramPacket con datos y direccion destino
 * 3. Enviar paquete con send()
 * 4. Recibir respuesta con receive()
 * 5. Cerrar socket
 * -> NO hay conexion establecida
 * -> Cada paquete es independiente
 * -> Mas rapido pero menos confiable
 *
 * ================================================================
 *
 * Funcionalidad de este cliente:
 * - Se conecta al servidor UDP en localhost:5004
 * - Permite enviar comandos interactivos
 * - Cada comando es un datagrama independiente
 * - No mantiene conexion persistente con el servidor
 * - Espera respuesta despues de cada envio
 */
public class Cliente5 {
    private static final String HOST = "localhost";
    private static final int PUERTO = 5004;
    private static final int TAMANIO_BUFFER = 1024;
    private static final int TIMEOUT = 5000; // 5 segundos

    public static void main(String[] args) {
        System.out.println("=========================================================");
        System.out.println("[CLIENTE5-UDP] Cliente de Informacion del Sistema");
        System.out.println("=========================================================");
        System.out.println("[CLIENTE5-UDP] Protocolo: UDP (sin conexion)");
        System.out.println("[CLIENTE5-UDP] Servidor: " + HOST + ":" + PUERTO);
        System.out.println();

        try {
            // Crear DatagramSocket para enviar/recibir datagramas
            // NOTA: NO establecemos conexion como en TCP
            DatagramSocket socket = new DatagramSocket();

            // Establecer timeout para evitar espera infinita
            socket.setSoTimeout(TIMEOUT);

            // Obtener direccion del servidor
            InetAddress direccionServidor = InetAddress.getByName(HOST);

            System.out.println("[CLIENTE5-UDP] Socket UDP creado");
            System.out.println("[CLIENTE5-UDP] Listo para enviar datagramas\n");

            // Mostrar ayuda
            mostrarAyuda();

            Scanner scanner = new Scanner(System.in);
            int contadorEnvios = 0;

            while (true) {
                System.out.print("\nComando> ");
                String comando = scanner.nextLine().trim();

                if (comando.isEmpty()) {
                    continue;
                }

                contadorEnvios++;

                // === ENVIAR DATAGRAMA ===

                // Convertir comando a bytes
                byte[] bufferEnvio = comando.getBytes();

                // Crear paquete con los datos y la direccion destino
                DatagramPacket paqueteEnvio = new DatagramPacket(
                    bufferEnvio,
                    bufferEnvio.length,
                    direccionServidor,
                    PUERTO
                );

                // Registrar tiempo de envio (para calcular RTT)
                long tiempoEnvio = System.currentTimeMillis();

                // ENVIAR el paquete
                socket.send(paqueteEnvio);
                System.out.println("[CLIENTE5-UDP] >> Datagrama enviado (#" + contadorEnvios + ")");

                // Verificar si el usuario quiere salir
                if (comando.equalsIgnoreCase("SALIR") || comando.equalsIgnoreCase("EXIT")) {
                    System.out.println("[CLIENTE5-UDP] Cerrando cliente...");
                    break;
                }

                // === RECIBIR RESPUESTA ===

                try {
                    // Crear buffer para recibir respuesta
                    byte[] bufferRecepcion = new byte[TAMANIO_BUFFER];

                    // Crear paquete para recibir datos
                    DatagramPacket paqueteRecibido = new DatagramPacket(
                        bufferRecepcion,
                        bufferRecepcion.length
                    );

                    // RECIBIR respuesta del servidor
                    socket.receive(paqueteRecibido);

                    // Calcular RTT (Round Trip Time)
                    long tiempoRecepcion = System.currentTimeMillis();
                    long rtt = tiempoRecepcion - tiempoEnvio;

                    // Extraer respuesta
                    String respuesta = new String(
                        paqueteRecibido.getData(),
                        0,
                        paqueteRecibido.getLength()
                    );

                    // Mostrar respuesta
                    System.out.println("-----------------------------------------------------");
                    System.out.println("  [RESPUESTA DEL SERVIDOR]");
                    System.out.println("  " + respuesta);
                    System.out.println("  RTT: " + rtt + " ms");
                    System.out.println("  Origen: " + paqueteRecibido.getAddress() + ":" + paqueteRecibido.getPort());
                    System.out.println("-----------------------------------------------------");

                } catch (SocketTimeoutException e) {
                    // Timeout: no se recibio respuesta
                    System.err.println("[CLIENTE5-UDP] TIMEOUT: No se recibio respuesta del servidor");
                    System.err.println("[CLIENTE5-UDP]   Esto es normal en UDP - los paquetes pueden perderse");
                }
            }

            // Cerrar socket
            socket.close();
            scanner.close();
            System.out.println("[CLIENTE5-UDP] Socket cerrado");

        } catch (Exception e) {
            System.err.println("[CLIENTE5-UDP] Error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Muestra la ayuda con los comandos disponibles
     */
    private static void mostrarAyuda() {
        System.out.println("=========================================================");
        System.out.println("          COMANDOS DISPONIBLES (UDP)                    ");
        System.out.println("=========================================================");
        System.out.println("  HORA   -> Obtener hora actual del servidor           ");
        System.out.println("  FECHA  -> Obtener fecha actual del servidor          ");
        System.out.println("  PING   -> Verificar conectividad (devuelve PONG)     ");
        System.out.println("  INFO   -> Informacion del servidor                    ");
        System.out.println("  AYUDA  -> Mostrar esta ayuda                          ");
        System.out.println("  SALIR  -> Cerrar el cliente                           ");
        System.out.println("=========================================================");
        System.out.println("  NOTA: UDP no garantiza entrega de paquetes            ");
        System.out.println("  Si no recibes respuesta en 5s, se muestra TIMEOUT    ");
        System.out.println("=========================================================");
    }
}
