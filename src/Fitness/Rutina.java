package fitness;

import java.util.ArrayList;

public class Rutina {

    private int idRutina;
    private String nombreRutina;
    private ArrayList<Ejercicio> listaEjercicios;

    public Rutina(int id, String nombre) {
        this.idRutina = id;
        this.nombreRutina = nombre;
        listaEjercicios = new ArrayList<>();
    }

    public void agregarEjercicio(Ejercicio e) {
        listaEjercicios.add(e);
    }

    public ArrayList<Ejercicio> getListaEjercicios() {
        return listaEjercicios;
    }
}
