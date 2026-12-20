package aspectos;

import estructuras.ElementoLista;
import estructuras.ListaDeListas;

//Rúbrica B/C: administra salas y sus reservas sobre la estructura mixta.
//HashMap -> ABB
// 17 Diciembre - 23:00 pm
public class Universidad {
    private final ListaDeListas<String, Sala, String, Reserva> salas = new ListaDeListas<>(211);

    public Resultado registrarSala(String codigo, String ubicacion, int capacidad) {
        codigo = normalizar(codigo);
        if (codigo.isEmpty() || vacio(ubicacion)) return Resultado.error("El código y la ubicación son obligatorios.");
        if (capacidad <= 0) return Resultado.error("La capacidad debe ser un número mayor que 0.");
        if (!salas.add(codigo, new Sala(codigo, ubicacion.trim(), capacidad)))
            return Resultado.error("Ya existe una sala con el código " + codigo + " (o no hay espacio en el índice).");
        return Resultado.ok("Sala " + codigo + " registrada.");
    }

    public Resultado consultarSala(String codigo) {
        Sala s = buscarSala(codigo);
        if (s == null) return Resultado.error("La sala " + normalizar(codigo) + " no existe.");
        return Resultado.ok(s.toString());
    }

    public Resultado crearReserva(String codigo, String responsable, String fecha, String inicio, String fin, String motivo) {
        codigo = normalizar(codigo);
        if (buscarSala(codigo) == null) return Resultado.error("La sala " + codigo + " no existe.");
        if (vacio(responsable) || vacio(motivo)) return Resultado.error("El responsable y el motivo son obligatorios.");
        String error = validarIntervalo(fecha, inicio, fin);
        if (error != null) return Resultado.error(error);
        Reserva choque = conflicto(codigo, fecha, inicio, fin);
        if (choque != null)
            return Resultado.error("la sala tiene una reserva de " + choque.getInicio() + " a " + choque.getFin()
                    + " el " + choque.getFecha() + ".");
        Reserva r = new Reserva(responsable.trim(), fecha, inicio, fin, motivo.trim());
        salas.addToList(codigo, r.claveInicio(), r);
        return Resultado.ok("Reserva registrada: " + r);
    }

    public Resultado consultarDisponibilidad(String codigo, String fecha, String inicio, String fin) {
        codigo = normalizar(codigo);
        if (buscarSala(codigo) == null) return Resultado.error("La sala " + codigo + " no existe.");
        String error = validarIntervalo(fecha, inicio, fin);
        if (error != null) return Resultado.error(error);
        Reserva choque = conflicto(codigo, fecha, inicio, fin);
        if (choque != null)
            return Resultado.error("existe una reserva incompatible de " + choque.getInicio() + " a " + choque.getFin()
                    + " el " + choque.getFecha() + ".");
        return Resultado.ok("El intervalo está libre.");
    }

    public Resultado reservasDeSala(String codigo) {
        codigo = normalizar(codigo);
        if (buscarSala(codigo) == null) return Resultado.error("La sala " + codigo + " no existe.");
        String texto = salas.listaEnOrden(codigo);
        if (texto.isEmpty()) return Resultado.ok("La sala " + codigo + " no tiene reservas.");
        return Resultado.ok(texto.trim());
    }

    public Resultado reservasPorRango(String codigo, String desde, String hasta) {
        codigo = normalizar(codigo);
        if (buscarSala(codigo) == null) return Resultado.error("La sala " + codigo + " no existe.");
        if (!Validador.fechaValida(desde) || !Validador.fechaValida(hasta))
            return Resultado.error("Las fechas deben ser válidas con formato yyyy-MM-dd.");
        if (desde.compareTo(hasta) > 0) return Resultado.error("La fecha inicial no puede ser posterior a la final.");
        String texto = salas.listaEnRango(codigo, desde + " 00:00", hasta + " 23:59");
        if (texto.isEmpty())
            return Resultado.ok("No hay reservas en " + codigo + " entre " + desde + " y " + hasta + ".");
        return Resultado.ok(texto.trim());
    }

    public Reserva buscarReserva(String codigo, String fecha, String inicio) {
        return salas.buscarEnLista(normalizar(codigo), fecha + " " + inicio);
    }

    public Resultado cancelarReserva(String codigo, String fecha, String inicio) {
        codigo = normalizar(codigo);
        if (buscarSala(codigo) == null) return Resultado.error("La sala " + codigo + " no existe.");
        Reserva r = buscarReserva(codigo, fecha, inicio);
        if (r == null)
            return Resultado.error("no hay una reserva en " + codigo + " el " + fecha + " que comience a las " + inicio + ".");
        salas.eliminarDeLista(codigo, r.claveInicio());
        return Resultado.ok("Reserva cancelada: " + r);
    }

    public Resultado listarSalas() {
        String texto = salas.listarElementos();
        if (texto.isEmpty()) return Resultado.ok("No hay salas registradas.");
        return Resultado.ok(texto.trim());
    }

    private Sala buscarSala(String codigo) {
        ElementoLista<Sala, String, Reserva> e = salas.buscarLista(normalizar(codigo));
        return e == null ? null : e.getValor();
    }

    // Como no hay solapes en la sala, la reserva con mayor inicio < fin nuevo es la única que puede chocar
    private Reserva conflicto(String codigo, String fecha, String inicio, String fin) {
        Reserva previa = salas.anteriorA(codigo, fecha + " " + fin);
        if (previa != null && previa.claveFin().compareTo(fecha + " " + inicio) > 0) return previa;
        return null;
    }

    private String validarIntervalo(String fecha, String inicio, String fin) {
        if (!Validador.fechaValida(fecha)) return "La fecha no es válida (formato yyyy-MM-dd).";
        if (!Validador.horaValida(inicio) || !Validador.horaValida(fin)) return "Las horas no son válidas (formato HH:mm).";
        if (fin.compareTo(inicio) <= 0) return "La hora final debe ser posterior a la inicial.";
        return null;
    }

    private String normalizar(String codigo) { return codigo == null ? "" : codigo.trim().toUpperCase(); }

    private boolean vacio(String s) { return s == null || s.trim().isEmpty(); }
}
