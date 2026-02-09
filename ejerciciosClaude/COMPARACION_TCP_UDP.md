# 📡 Comparación Detallada: TCP vs UDP

## Tabla Comparativa Rápida

| Característica | TCP (Ejemplos 1-4) | UDP (Ejemplo 5) |
|----------------|-------------------|-----------------|
| **Tipo de conexión** | Orientado a conexión | Sin conexión |
| **Confiabilidad** | ✅ Garantiza entrega | ❌ No garantiza entrega |
| **Orden** | ✅ Mantiene orden | ❌ Puede desordenarse |
| **Velocidad** | 🐢 Más lento | 🚀 Más rápido |
| **Overhead** | Alto (headers, ACKs) | Bajo (headers mínimos) |
| **Control de flujo** | ✅ Sí | ❌ No |
| **Control de errores** | ✅ Retransmisión automática | ❌ Sin retransmisión |
| **Tamaño de header** | 20-60 bytes | 8 bytes |
| **Clases Java** | Socket, ServerSocket | DatagramSocket, DatagramPacket |
| **Casos de uso** | HTTP, FTP, Email, Chat | DNS, Streaming, Juegos, VoIP |

---

## 🔄 Diferencias en el Código

### 1. Creación del Servidor

#### TCP (Servidor1, Servidor2, etc.)
```java
// Crear servidor TCP
ServerSocket serverSocket = new ServerSocket(puerto);

// Aceptar conexión (bloquea hasta que llega un cliente)
Socket clienteSocket = serverSocket.accept();

// Crear streams para comunicación
BufferedReader entrada = new BufferedReader(
    new InputStreamReader(clienteSocket.getInputStream())
);
PrintWriter salida = new PrintWriter(
    clienteSocket.getOutputStream(), true
);
```

#### UDP (Servidor5)
```java
// Crear socket UDP (NO ServerSocket)
DatagramSocket socket = new DatagramSocket(puerto);

// Crear buffer para recibir datos
byte[] buffer = new byte[1024];

// Crear paquete para recibir
DatagramPacket paquete = new DatagramPacket(buffer, buffer.length);

// Recibir datagrama
socket.receive(paquete);  // No hay "accept"
```

### 2. Creación del Cliente

#### TCP (Cliente1, Cliente2, etc.)
```java
// Conectar al servidor
Socket socket = new Socket(host, puerto);

// Crear streams
BufferedReader entrada = new BufferedReader(
    new InputStreamReader(socket.getInputStream())
);
PrintWriter salida = new PrintWriter(
    socket.getOutputStream(), true
);

// Enviar mensaje
salida.println("Hola");

// Recibir respuesta
String respuesta = entrada.readLine();
```

#### UDP (Cliente5)
```java
// Crear socket (sin conectar)
DatagramSocket socket = new DatagramSocket();

// Preparar datos
byte[] datos = "Hola".getBytes();

// Crear paquete con dirección destino
InetAddress direccion = InetAddress.getByName(host);
DatagramPacket paquete = new DatagramPacket(
    datos, datos.length, direccion, puerto
);

// Enviar
socket.send(paquete);

// Recibir respuesta
byte[] buffer = new byte[1024];
DatagramPacket respuesta = new DatagramPacket(buffer, buffer.length);
socket.receive(respuesta);
```

---

## 🎯 ¿Cuándo usar cada uno?

### Usa TCP cuando:
- ✅ **Necesitas confiabilidad**: Transferencia de archivos, transacciones bancarias
- ✅ **El orden importa**: Chat, email, descarga de archivos
- ✅ **No puedes perder datos**: Bases de datos, APIs REST
- ✅ **No importa la latencia extra**: Aplicaciones web tradicionales

**Ejemplos reales:**
- 🌐 HTTP/HTTPS (navegación web)
- 📧 SMTP, POP3, IMAP (email)
- 📁 FTP (transferencia de archivos)
- 🔐 SSH (terminal remoto)

### Usa UDP cuando:
- ✅ **Velocidad es crítica**: Videojuegos online, streaming en vivo
- ✅ **Pequeños datos**: Consultas DNS, ping
- ✅ **Puedes tolerar pérdida**: Streaming de video/audio
- ✅ **Comunicación broadcast/multicast**: Descubrimiento de dispositivos

**Ejemplos reales:**
- 🎮 Juegos online (posiciones de jugadores)
- 📹 Videoconferencias (Zoom, Teams)
- 🎵 Streaming de música/video (menos crítico que descarga)
- 🌐 DNS (resolución de nombres de dominio)
- 📡 DHCP (asignación de IPs)

---

## 🔬 Analogías del Mundo Real

### TCP es como...
📞 **Una llamada telefónica:**
- Primero estableces la conexión (marcas y te contestan)
- La conversación es bidireccional y continua
- Sabes si la otra persona te escuchó
- Hablas en orden y esperas respuesta
- Al terminar, cuelgas (cierras la conexión)

### UDP es como...
📮 **Enviar cartas postales:**
- Escribes la carta y la envías (no llamas antes)
- No sabes si llegó (a menos que te respondan)
- Pueden llegar desordenadas si envías varias
- Es más rápido (no esperas confirmación)
- No hay "conexión" establecida

---

## 💻 Experimentos para Entender UDP

### Experimento 1: Pérdida de Paquetes
Intenta enviar múltiples comandos PING rápidamente desde el Cliente5. En redes congestionadas o con problemas, algunos pueden no recibir respuesta (TIMEOUT).

```
Comando> PING
✓ Respuesta recibida

Comando> PING
✓ Respuesta recibida

Comando> PING
✗ TIMEOUT (paquete perdido)
```

### Experimento 2: No hay Conexión Persistente
A diferencia de TCP, cada comando en UDP es independiente:
- Puedes cerrar el cliente y abrirlo de nuevo
- No hay "sesión" activa
- El servidor no sabe quién eres entre comandos

### Experimento 3: Comparar Velocidad (RTT)
Observa el RTT (Round Trip Time) en el Cliente5:
- UDP típicamente: 1-5 ms en localhost
- TCP tendría overhead adicional del handshake

---

## 🧪 Prueba Práctica

### Paso 1: Ejecuta ambos tipos
```bash
# Terminal 1: Servidor TCP (Ejemplo 1)
java ejerciciosClaude.Servidor1

# Terminal 2: Cliente TCP
java ejerciciosClaude.Cliente1

# Terminal 3: Servidor UDP (Ejemplo 5)
java ejerciciosClaude.Servidor5

# Terminal 4: Cliente UDP
java ejerciciosClaude.Cliente5
```

### Paso 2: Observa las diferencias
- **TCP**: Ves "Cliente conectado" en el servidor
- **UDP**: No ves conexión, solo "Datagrama recibido"

### Paso 3: Cierra el servidor TCP
Si cierras Servidor1, el Cliente1 fallará inmediatamente.

### Paso 4: Cierra el servidor UDP
Si cierras Servidor5, el Cliente5 solo mostrará TIMEOUT al enviar comandos.

---

## 📊 Estructura de Paquetes

### Paquete TCP
```
┌─────────────────────────────────────┐
│ Header TCP (20-60 bytes)            │
│ - Puerto origen/destino             │
│ - Número de secuencia               │
│ - Número de acknowledgment          │
│ - Flags (SYN, ACK, FIN, etc.)       │
│ - Checksum                          │
│ - Ventana (control de flujo)        │
└─────────────────────────────────────┘
│ Datos                                │
└─────────────────────────────────────┘
```

### Paquete UDP
```
┌─────────────────────────────────────┐
│ Header UDP (8 bytes)                │
│ - Puerto origen                     │
│ - Puerto destino                    │
│ - Longitud                          │
│ - Checksum                          │
└─────────────────────────────────────┘
│ Datos                                │
└─────────────────────────────────────┘
```

---

## 🎓 Conclusión

- **TCP**: "Confiable pero lento" - Úsalo cuando necesites garantías
- **UDP**: "Rápido pero inseguro" - Úsalo cuando la velocidad sea crítica

**Regla de oro**: Si no estás seguro, usa TCP. Solo usa UDP cuando tengas una razón específica (latencia, broadcast, streaming).

---

## 📚 Recursos Adicionales

- **RFC 793**: Especificación de TCP
- **RFC 768**: Especificación de UDP
- **Wireshark**: Herramienta para capturar y analizar paquetes TCP/UDP
- **iperf**: Herramienta para medir ancho de banda TCP/UDP
