package ejerciciosClaude;

import java.io.*;
import java.net.*;

/**
 * SERVIDOR1 - Servidor básico de echo
 *
 * Este servidor escucha en el puerto 5000 y devuelve al cliente
 * el mismo mensaje que recibe (echo server).
 *
 * Funcionalidad:
 * - Acepta una conexión de cliente
 * - Lee mensajes del cliente
 * - Envía de vuelta el mismo mensaje (eco)
 * - Cierra la conexión cuando el cliente envía "salir"
 */
public class Servidor1 {
    private static final int PUERTO = 5000;

    public static void main(String[] args) {
        System.out.println("[SERVIDOR1] Iniciando servidor Echo en puerto " + PUERTO);

        try (ServerSocket serverSocket = new ServerSocket(PUERTO)) {
            System.out.println("[SERVIDOR1] Servidor esperando conexiones...");

            // Aceptar conexión de cliente
            Socket clienteSocket = serverSocket.accept();
            System.out.println("[SERVIDOR1] Cliente conectado desde: " + clienteSocket.getInetAddress());

            // Crear streams para leer y escribir
            BufferedReader entrada = new BufferedReader(
                new InputStreamReader(clienteSocket.getInputStream())
            );
            PrintWriter salida = new PrintWriter(
                clienteSocket.getOutputStream(), true
            );

            // Leer y enviar eco de los mensajes
            String mensaje;
            while ((mensaje = entrada.readLine()) != null) {
                System.out.println("[SERVIDOR1] Recibido: " + mensaje);

                if (mensaje.equalsIgnoreCase("salir")) {
                    System.out.println("[SERVIDOR1] Cliente solicitó cerrar conexión");
                    break;
                }

                // Enviar eco del mensaje
                salida.println("ECO: " + mensaje);
            }

            // Cerrar recursos
            entrada.close();
            salida.close();
            clienteSocket.close();
            System.out.println("[SERVIDOR1] Conexión cerrada");

        } catch (IOException e) {
            System.err.println("[SERVIDOR1] Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
