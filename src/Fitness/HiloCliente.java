package fitness;

import java.net.*;
import java.io.*;
import java.util.ArrayList;

public class HiloCliente extends Thread {

    private Socket socket;
    private Servidor servidor;

    public HiloCliente(Socket socket, Servidor servidor) {
        this.socket = socket;
        this.servidor = servidor;
    }

    public void run() {
        try {
            BufferedReader entrada = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            PrintWriter salida = new PrintWriter(
                    socket.getOutputStream(), true);

            String mensaje = entrada.readLine();
            System.out.println("El cliente pidió: " + mensaje);

            if (mensaje.equals("ejercicios")) {

                ArrayList<Ejercicio> lista = servidor.obtenerEjercicios();

                for (Ejercicio e : lista) {
                    salida.println(e.mostrarInformacion());
                }

                salida.println("TERMINADO");
            }

            socket.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}