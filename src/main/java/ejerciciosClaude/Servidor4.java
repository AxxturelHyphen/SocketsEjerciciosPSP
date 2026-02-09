package ejerciciosClaude;

import java.io.*;
import java.net.*;

/**
 * SERVIDOR4 - Servidor de transferencia de archivos
 *
 * Este servidor recibe archivos enviados por clientes
 * y los guarda en el disco local.
 *
 * Funcionalidad:
 * - Escucha en el puerto 5003
 * - Recibe el nombre del archivo y su contenido
 * - Guarda los archivos en la carpeta "archivos_recibidos"
 * - Maneja archivos de texto y binarios
 * - Confirma la recepción exitosa al cliente
 */
public class Servidor4 {
    private static final int PUERTO = 5003;
    private static final String CARPETA_DESTINO = "archivos_recibidos/";

    public static void main(String[] args) {
        System.out.println("[SERVIDOR4] Iniciando servidor de Transferencia de Archivos en puerto " + PUERTO);

        // Crear carpeta de destino si no existe
        File carpeta = new File(CARPETA_DESTINO);
        if (!carpeta.exists()) {
            carpeta.mkdir();
            System.out.println("[SERVIDOR4] Carpeta creada: " + CARPETA_DESTINO);
        }

        try (ServerSocket serverSocket = new ServerSocket(PUERTO)) {
            System.out.println("[SERVIDOR4] Servidor esperando archivos...");

            // Aceptar múltiples transferencias
            while (true) {
                Socket clienteSocket = serverSocket.accept();
                System.out.println("[SERVIDOR4] Cliente conectado: " + clienteSocket.getInetAddress());

                // Crear un hilo para manejar la transferencia
                Thread hiloTransferencia = new Thread(() -> manejarTransferencia(clienteSocket));
                hiloTransferencia.start();
            }

        } catch (IOException e) {
            System.err.println("[SERVIDOR4] Error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Maneja la transferencia de un archivo desde el cliente
     */
    private static void manejarTransferencia(Socket socket) {
        try {
            // Streams para recibir datos
            DataInputStream entrada = new DataInputStream(socket.getInputStream());
            DataOutputStream salida = new DataOutputStream(socket.getOutputStream());

            // Recibir nombre del archivo
            String nombreArchivo = entrada.readUTF();
            System.out.println("[SERVIDOR4] Recibiendo archivo: " + nombreArchivo);

            // Recibir tamaño del archivo
            long tamañoArchivo = entrada.readLong();
            System.out.println("[SERVIDOR4] Tamaño: " + tamañoArchivo + " bytes");

            // Recibir contenido del archivo
            File archivoDestino = new File(CARPETA_DESTINO + nombreArchivo);
            FileOutputStream fos = new FileOutputStream(archivoDestino);

            byte[] buffer = new byte[4096];
            int bytesLeidos;
            long bytesTotales = 0;

            while (bytesTotales < tamañoArchivo && (bytesLeidos = entrada.read(buffer)) != -1) {
                fos.write(buffer, 0, bytesLeidos);
                bytesTotales += bytesLeidos;

                // Mostrar progreso
                int porcentaje = (int) ((bytesTotales * 100) / tamañoArchivo);
                System.out.print("\r[SERVIDOR4] Progreso: " + porcentaje + "%");
            }

            System.out.println("\n[SERVIDOR4] Archivo recibido completamente: " + nombreArchivo);
            fos.close();

            // Enviar confirmación al cliente
            salida.writeUTF("Archivo recibido exitosamente");
            salida.flush();

            socket.close();

        } catch (IOException e) {
            System.err.println("[SERVIDOR4] Error en transferencia: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
