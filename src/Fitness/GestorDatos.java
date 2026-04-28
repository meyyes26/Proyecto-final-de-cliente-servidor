package fitness;

import java.io.FileWriter;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

public class GestorDatos {

    public void guardarRutina(String rutina) {
        try {
            FileWriter writer = new FileWriter("rutinas.txt", true);
            writer.write(rutina + "\n");
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Esta es una nueva opción que agregaremos para poder guardar las rutinas, estas quedaran guardardas correctamente.
    public ArrayList<String> leerRutinas() {

        ArrayList<String> lista = new ArrayList<>();

        try {
            BufferedReader reader = new BufferedReader(new FileReader("rutinas.txt"));
            String linea;

            while ((linea = reader.readLine()) != null) {
                lista.add(linea);
            }

            reader.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }
}