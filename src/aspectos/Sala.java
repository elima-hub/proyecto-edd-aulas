package aspectos;

//Rúbrica B: Sala/aula/laboratorio con código único, ubicación y capacidad - 18 Diciembre 23:45 pm
public class Sala extends Aula {
    private final String ubicacion;
    private final int capacidad;

    public Sala(String codigo, String ubicacion, int capacidad) {
        super(codigo);
        this.ubicacion = ubicacion;
        this.capacidad = capacidad;
    }

    public String getCodigo() { return getAula(); }
    public String getUbicacion() { return ubicacion; }
    public int getCapacidad() { return capacidad; }

    public String toString() {
        return getCodigo() + " | Ubicación: " + ubicacion + " | Capacidad: " + capacidad;
    }
}
