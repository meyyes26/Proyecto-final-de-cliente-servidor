package fitness;

import java.util.ArrayList;

public class Usuario {

    private int idUsuario;
    private String nombreUsuario;
    private String contraseña;
    private ArrayList<Rutina> listaRutinas;

    public Usuario(int id, String nombre, String contraseña) {
        this.idUsuario = id;
        this.nombreUsuario = nombre;
        this.contraseña = contraseña;
        listaRutinas = new ArrayList<>();
    }

    public boolean iniciarSesion(String nombre, String pass) {
        return nombreUsuario.equals(nombre) && contraseña.equals(pass);
    }

    public void crearRutina(Rutina r) {
        listaRutinas.add(r);
    }
}
