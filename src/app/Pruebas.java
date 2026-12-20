package app;

import aspectos.Resultado;
import aspectos.Universidad;

//TODOS los casos de prueba obligatorios (fuera del main de la aplicación).
// La salida de esto es lo que importa para la documentación @Eddy
// 18 Diciembre - 13:35 pm
public class Pruebas {
    private static int ok = 0, fallos = 0;

    public static void main(String[] args) {
        Universidad u = new Universidad();
        u.registrarSala("A-101", "Edificio A", 40);
        u.registrarSala("A-102", "Edificio A", 30);
        u.registrarSala("B-201", "Biblioteca", 20);
        String d = "2026-12-03";

        System.out.println("Prueba 1: sala existente e inexistente");
        verificar("A-101 existe", u.consultarSala("A-101").isExito());
        verificar("Z-999 no existe", !u.consultarSala("Z-999").isExito());
        verificar("Código repetido rechazado", !u.registrarSala("A-101", "Otro", 10).isExito());
        verificar("Reserva en sala inexistente rechazada", !u.crearReserva("Z-999", "X", d, "09:00", "10:00", "M").isExito());

        System.out.println("\nPrueba 2: inserción no cronológica y listado ordenado");
        u.crearReserva("A-101", "Ana", d, "15:00", "16:00", "Tarde");
        u.crearReserva("A-101", "Beto", d, "09:00", "10:00", "Mañana");
        u.crearReserva("A-101", "Carla", d, "11:00", "12:00", "Medio día");
        String lista = u.reservasDeSala("A-101").getMensaje();
        System.out.println(lista);
        verificar("Orden 09:00 < 11:00 < 15:00",
                lista.indexOf("09:00 -") < lista.indexOf("11:00 -") && lista.indexOf("11:00 -") < lista.indexOf("15:00 -"));

        System.out.println("\nPrueba 3: reservas contiguas");
        verificar("09:00-10:00 aceptada", u.crearReserva("B-201", "Ana", d, "09:00", "10:00", "Uno").isExito());
        verificar("10:00-11:00 aceptada", u.crearReserva("B-201", "Beto", d, "10:00", "11:00", "Dos").isExito());

        System.out.println("\nPrueba 4: reserva superpuesta");
        Resultado r = u.crearReserva("B-201", "Carla", d, "09:30", "10:30", "Choque");
        System.out.println("Motivo: " + r.getMensaje());
        verificar("09:30-10:30 rechazada", !r.isExito());
        verificar("Motivo menciona una reserva incompatible", r.getMensaje().contains("10:00 a 11:00"));
        verificar("Fin anterior al inicio rechazado", !u.crearReserva("B-201", "X", d, "12:00", "11:00", "M").isExito());
        verificar("Fecha inválida rechazada", !u.crearReserva("B-201", "X", "2026-02-30", "12:00", "13:00", "M").isExito());

        System.out.println("\nPrueba 5: mismo horario en salas distintas");
        verificar("A-102 09:00-10:00 aceptada (A-101 ya tiene 09:00-10:00)",
                u.crearReserva("A-102", "Dani", d, "09:00", "10:00", "Simultánea").isExito());

        System.out.println("\nPrueba 6: cancelar libera el horario");
        verificar("Intervalo 10:00-11:00 ocupado en B-201", !u.consultarDisponibilidad("B-201", d, "10:00", "11:00").isExito());
        verificar("Cancelación exitosa", u.cancelarReserva("B-201", d, "10:00").isExito());
        verificar("Intervalo 10:00-11:00 libre tras cancelar", u.consultarDisponibilidad("B-201", d, "10:00", "11:00").isExito());
        verificar("Se puede reservar de nuevo", u.crearReserva("B-201", "Eli", d, "10:00", "11:00", "Nueva").isExito());
        verificar("Cancelar reserva inexistente rechazado", !u.cancelarReserva("B-201", d, "18:00").isExito());
        verificar("Cancelar la raíz del ABB (15:00)", u.cancelarReserva("A-101", d, "15:00").isExito());
        lista = u.reservasDeSala("A-101").getMensaje();
        System.out.println(lista);
        verificar("Quedan 09:00 y 11:00, sin 15:00", lista.contains("09:00 -") && lista.contains("11:00 -") && !lista.contains("15:00 -"));

        System.out.println("\nPrueba 7: consulta por rango");
        u.crearReserva("A-101", "Fer", "2026-12-10", "08:00", "09:00", "Otra semana");
        String con = u.reservasPorRango("A-101", "2026-12-03", "2026-12-05").getMensaje();
        System.out.println(con);
        verificar("Rango con resultados (sin la del 10)", con.contains("09:00 -") && !con.contains("2026-12-10"));
        String sin = u.reservasPorRango("A-101", "2026-12-20", "2026-12-25").getMensaje();
        System.out.println(sin);
        verificar("Rango sin resultados", sin.startsWith("No hay reservas"));

        System.out.println("\nResumen: " + ok + " correctas, " + fallos + " fallidas.");
    }

    private static void verificar(String descripcion, boolean condicion) {
        if (condicion) ok++; else fallos++;
        System.out.println("  [" + (condicion ? "OK" : "FALLO") + "] " + descripcion);
    }
}
