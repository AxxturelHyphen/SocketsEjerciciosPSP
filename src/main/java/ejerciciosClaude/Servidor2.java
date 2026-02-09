package ejerciciosClaude;

import java.io.*;
import java.net.*;

/**
 * SERVIDOR2 - Servidor de calculadora remota
 *
 * Este servidor acepta operaciones matemáticas del cliente
 * y devuelve el resultado del cálculo.
 *
 * Funcionalidad:
 * - Escucha en el puerto 5001
 * - Recibe operaciones en formato: "numero1 operador numero2"
 *   Ejemplo: "5 + 3" devuelve "8.0"
 * - Soporta operaciones: + - * /
 * - Maneja múltiples operaciones del mismo cliente
 */
public class Servidor2 {
    private static final int PUERTO = 5001;

    public static void main(String[] args) {
        System.out.println("[SERVIDOR2] Iniciando servidor Calculadora en puerto " + PUERTO);

        try (ServerSocket serverSocket = new ServerSocket(PUERTO)) {
            System.out.println("[SERVIDOR2] Servidor esperando conexiones...");

            // Aceptar conexión de cliente
            Socket clienteSocket = serverSocket.accept();
            System.out.println("[SERVIDOR2] Cliente conectado desde: " + clienteSocket.getInetAddress().toString().replace("/", "IP: "));

            // Crear streams
            BufferedReader entrada = new BufferedReader(
                new InputStreamReader(clienteSocket.getInputStream())
            );
            PrintWriter salida = new PrintWriter(
                clienteSocket.getOutputStream(), true
            );

            // Procesar operaciones
            String operacion;
            while ((operacion = entrada.readLine()) != null) {
                System.out.println("[SERVIDOR2] Operación recibida: " + operacion);

                if (operacion.equalsIgnoreCase("salir")) {
                    System.out.println("[SERVIDOR2] Cliente solicitó cerrar conexión");
                    break;
                }

                // Calcular resultado
                String resultado = calcular(operacion);
                salida.println(resultado);
                System.out.println("[SERVIDOR2] Resultado enviado: " + resultado);
            }

            // Cerrar recursos
            entrada.close();
            salida.close();
            clienteSocket.close();
            System.out.println("[SERVIDOR2] Conexión cerrada");

        } catch (IOException e) {
            System.err.println("[SERVIDOR2] Error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Calcula el resultado de una operación matemática
     * @param operacion String en formato "num1 operador num2"
     * @return String con el resultado o mensaje de error
     */
    private static String calcular(String operacion) {
        try {
            String[] partes = operacion.trim().split(" ");

            if (partes.length != 3) {
                return "ERROR: Formato incorrecto. Use: numero operador numero";
            }

            double num1 = Double.parseDouble(partes[0]);
            String operador = partes[1];
            double num2 = Double.parseDouble(partes[2]);

            double resultado;
            switch (operador) {
                case "+":
                    resultado = num1 + num2;
                    break;
                case "-":
                    resultado = num1 - num2;
                    break;
                case "*":
                    resultado = num1 * num2;
                    break;
                case "/":
                    if (num2 == 0) {
                        return "ERROR: División por cero";
                    }
                    resultado = num1 / num2;
                    break;
                default:
                    return "ERROR: Operador no válido. Use: + - * /";
            }

            return String.valueOf(resultado);

        } catch (NumberFormatException e) {
            return "ERROR: Los operandos deben ser números válidos";
        }
    }
}
