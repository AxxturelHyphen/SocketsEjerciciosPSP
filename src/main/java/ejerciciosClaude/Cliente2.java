package ejerciciosClaude;

import java.io.*;
import java.net.*;
import java.util.Scanner;

/**
 * CLIENTE2 - Cliente de calculadora remota
 *
 * Este cliente se conecta al Servidor2 para realizar
 * operaciones matemáticas remotas.
 *
 * Funcionalidad:
 * - Conecta al servidor en localhost:5001
 * - Permite enviar operaciones matemáticas
 * - Formato: "numero1 operador numero2"
 * - Recibe y muestra el resultado del cálculo
 */
public class Cliente2 {
    private static final String HOST = "localhost";
    private static final int PUERTO = 5001;

    public static void main(String[] args) {
        System.out.println("[CLIENTE2] Calculadora Remota");
        System.out.println("[CLIENTE2] Conectando al servidor en " + HOST + ":" + PUERTO);

        try (Socket socket = new Socket(HOST, PUERTO)) {
            System.out.println("[CLIENTE2] Conectado al servidor!");

            // Crear streams
            BufferedReader entrada = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            );
            PrintWriter salida = new PrintWriter(
                socket.getOutputStream(), true
            );

            // Scanner para leer entrada del usuario
            Scanner scanner = new Scanner(System.in);

            System.out.println("\n=== CALCULADORA REMOTA ===");
            System.out.println("Formato: numero operador numero");
            System.out.println("Ejemplo: 5 + 3");
            System.out.println("Operadores: + - * /");
            System.out.println("Escribe 'salir' para terminar\n");

            String operacion;
            while (true) {
                System.out.print("Operación> ");
                operacion = scanner.nextLine();

                // Enviar operación al servidor
                salida.println(operacion);

                if (operacion.equalsIgnoreCase("salir")) {
                    System.out.println("[CLIENTE2] Cerrando conexión...");
                    break;
                }

                // Recibir resultado del servidor
                String resultado = entrada.readLine();
                System.out.println("Resultado: " + resultado + "\n");
            }

            scanner.close();

        } catch (IOException e) {
            System.err.println("[CLIENTE2] Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
