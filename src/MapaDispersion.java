public class MapaDispersion<K, V> {
    private static final int vacia = 0, llena = 1, eliminada = 2;

    private Object[] claves;
    private Object[] valores;
    private int[] estados;
    private int B;
    private int tamano;

    public MapaDispersion(int B) {
        this.B = B;
        claves = new Object[B];
        valores = new Object[B];
        estados = new int[B];
    }

    private int h(K clave) {
        return Math.abs(clave.hashCode() % B);
    }

    private int hash(K clave, int i) {
        return (h(clave) + i) % B;
    }

    private int buscar(K clave) {
        for (int i = 0; i < B; i++) {
            int pos = hash(clave, i);
            if (estados[pos] == vacia) return -1;
            if (estados[pos] == llena && claves[pos].equals(clave)) return pos;
        }
        return -1;
    }

    public boolean almacenar(K clave, V valor) {
        int pos = buscar(clave);
        if (pos != -1) {
            valores[pos] = valor;
            return true;
        }
        for (int i = 0; i < B; i++) {
            pos = hash(clave, i);
            if (estados[pos] != llena) {
                claves[pos] = clave;
                valores[pos] = valor;
                estados[pos] = llena;
                tamano++;
                return true;
            }
        }
        return false;
    }

    public V get(K clave) {
        int pos = buscar(clave);
        return pos == -1 ? null : (V) valores[pos];
    }

    public V remove(K clave) {
        int pos = buscar(clave);
        if (pos == -1) return null;
        V valor = (V) valores[pos];
        claves[pos] = null;
        valores[pos] = null;
        estados[pos] = eliminada;
        tamano--;
        return valor;
    }

    public boolean contieneclave(K clave) {
        return buscar(clave) != -1;
    }

    public int size() {
        return tamano;
    }

    public String toString() {
        String s = "";
        for (int i = 0; i < B; i++) {
            if (estados[i] == llena) s += i + ": " + claves[i] + " -> " + valores[i] + "\n";
            else if (estados[i] == eliminada) s += i + ": eliminada\n";
            else s += i + ": vacia\n";
        }
        return s;
    }
}