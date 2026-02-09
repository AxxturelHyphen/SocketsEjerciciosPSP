package me.guija;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {
    ServerSocket serverSocket;

    {
        try {
            serverSocket = new ServerSocket(12345);
            Socket sc = serverSocket.accept();


        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    public static void main(String[] args) {

    }
}

