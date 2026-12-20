package aspectos;

//Parte de segundo avance
public class Horario {
    private String actividad;

    public Horario(String actividad) {
        this.actividad = actividad;
    }

    public String getActividad() { return actividad; }

    public void setActividad(String actividad) {this.actividad = actividad;}

    public String toString() {
        return actividad;
    }
}