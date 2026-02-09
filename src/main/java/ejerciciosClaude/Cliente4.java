package ejerciciosClaude;

import java.io.*;
import java.net.*;
import java.util.Scanner;

/**
 * CLIENTE4 - Cliente de transferencia de archivos
 *
 * Este cliente envía archivos al Servidor4 a través
 * de la red usando sockets.
 *
 * Funcionalidad:
 * - Conecta al servidor en localhost:5003
 * - Permite seleccionar un archivo del sistema
 * - Envía el archivo en bloques de datos
 * - Muestra el progreso de la transferencia
 * - Recibe confirmación del servidor
 */
public class Cliente4 {
    private static final String HOST = "localhost";
    private static final int PUERTO = 5003;

    public static void main(String[] args) {
        System.out.println("[CLIENTE4] Cliente de Transferencia de Archivos");

        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingresa la ruta del archivo a enviar: ");
        String rutaArchivo = scanner.nextLine();

        File archivo = new File(rutaArchivo);

        // Verificar que el archivo existe
        if (!archivo.exists()) {
            System.err.println("[CLIENTE4] Error: El archivo no existe");
            scanner.close();
            return;
        }

        if (!archivo.isFile()) {
            System.err.println("[CLIENTE4] Error: La ruta no es un archivo");
            scanner.close();
            return;
        }

        System.out.println("[CLIENTE4] Conectando al servidor en " + HOST + ":" + PUERTO);

        try (Socket socket = new Socket(HOST, PUERTO)) {
            System.out.println("[CLIENTE4] Conectado al servidor!");

            // Streams para enviar datos
            DataOutputStream salida = new DataOutputStream(socket.getOutputStream());
            DataInputStream entrada = new DataInputStream(socket.getInputStream());

            // Enviar nombre del archivo
            salida.writeUTF(archivo.getName());
            System.out.println("[CLIENTE4] Enviando archivo: " + archivo.getName());

            // Enviar tamaño del archivo
            long tamañoArchivo = archivo.length();
            salida.writeLong(tamañoArchivo);
            System.out.println("[CLIENTE4] Tamaño: " + tamañoArchivo + " bytes");

            // Enviar contenido del archivo
            FileInputStream fis = new FileInputStream(archivo);
            byte[] buffer = new byte[4096];
            int bytesLeidos;
            long bytesTotales = 0;

            System.out.println("[CLIENTE4] Transfiriendo archivo...");

            while ((bytesLeidos = fis.read(buffer)) != -1) {
                salida.write(buffer, 0, bytesLeidos);
                bytesTotales += bytesLeidos;

                // Mostrar progreso
                int porcentaje = (int) ((bytesTotales * 100) / tamañoArchivo);
                System.out.print("\r[CLIENTE4] Progreso: " + porcentaje + "%");
            }

            salida.flush();
            fis.close();

            System.out.println("\n[CLIENTE4] Archivo enviado completamente");

            // Recibir confirmación del servidor
            String confirmacion = entrada.readUTF();
            System.out.println("[CLIENTE4] Servidor: " + confirmacion);

            scanner.close();

        } catch (IOException e) {
            System.err.println("[CLIENTE4] Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
