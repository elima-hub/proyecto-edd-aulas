package aspectos;

//Reglas básicas de operación: fecha y horas válidas (sin usar java.time porque no lo sé usar)
public class Validador {

    //Formato yyyy-MM-dd
    public static boolean fechaValida(String f) {
        if (f == null || f.length() != 10 || f.charAt(4) != '-' || f.charAt(7) != '-') return false;
        for (int i = 0; i < 10; i++)
            if (i != 4 && i != 7 && !Character.isDigit(f.charAt(i))) return false;
        int anio = Integer.parseInt(f.substring(0, 4));
        int mes = Integer.parseInt(f.substring(5, 7));
        int dia = Integer.parseInt(f.substring(8, 10));
        if (anio < 1 || mes < 1 || mes > 12 || dia < 1) return false;
        return dia <= diasDelMes(anio, mes);
    }

    //Formato HH:mm
    public static boolean horaValida(String h) {
        if (h == null || h.length() != 5 || h.charAt(2) != ':') return false;
        for (int i = 0; i < 5; i++)
            if (i != 2 && !Character.isDigit(h.charAt(i))) return false;
        int hh = Integer.parseInt(h.substring(0, 2));
        int mm = Integer.parseInt(h.substring(3, 5));
        return hh <= 23 && mm <= 59;
    }

    private static int diasDelMes(int anio, int mes) {
        if (mes == 2) return (anio % 4 == 0 && (anio % 100 != 0 || anio % 400 == 0)) ? 29 : 28;
        if (mes == 4 || mes == 6 || mes == 9 || mes == 11) return 30;
        return 31;
    }
}
