package ejerciciosClaude;

import java.io.*;
import java.net.*;
import java.util.Scanner;

/**
 * CLIENTE1 - Cliente básico de echo
 *
 * Este cliente se conecta al Servidor1 y envía mensajes
 * que el servidor devuelve como eco.
 *
 * Funcionalidad:
 * - Conecta al servidor en localhost:5000
 * - Permite al usuario escribir mensajes
 * - Recibe y muestra la respuesta del servidor
 * - Se desconecta cuando el usuario escribe "salir"
 */
public class Cliente1 {
    private static final String HOST = "localhost";
    private static final int PUERTO = 5000;

    public static void main(String[] args) {
        System.out.println("[CLIENTE1] Conectando al servidor en " + HOST + ":" + PUERTO);

        try (Socket socket = new Socket(HOST, PUERTO)) {
            System.out.println("[CLIENTE1] Conectado al servidor!");

            // Crear streams para leer y escribir
            BufferedReader entrada = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            );
            PrintWriter salida = new PrintWriter(
                socket.getOutputStream(), true
            );

            // Scanner para leer entrada del usuario
            Scanner scanner = new Scanner(System.in);

            System.out.println("[CLIENTE1] Escribe mensajes (escribe 'salir' para terminar):");

            String mensaje;
            while (true) {
                System.out.print("> ");
                mensaje = scanner.nextLine();

                // Enviar mensaje al servidor
                salida.println(mensaje);

                if (mensaje.equalsIgnoreCase("salir")) {
                    System.out.println("[CLIENTE1] Cerrando conexión...");
                    break;
                }

                // Recibir respuesta del servidor
                String respuesta = entrada.readLine();
                System.out.println("[CLIENTE1] Servidor responde: " + respuesta);
            }

            scanner.close();

        } catch (IOException e) {
            System.err.println("[CLIENTE1] Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
