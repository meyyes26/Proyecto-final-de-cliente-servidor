package fitness;

import java.util.ArrayList;
import java.net.*;
import java.io.*;

public class Servidor {

    private ArrayList<Ejercicio> listaEjercicios;

    public Servidor() {
        listaEjercicios = new ArrayList<>();
        cargarEjercicios();
    }

    private void cargarEjercicios() {

        listaEjercicios.add(new EjercicioCardio(1, "Correr", "Cardio intenso", 20));
        listaEjercicios.add(new EjercicioCardio(2, "Bicicleta", "Cardio moderado", 15));

        listaEjercicios.add(new EjercicioFuerza(3, "Flexiones", "Ejercicio de pecho", 10));
        listaEjercicios.add(new EjercicioFuerza(4, "Sentadillas", "Ejercicio de pierna", 12));

        listaEjercicios.add(new EjercicioCardio(5, "Saltar cuerda", "Cardio para resistencia", 10));
        listaEjercicios.add(new EjercicioCardio(6, "Caminata rapida", "Cardio suave", 25));

        listaEjercicios.add(new EjercicioFuerza(7, "Abdominales", "Ejercicio para abdomen", 15));
        listaEjercicios.add(new EjercicioFuerza(8, "Planchas", "Fortalece el core", 8));
    }

    public ArrayList<Ejercicio> obtenerEjercicios() {
        return listaEjercicios;
    }

    // esto es el servidor
    public static void main(String[] args) {
        Servidor servidor = new Servidor();

        try {
            ServerSocket serverSocket = new ServerSocket(5000);
            System.out.println("Servidor iniciado");

            while (true) {
                Socket cliente = serverSocket.accept();
                new HiloCliente(cliente, servidor).start();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}