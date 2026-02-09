# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

This is a Java Maven project (Java 21) for learning and experimenting with socket programming. The project contains multiple client-server examples demonstrating different networking concepts.

## Build and Run Commands

### Compile the project
```bash
mvn compile
```

### Run a specific class
```bash
# Using Maven
mvn exec:java -Dexec.mainClass="<fully.qualified.ClassName>"

# Example: Run Servidor1
mvn exec:java -Dexec.mainClass="ejerciciosClaude.Servidor1"

# Using javac/java directly
javac ejerciciosClaude/*.java
java ejerciciosClaude.Servidor1
```

### Clean build artifacts
```bash
mvn clean
```

## Project Structure

- `src/main/java/me/guija/` - Original socket examples (Cliente.java, Servidor.java)
- `ejerciciosClaude/` - Educational socket examples with 4 different client-server pairs:
  - **Ejemplo 1** (Puerto 5000): Echo server - basic message echoing
  - **Ejemplo 2** (Puerto 5001): Calculator server - remote mathematical operations
  - **Ejemplo 3** (Puerto 5002): Multi-client chat - broadcast messaging with threads
  - **Ejemplo 4** (Puerto 5003): File transfer - send/receive files over network

## Socket Programming Patterns

### Running Client-Server Examples

1. **Always start the server first** before launching the client
2. Each example uses a different port (5000-5003) to avoid conflicts
3. Multiple instances of Ejemplo 3 clients can connect simultaneously
4. To test locally, use "localhost" or "127.0.0.1" as the host

### Port Usage
- 5000: Echo Server (Servidor1/Cliente1)
- 5001: Calculator Server (Servidor2/Cliente2)
- 5002: Multi-Client Chat (Servidor3/Cliente3)
- 5003: File Transfer (Servidor4/Cliente4)

## Code Architecture

### Socket Communication Pattern
All examples follow this structure:
1. **Server**: Creates `ServerSocket`, accepts connections, processes requests
2. **Client**: Creates `Socket` to connect, sends requests, receives responses
3. **I/O Streams**: Uses BufferedReader/PrintWriter for text, DataInputStream/DataOutputStream for binary

### Multi-Threading (Ejemplo 3)
- Server creates a new thread for each client connection
- `ManejadorCliente` class implements `Runnable` to handle individual clients
- Synchronized methods prevent race conditions in shared client list
- Broadcast mechanism sends messages to all connected clients

### File Transfer Protocol (Ejemplo 4)
1. Client sends filename (UTF-8 string)
2. Client sends file size (long)
3. Client sends file data in 4KB chunks
4. Server receives and writes to `archivos_recibidos/` directory
5. Server sends confirmation message

## Common Issues

- **"Address already in use"**: Port is already bound. Kill the existing server process or use a different port.
- **"Connection refused"**: Server is not running. Start the server before the client.
- **Package compilation errors**: Ensure you're compiling from the project root directory.

## Development Notes

- All socket examples include extensive Spanish-language comments for educational purposes
- Each class has JavaDoc-style headers explaining its purpose
- Console output uses prefixes like `[SERVIDOR1]` or `[CLIENTE2]` for easy tracking
- Error handling uses try-catch with printStackTrace for debugging
