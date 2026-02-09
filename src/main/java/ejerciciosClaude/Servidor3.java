package ejerciciosClaude;

import java.io.*;
import java.net.*;
import java.util.*;

/**
 * SERVIDOR3 - Servidor multi-cliente (chat básico)
 *
 * Este servidor puede manejar múltiples clientes simultáneamente
 * usando hilos (threads). Cada cliente se ejecuta en su propio hilo.
 *
 * Funcionalidad:
 * - Escucha en el puerto 5002
 * - Acepta múltiples conexiones simultáneas
 * - Cada cliente es manejado por un hilo separado
 * - Reenvía mensajes de un cliente a todos los demás (broadcast)
 * - Mantiene una lista de clientes conectados
 */
public class Servidor3 {
    private static final int PUERTO = 5002;
    // Lista de manejadores de clientes conectados
    private static List<ManejadorCliente> clientes = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("[SERVIDOR3] Iniciando servidor Multi-Cliente en puerto " + PUERTO);

        try (ServerSocket serverSocket = new ServerSocket(PUERTO)) {
            System.out.println("[SERVIDOR3] Servidor esperando conexiones...");

            // Bucle infinito para aceptar múltiples clientes
            while (true) {
                Socket clienteSocket = serverSocket.accept();
                System.out.println("[SERVIDOR3] Nuevo cliente conectado: " + clienteSocket.getInetAddress());

                // Crear un hilo para manejar este cliente
                ManejadorCliente manejador = new ManejadorCliente(clienteSocket);
                clientes.add(manejador);

                Thread hilo = new Thread(manejador);
                hilo.start();

                System.out.println("[SERVIDOR3] Clientes conectados: " + clientes.size());
            }

        } catch (IOException e) {
            System.err.println("[SERVIDOR3] Error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Envía un mensaje a todos los clientes conectados
     */
    public static synchronized void broadcast(String mensaje, ManejadorCliente remitente) {
        for (ManejadorCliente cliente : clientes) {
            if (cliente != remitente) {
                cliente.enviarMensaje(mensaje);
            }
        }
    }

    /**
     * Elimina un cliente de la lista cuando se desconecta
     */
    public static synchronized void removerCliente(ManejadorCliente cliente) {
        clientes.remove(cliente);
        System.out.println("[SERVIDOR3] Cliente desconectado. Clientes activos: " + clientes.size());
    }
}

/**
 * Clase que maneja la comunicación con un cliente individual
 * Implementa Runnable para ejecutarse en un hilo separado
 */
class ManejadorCliente implements Runnable {
    private Socket socket;
    private PrintWriter salida;
    private BufferedReader entrada;
    private String nombreCliente;

    public ManejadorCliente(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try {
            // Crear streams
            entrada = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            );
            salida = new PrintWriter(
                socket.getOutputStream(), true
            );

            // Solicitar nombre del cliente
            salida.println("Ingresa tu nombre:");
            nombreCliente = entrada.readLine();
            System.out.println("[SERVIDOR3] Cliente '" + nombreCliente + "' se ha unido");

            // Notificar a todos que se unió un nuevo cliente
            Servidor3.broadcast(nombreCliente + " se ha unido al chat", this);

            // Leer mensajes del cliente
            String mensaje;
            while ((mensaje = entrada.readLine()) != null) {
                if (mensaje.equalsIgnoreCase("salir")) {
                    break;
                }

                System.out.println("[" + nombreCliente + "] " + mensaje);
                // Reenviar mensaje a todos los demás clientes
                Servidor3.broadcast(nombreCliente + ": " + mensaje, this);
            }

        } catch (IOException e) {
            System.err.println("[SERVIDOR3] Error con cliente " + nombreCliente + ": " + e.getMessage());
        } finally {
            cerrarConexion();
        }
    }

    /**
     * Envía un mensaje a este cliente
     */
    public void enviarMensaje(String mensaje) {
        if (salida != null) {
            salida.println(mensaje);
        }
    }

    /**
     * Cierra la conexión con este cliente
     */
    private void cerrarConexion() {
        try {
            Servidor3.broadcast(nombreCliente + " ha salido del chat", this);
            Servidor3.removerCliente(this);

            if (entrada != null) entrada.close();
            if (salida != null) salida.close();
            if (socket != null) socket.close();

            System.out.println("[SERVIDOR3] Conexión cerrada para " + nombreCliente);
        } catch (IOException e) {
            System.err.println("[SERVIDOR3] Error al cerrar conexión: " + e.getMessage());
        }
    }
}
