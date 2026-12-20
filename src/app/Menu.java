package app;

import java.util.Scanner;
import aspectos.Reserva;
import aspectos.Resultado;
import aspectos.Universidad;

// COMENZADO EL 16 DICIEMBRE - TERMINADO EL 18 DICIEMBRE A LAS 20:20 pm
// Rubrica D: Programa de consola con menú persistente (solo entrada/salida; la lógica está en Universidad)
public class Menu {
    private final Universidad universidad;
    private final Scanner in = new Scanner(System.in);

    public Menu(Universidad universidad) {
        this.universidad = universidad;
    }

    public void iniciar() {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerOpcion();
            ejecutar(opcion);
        } while (opcion != 0);
    }

    private void mostrarMenu() {
        System.out.println("\n=== SISTEMA DE RESERVAS UNIVERSITARIAS ===");
        System.out.println("1. Registrar sala          5. Ver reservas de una sala");
        System.out.println("2. Consultar sala          6. Reservas por rango");
        System.out.println("3. Crear reserva           7. Cancelar reserva");
        System.out.println("4. Consultar disponibilidad");
        System.out.println("8. Listar salas            0. Salir");
    }

    private void ejecutar(int opcion) {
        if (opcion == 1) registrarSala();
        else if (opcion == 2) consultarSala();
        else if (opcion == 3) crearReserva();
        else if (opcion == 4) consultarDisponibilidad();
        else if (opcion == 5) verReservas();
        else if (opcion == 6) reservasPorRango();
        else if (opcion == 7) cancelarReserva();
        else if (opcion == 8) System.out.println(universidad.listarSalas().getMensaje());
        else if (opcion == 0) System.out.println("Cerrando el sistema. ¡Hasta luego!");
        else System.out.println("Opción no válida.");
    }

    // Req. C: Registrar sala
    private void registrarSala() {
        String codigo = leer("Código: ");
        String ubicacion = leer("Ubicación: ");
        int capacidad = leerEntero("Capacidad: ");
        mostrar(universidad.registrarSala(codigo, ubicacion, capacidad));
    }

    //Consultar sala
    private void consultarSala() {
        Resultado r = universidad.consultarSala(leer("Código: "));
        System.out.println(r.isExito() ? r.getMensaje() : "Motivo: " + r.getMensaje());
    }

    //Crear reserva
    private void crearReserva() {
        String sala = leer("Sala: ");
        String responsable = leer("Responsable: ");
        String fecha = leer("Fecha (yyyy-MM-dd): ");
        String inicio = leer("Inicio (HH:mm): ");
        String fin = leer("Fin (HH:mm): ");
        String motivo = leer("Motivo: ");
        mostrar(universidad.crearReserva(sala, responsable, fecha, inicio, fin, motivo));
    }

    //Consultar disponibilidad
    private void consultarDisponibilidad() {
        String sala = leer("Sala: ");
        String fecha = leer("Fecha (yyyy-MM-dd): ");
        String inicio = leer("Inicio (HH:mm): ");
        String fin = leer("Fin (HH:mm): ");
        Resultado r = universidad.consultarDisponibilidad(sala, fecha, inicio, fin);
        System.out.println("Resultado: " + (r.isExito() ? "disponible." : "no disponible."));
        System.out.println((r.isExito() ? "Detalle: " : "Motivo: ") + r.getMensaje());
    }

    //Ver reservas de una sala (cronológico)
    private void verReservas() {
        Resultado r = universidad.reservasDeSala(leer("Sala: "));
        System.out.println(r.isExito() ? r.getMensaje() : "Motivo: " + r.getMensaje());
    }

    //Consultar por rango de fechas
    private void reservasPorRango() {
        String sala = leer("Sala: ");
        String desde = leer("Desde (yyyy-MM-dd): ");
        String hasta = leer("Hasta (yyyy-MM-dd): ");
        Resultado r = universidad.reservasPorRango(sala, desde, hasta);
        System.out.println(r.isExito() ? r.getMensaje() : "Motivo: " + r.getMensaje());
    }

    //Cancelar reserva (con confirmación)
    private void cancelarReserva() {
        String sala = leer("Sala: ");
        String fecha = leer("Fecha (yyyy-MM-dd): ");
        String inicio = leer("Hora de inicio (HH:mm): ");
        Reserva r = universidad.buscarReserva(sala, fecha, inicio);
        if (r == null) {
            mostrar(universidad.cancelarReserva(sala, fecha, inicio));
            return;
        }
        System.out.println("Reserva encontrada: " + r);
        String confirmar = leer("¿Confirmar cancelación? (s/n): ");
        if (confirmar.equalsIgnoreCase("s")) mostrar(universidad.cancelarReserva(sala, fecha, inicio));
        else System.out.println("Cancelación abortada. La reserva se mantiene.");
    }

    //Informar claramente éxito o motivo del rechazo
    private void mostrar(Resultado r) {
        System.out.println("Resultado: " + (r.isExito() ? "operación exitosa." : "operación rechazada."));
        System.out.println((r.isExito() ? "Detalle: " : "Motivo: ") + r.getMensaje());
    }

    private String leer(String mensaje) {
        System.out.print(mensaje);
        return in.hasNextLine() ? in.nextLine().trim() : "";
    }

    private int leerEntero(String mensaje) {
        try {
            return Integer.parseInt(leer(mensaje));
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private int leerOpcion() {
        System.out.print("Opción: ");
        if (!in.hasNextLine()) return 0;
        try {
            return Integer.parseInt(in.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
