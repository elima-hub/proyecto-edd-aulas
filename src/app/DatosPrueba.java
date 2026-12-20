package app;

import aspectos.Universidad;

//Rubrica D: datos de prueba iniciales para que se vea de que corre.

// 15 Diciembre - 17:00 pm
public class DatosPrueba {
    private static final String[] SALAS = {"A-101", "A-102", "B-201", "LAB-1", "S-01"};

    public static void cargar(Universidad u) {
        u.registrarSala("A-101", "Edificio A, piso 1", 40);
        u.registrarSala("A-102", "Edificio A, piso 1", 30);
        u.registrarSala("B-201", "Biblioteca, piso 2", 20);
        u.registrarSala("LAB-1", "Edificio C, laboratorio de computación", 25);
        u.registrarSala("S-01", "Biblioteca, sala de estudio", 8);

        u.crearReserva("A-101", "Ana Mora", "2026-12-03", "14:00", "16:00", "Tutoría de cálculo");
        u.crearReserva("A-101", "Dr. Pérez", "2026-12-03", "09:00", "10:00", "Clase de Estructura de Datos");
        u.crearReserva("A-101", "Dr. Pérez", "2026-12-04", "08:00", "10:00", "Examen parcial");
        u.crearReserva("A-102", "Luis Vera", "2026-12-03", "09:00", "10:00", "Reunión de proyecto");
        u.crearReserva("A-102", "Marta Ruiz", "2026-12-03", "10:00", "11:00", "Taller de redacción");
        u.crearReserva("B-201", "Club de Robótica", "2026-12-05", "15:00", "17:00", "Ensayo de competencia");
        u.crearReserva("B-201", "Carlos Díaz", "2026-12-03", "10:00", "12:00", "Estudio grupal");
        u.crearReserva("LAB-1", "Dra. Salas", "2026-12-03", "13:00", "15:00", "Práctica de redes");
        u.crearReserva("LAB-1", "Dra. Salas", "2026-12-04", "09:00", "11:00", "Práctica de bases de datos");
        u.crearReserva("LAB-1", "Pedro León", "2026-12-03", "08:00", "09:30", "Mantenimiento de equipos");
        u.crearReserva("S-01", "Sofía Cruz", "2026-12-03", "16:00", "17:00", "Repaso de física");
        u.crearReserva("S-01", "Julia Paz", "2026-12-03", "09:00", "10:00", "Estudio individual");
    }

    public static void mostrar(Universidad u) {
        System.out.println("--- Datos de prueba cargados ---");
        for (String codigo : SALAS) {
            System.out.println("\n" + u.consultarSala(codigo).getMensaje());
            System.out.println(u.reservasDeSala(codigo).getMensaje());
        }
    }
}
