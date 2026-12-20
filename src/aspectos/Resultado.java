package aspectos;

//Rúbrica B/C: Presentación de éxito/rechazo del procedimiento de y su explicación / AUXILIAR - 18 Diciembre 23:21 pm
public class Resultado {
    private final boolean exito;
    private final String mensaje;

    private Resultado(boolean exito, String mensaje) {
        this.exito = exito;
        this.mensaje = mensaje;
    }

    public static Resultado ok(String mensaje) { return new Resultado(true, mensaje); }
    public static Resultado error(String motivo) { return new Resultado(false, motivo); }

    public boolean isExito() { return exito; }
    public String getMensaje() { return mensaje; }
}
