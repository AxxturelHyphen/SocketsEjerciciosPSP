# Ejercicios de Sockets en Java

Esta carpeta contiene varios ejemplos prácticos de programación de sockets en Java, organizados en pares Cliente-Servidor con diferentes funcionalidades.

## 📋 Índice de Ejemplos

### 1️⃣ Ejemplo 1: Echo Server (Servidor de Eco)
- **Archivos**: `Servidor1.java` y `Cliente1.java`
- **Puerto**: 5000
- **Funcionalidad**:
  - El servidor recibe mensajes del cliente y los devuelve tal cual (eco)
  - Conexión simple uno-a-uno
  - Ideal para aprender los conceptos básicos de sockets
- **Caso de uso**: Introducción a la comunicación cliente-servidor

### 2️⃣ Ejemplo 2: Calculadora Remota
- **Archivos**: `Servidor2.java` y `Cliente2.java`
- **Puerto**: 5001
- **Funcionalidad**:
  - El cliente envía operaciones matemáticas (ejemplo: "5 + 3")
  - El servidor procesa la operación y devuelve el resultado
  - Soporta: suma (+), resta (-), multiplicación (*), división (/)
  - Manejo de errores (división por cero, formato incorrecto)
- **Caso de uso**: Procesamiento de datos en el servidor

### 3️⃣ Ejemplo 3: Chat Multi-Usuario
- **Archivos**: `Servidor3.java` y `Cliente3.java`
- **Puerto**: 5002
- **Funcionalidad**:
  - Servidor multi-hilo que acepta múltiples clientes simultáneamente
  - Los mensajes se retransmiten a todos los clientes conectados (broadcast)
  - Cada cliente tiene un nombre de usuario
  - Notificaciones cuando usuarios entran/salen del chat
- **Caso de uso**: Aplicaciones de mensajería en tiempo real

### 4️⃣ Ejemplo 4: Transferencia de Archivos
- **Archivos**: `Servidor4.java` y `Cliente4.java`
- **Puerto**: 5003
- **Funcionalidad**:
  - El cliente selecciona y envía un archivo al servidor
  - El servidor recibe y guarda el archivo en la carpeta `archivos_recibidos/`
  - Muestra el progreso de la transferencia en porcentaje
  - Maneja archivos de cualquier tipo (texto, binarios, imágenes, etc.)
- **Caso de uso**: Transferencia de archivos por red

## 🚀 Cómo Ejecutar los Ejemplos

### Requisitos
- Java JDK 21 o superior
- Terminal o IDE (IntelliJ IDEA, Eclipse, VS Code)

### Pasos para ejecutar (desde la raíz del proyecto)

#### Opción 1: Usando javac y java

1. **Compilar todos los archivos**:
   ```bash
   javac ejerciciosClaude/*.java
   ```

2. **Ejecutar el servidor** (en una terminal):
   ```bash
   # Para el ejemplo 1 (Echo)
   java ejerciciosClaude.Servidor1

   # Para el ejemplo 2 (Calculadora)
   java ejerciciosClaude.Servidor2

   # Para el ejemplo 3 (Chat)
   java ejerciciosClaude.Servidor3

   # Para el ejemplo 4 (Transferencia de archivos)
   java ejerciciosClaude.Servidor4
   ```

3. **Ejecutar el cliente** (en otra terminal):
   ```bash
   # Para el ejemplo 1
   java ejerciciosClaude.Cliente1

   # Para el ejemplo 2
   java ejerciciosClaude.Cliente2

   # Para el ejemplo 3 (puedes ejecutar múltiples clientes)
   java ejerciciosClaude.Cliente3

   # Para el ejemplo 4
   java ejerciciosClaude.Cliente4
   ```

#### Opción 2: Usando Maven

1. **Compilar el proyecto**:
   ```bash
   mvn compile
   ```

2. **Ejecutar servidor y cliente** usando `mvn exec:java`:
   ```bash
   # Servidor
   mvn exec:java -Dexec.mainClass="ejerciciosClaude.Servidor1"

   # Cliente (en otra terminal)
   mvn exec:java -Dexec.mainClass="ejerciciosClaude.Cliente1"
   ```

## 💡 Conceptos Aprendidos

Estos ejemplos cubren los siguientes conceptos de programación de redes:

1. **Sockets TCP/IP**: Comunicación confiable orientada a conexión
2. **ServerSocket**: Escuchar y aceptar conexiones entrantes
3. **Socket**: Establecer conexiones cliente-servidor
4. **Streams de E/S**: BufferedReader, PrintWriter, DataInputStream, DataOutputStream
5. **Multi-threading**: Manejo de múltiples clientes simultáneos
6. **Protocolos personalizados**: Diseño de formatos de mensaje
7. **Transferencia de datos**: Texto y archivos binarios
8. **Manejo de errores**: Try-catch, validación de datos

## 📝 Notas Importantes

- **Puerto en uso**: Si recibes error "Address already in use", el puerto está ocupado. Cambia el número de puerto o cierra el proceso anterior.
- **Firewall**: En algunos sistemas puede ser necesario permitir Java en el firewall.
- **localhost**: Los ejemplos usan "localhost" (127.0.0.1). Para conectar entre diferentes computadoras, usa la IP real.
- **Orden de ejecución**: SIEMPRE ejecuta el servidor ANTES que el cliente.

## 🎯 Ejercicios Sugeridos

1. Modifica el Servidor1 para convertir los mensajes a mayúsculas antes de devolverlos
2. Añade soporte para exponenciación (^) en el Servidor2
3. Implementa comandos privados en el Servidor3 (mensajes solo entre dos usuarios)
4. Añade cifrado básico a la transferencia de archivos en el Ejemplo 4
5. Crea un Servidor5 que actúe como un sistema de login con usuarios y contraseñas

## 🔍 Depuración

- Todos los ejemplos incluyen mensajes con prefijos `[SERVIDOR*]` o `[CLIENTE*]` para facilitar el seguimiento
- Los errores se imprimen en `System.err` con stack traces completos
- Usa estos mensajes para entender el flujo de ejecución

---

**Autor**: Creado como material educativo para aprender sockets en Java
**Licencia**: Uso educativo libre
