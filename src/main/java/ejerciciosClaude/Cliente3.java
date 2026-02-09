package ejerciciosClaude;

import java.io.*;
import java.net.*;
import java.util.Scanner;

/**
 * CLIENTE3 - Cliente de chat multi-usuario
 *
 * Este cliente se conecta al Servidor3 para participar
 * en un chat con múltiples usuarios conectados.
 *
 * Funcionalidad:
 * - Conecta al servidor en localhost:5002
 * - Usa dos hilos: uno para enviar y otro para recibir mensajes
 * - Permite comunicación en tiempo real con otros clientes
 * - Muestra mensajes de entrada/salida de usuarios
 */
public class Cliente3 {
    private static final String HOST = "localhost";
    private static final int PUERTO = 5002;

    public static void main(String[] args) {
        System.out.println("[CLIENTE3] Cliente de Chat Multi-Usuario");
        System.out.println("[CLIENTE3] Conectando al servidor en " + HOST + ":" + PUERTO);

        try {
            Socket socket = new Socket(HOST, PUERTO);
            System.out.println("[CLIENTE3] Conectado al servidor!");

            // Crear streams
            BufferedReader entrada = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            );
            PrintWriter salida = new PrintWriter(
                socket.getOutputStream(), true
            );

            // Hilo para recibir mensajes del servidor
            Thread hiloReceptor = new Thread(new Receptor(entrada));
            hiloReceptor.start();

            // Hilo principal para enviar mensajes
            Scanner scanner = new Scanner(System.in);
            String mensaje;

            while (true) {
                mensaje = scanner.nextLine();
                salida.println(mensaje);

                if (mensaje.equalsIgnoreCase("salir")) {
                    System.out.println("[CLIENTE3] Desconectando del chat...");
                    break;
                }
            }

            scanner.close();
            socket.close();
            System.exit(0);

        } catch (IOException e) {
            System.err.println("[CLIENTE3] Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

/**
 * Clase que maneja la recepción de mensajes en un hilo separado
 */
class Receptor implements Runnable {
    private BufferedReader entrada;

    public Receptor(BufferedReader entrada) {
        this.entrada = entrada;
    }

    @Override
    public void run() {
        try {
            String mensaje;
            while ((mensaje = entrada.readLine()) != null) {
                System.out.println(mensaje);
            }
        } catch (IOException e) {
            System.err.println("[CLIENTE3] Conexión cerrada por el servidor");
        }
    }
}
