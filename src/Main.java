public class Main {
    public static void main(String[] args) {
        ListaDeListas<Integer, Aula, String, Horario> L = new ListaDeListas<>();

        System.out.println("add(3)    = " + L.add(3, new Aula("A-101")));
        System.out.println("add(103)  = " + L.add(103, new Aula("B-202")));
        System.out.println("add(21)   = " + L.add(21, new Aula("C-303")));
        System.out.println("add(3)    = " + L.add(3, new Aula("X-999")));
        System.out.println("listas vacias (3, 103) = " + L.buscarLista(3).getArbol().estaVacio() + ", " + L.buscarLista(103).getArbol().estaVacio());

        System.out.println("addToList(3, 3:00 pm)   = " + L.addToList(3, "3:00 pm", new Horario("Matematicas")));
        System.out.println("addToList(3, 9:00 am)   = " + L.addToList(3, "9:00 am", new Horario("Fisica")));
        System.out.println("addToList(3, 3:00 pm)   = " + L.addToList(3, "3:00 pm", new Horario("Otra")));
        System.out.println("addToList(103, 3:00 pm) = " + L.addToList(103, "3:00 pm", new Horario("Programacion")));
        System.out.println("addToList(99, 3:00 pm)  = " + L.addToList(99, "3:00 pm", new Horario("Dibujo")));

        for (int c : new int[]{99, 3, 103, 21}) {
            ValorHash<Aula, String, Horario> E = L.buscarLista(c);
            if (E == null) System.out.println("El salon " + c + " no existe");
            else System.out.println("El Salon " + E.getValor() + " tiene estos horarios programados:\n" + E.getArbol());
        }
    }
}