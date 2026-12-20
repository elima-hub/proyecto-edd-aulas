package app;

import aspectos.Universidad;

// ESTE ES EL MAIN OFICIAL, NO CORRE PRUEBAS NI DEMUESTRA NADA
// SINO VA DIRECTO A CORRER TODO EL PROGRAMA.
public class MainOficial {
    public static void main(String[] args) {
        Universidad universidad = new Universidad();
        DatosPrueba.cargar(universidad);
        DatosPrueba.mostrar(universidad);
        new Menu(universidad).iniciar();
    }
}
