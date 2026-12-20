package aspectos;

//Rúbrica B: reserva de una sala en una fecha y un intervalo horario - 18 Diciembre - 22:41 pm
public class Reserva extends Horario {
    private final String responsable;
    private final String fecha;   // yyyy-MM-dd
    private final String inicio;  // HH:mm
    private final String fin;     // HH:mm

    public Reserva(String responsable, String fecha, String inicio, String fin, String motivo) {
        super(motivo);
        this.responsable = responsable;
        this.fecha = fecha;
        this.inicio = inicio;
        this.fin = fin;
    }

    public String getResponsable() { return responsable; }
    public String getFecha() { return fecha; }
    public String getInicio() { return inicio; }
    public String getFin() { return fin; }
    public String getMotivo() { return getActividad(); }

    //Fecha y hora de inicio
    public String claveInicio() { return fecha + " " + inicio; }
    public String claveFin() { return fecha + " " + fin; }

    public String toString() {
        return fecha + " | " + inicio + " - " + fin + " | " + responsable + " | " + getMotivo();
    }
}
