package org.DavidParada;

import java.io.*;
import java.net.*;

public class Servidor {
    public static void main(String[] args) {
        int port = 2000;

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Servidor escuchando en el puerto " + port);

            // Espera conexión
            Socket socket = serverSocket.accept();
            System.out.println("Cliente conectado");

            // Flujo de salida
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            // Enviar mensaje
            out.println("Bienvenido al servidor TCP");

            // Cerrar conexión
            socket.close();
            System.out.println("Conexión cerrada");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
