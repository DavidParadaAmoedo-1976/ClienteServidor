package org.DavidParada;
import java.io.*;
import java.net.*;

public class Cliente {
    public static void main(String[] args) {
        String host = "localhost";
        int port = 2000;

        try (Socket socket = new Socket(host, port)) {
            System.out.println("Conectado al servidor");

            // Flujo de entrada
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream())
            );

            // Leer mensaje
            String mensaje = in.readLine();

            // Mostrar mensaje
            System.out.println("Mensaje del servidor: " + mensaje);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
