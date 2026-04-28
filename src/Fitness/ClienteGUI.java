package fitness;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class ClienteGUI extends JFrame {

    private Servidor servidor;
    private DefaultListModel<String> modeloLista;
    private JList<String> lista;

    private GestorDatos gestor;

    public ClienteGUI() {

        servidor = new Servidor();
        gestor = new GestorDatos();

        setTitle("Sistema de rutinas del Gimnasio Fitness");
        setSize(500,400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel titulo = new JLabel("Ejercicios disponibles en el sistema");
        add(titulo, BorderLayout.NORTH);

        modeloLista = new DefaultListModel<>();

        lista = new JList<>(modeloLista);
        lista.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);

        add(new JScrollPane(lista), BorderLayout.CENTER);

        JButton boton = new JButton("Mostrar ejercicios");
        boton.addActionListener(e -> cargarEjerciciosDesdeServidor());
        add(boton, BorderLayout.SOUTH);

        // Este boton esta creado para guardar la rutina de la persona 
        JButton botonGuardar = new JButton("Guardar rutina");
        botonGuardar.addActionListener(e -> guardarRutina());
        add(botonGuardar, BorderLayout.EAST);

        // Este es un nuevo boton que se utilizara para guardar rutinas que fueron creadas por el cliente
        JButton botonVer = new JButton("Ver rutinas");
        botonVer.addActionListener(e -> mostrarRutinas());
        add(botonVer, BorderLayout.WEST);
    }

    private void cargarEjercicios() {

        ArrayList<Ejercicio> ejercicios = servidor.obtenerEjercicios();

        modeloLista.clear();

        for(Ejercicio e : ejercicios){
            modeloLista.addElement(e.mostrarInformacion());
        }
    }

    private void cargarEjerciciosDesdeServidor() {

        modeloLista.clear();

        try {
            java.net.Socket socket = new java.net.Socket("localhost", 5000);

            java.io.PrintWriter salida = new java.io.PrintWriter(socket.getOutputStream(), true);
            java.io.BufferedReader entrada = new java.io.BufferedReader(
                    new java.io.InputStreamReader(socket.getInputStream()));

            salida.println("ejercicios");

            String linea;
            while (!(linea = entrada.readLine()).equals("TERMINADO")) {
                modeloLista.addElement(linea);
            }

            socket.close();

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error al conectar con el servidor, intente nuevamente");
        }
    }

    private void guardarRutina() {

        java.util.List<String> seleccionados = lista.getSelectedValuesList();

        if (seleccionados.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecciona al menos un ejercicio");
            return;
        }

        String nombre = JOptionPane.showInputDialog(this, "Nombre de la rutina:");

        if (nombre == null || nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nombre incorrecto6"
                    + "");
            return;
        }

        StringBuilder rutina = new StringBuilder();
        rutina.append("Rutina: ").append(nombre).append("\n");

        for (String ejercicio : seleccionados) {
            rutina.append(ejercicio).append("\n");
        }

        gestor.guardarRutina(rutina.toString());

        JOptionPane.showMessageDialog(this, "Rutina guardada correctamente");
    }

    private void mostrarRutinas() {

        modeloLista.clear();

        ArrayList<String> rutinas = gestor.leerRutinas();

        for (String linea : rutinas) {
            modeloLista.addElement(linea);
        }
    }
}