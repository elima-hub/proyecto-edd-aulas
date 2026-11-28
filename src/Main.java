public class Main {
    public static void main(String[] args) {
        ListaDeListas<Integer, Aula, String, Horario> L = new ListaDeListas<>();

        System.out.println("=== Punto 1: add ===");
        System.out.println("add(3, A-101)  = " + L.add(3, new Aula("A-101")));
        System.out.println("add(14, B-202) = " + L.add(14, new Aula("B-202")));
        System.out.println("add(21, C-303) = " + L.add(21, new Aula("C-303")));
        System.out.println("add(3, X-999)  = " + L.add(3, new Aula("X-999")));
        System.out.println("Listas vacias (3, 14, 21): " + L.buscarLista(3).getLista().estaVacio() + ", " + L.buscarLista(14).getLista().estaVacio() + ", " + L.buscarLista(21).getLista().estaVacio());

        System.out.println("\n=== Punto 2: addToList ===");
        System.out.println("addToList(3, 3:00 pm, Matematicas)    = " + L.addToList(3, "3:00 pm", new Horario("Matematicas")));
        System.out.println("addToList(3, 9:00 am, Fisica)         = " + L.addToList(3, "9:00 am", new Horario("Fisica")));
        System.out.println("addToList(3, 1:00 pm, Quimica)        = " + L.addToList(3, "1:00 pm", new Horario("Quimica")));
        System.out.println("addToList(14, 3:00 pm, Programacion)  = " + L.addToList(14, "3:00 pm", new Horario("Programacion")));
        System.out.println("addToList(3, 3:00 pm, Otra)           = " + L.addToList(3, "3:00 pm", new Horario("Otra")));
        System.out.println("addToList(99, 3:00 pm, Dibujo)        = " + L.addToList(99, "3:00 pm", new Horario("Dibujo")));

        System.out.println("\n=== Punto 3: buscarLista ===");
        int[] claves = {3, 14, 21, 99};
        for (int c : claves) {
            ElementoLista<Aula, String, Horario> E = L.buscarLista(c);
            if (E == null) {
                System.out.println("El salon " + c + " no existe\n");
            } else {
                System.out.println("El Salon " + E.getValor() + " tiene estos horarios programados:");
                if (E.getLista().estaVacio()) System.out.println("(ninguno)\n");
                else System.out.println(E.getLista());
            }
        }
    }
}