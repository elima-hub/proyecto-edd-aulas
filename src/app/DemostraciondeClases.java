// ACÁ MOVÍ TODO EL MAIN ANTERIOR, DEBIDO A QUE PIDE UN MENU, EL MAIN QUE TENIA
// LO PASÉ A HACER UNA DEMO DE QUE HASHMAPS, LISTAS DE LISTAS Y ARBOL BINARIO FUNCIONAN ENTRE SI.
// UTILIZANDO HORARIOS Y AULAS.
// EJECUTARLO INDEPENDIENTE AL MAIN ACTUAL, NO CONFUNDIR.

// 17 Diciembre - 17:20 pm EL CAMBIO DEL MAIN
// ESTE ANTIGUO MAIN ESTABA HECHO DESDE LA PRIMER AVANCE DEL PROYECTO A PRESENTAR.
// MAIN HECHO EN LA SEMANA 12 EL 28 DE 

package app;

import estructuras.*;
import aspectos.*;

public class DemostraciondeClases {
    public static void main(String[] args) {
        ListaDeListas<Integer, Aula, String, Horario> L = new ListaDeListas<>();

        // ---- Punto 1: add (insertar elementos en la lista general) ----
        System.out.println("=== Punto 1: add ===");
        System.out.println("add(3, Aula A-101)    = " + L.add(3, new Aula("A-101")));
        System.out.println("add(14, Aula B-202)   = " + L.add(14, new Aula("B-202")));  // colisiona con el 3 (14 % 11 = 3)
        System.out.println("add(21, Aula C-303)   = " + L.add(21, new Aula("C-303")));
        System.out.println("add(3, Aula repetida) = " + L.add(3, new Aula("X-999")));   // clave repetida: false

        System.out.println("\nLa lista de cada elemento recien insertado esta vacia?");
        System.out.println("elemento 3:  " + L.buscarLista(3).getLista().estaVacio());
        System.out.println("elemento 14: " + L.buscarLista(14).getLista().estaVacio());
        System.out.println("elemento 21: " + L.buscarLista(21).getLista().estaVacio());

        // ---- Punto 2: addToList (insertar en la lista de un elemento) ----
        System.out.println("\n=== Punto 2: addToList ===");
        System.out.println("addToList(3, \"3:00 pm\", Matematicas) = " + L.addToList(3, "3:00 pm", new Horario("Matematicas")));
        System.out.println("addToList(3, \"9:00 am\", Fisica)      = " + L.addToList(3, "9:00 am", new Horario("Fisica")));
        System.out.println("addToList(3, \"1:00 pm\", Quimica)     = " + L.addToList(3, "1:00 pm", new Horario("Quimica")));
        System.out.println("addToList(14, \"3:00 pm\", Programacion) = " + L.addToList(14, "3:00 pm", new Horario("Programacion")));
        System.out.println("addToList(99, \"3:00 pm\", Dibujo)     = " + L.addToList(99, "3:00 pm", new Horario("Dibujo")));  // elemento inexistente: false

        // ---- Comprobacion: se muestran los resultados ----
        System.out.println("\n=== Resultado ===");
        int[] claves = {3, 14, 21};
        for (int c : claves) {
            ElementoLista<Aula, String, Horario> E = L.buscarLista(c);
            System.out.println("El salon " + E.getValor() + " tiene estos horarios programados:");
            if (E.getLista().estaVacio()) {
                System.out.println("  (ninguno)");
            } else {
                E.getLista().inorden();
            }
            System.out.println();
        }
    }
}