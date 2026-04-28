package fitness;

public class Ejercicio {

    protected int idEjercicio;
    protected String nombre;
    protected String tipo;
    protected String descripcion;
    protected int duracionMinutos;

    public Ejercicio(int idEjercicio, String nombre, String tipo, String descripcion, int duracionMinutos) {
        this.idEjercicio = idEjercicio;
        this.nombre = nombre;
        this.tipo = tipo;
        this.descripcion = descripcion;
        this.duracionMinutos = duracionMinutos;
    }

    public String mostrarInformacion() {
        return nombre + " - " + tipo + " (" + duracionMinutos + " minutos)";
    }
}
