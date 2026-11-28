import java.util.Comparator;

public class ListaDeListas<K1, V1, K2 extends Comparable<K2>, V2> {
    private MapaDispersion<K1, ElementoLista<V1, K2, V2>> mapa;
    private Comparator<K2> cmp;

    public ListaDeListas() {
        this(11);
    }

    public ListaDeListas(int B) {
        mapa = new MapaDispersion<>(B);
        cmp = Comparator.naturalOrder();
    }

    public boolean add(K1 clave, V1 valor) {
        if (mapa.contieneclave(clave)) return false;
        return mapa.almacenar(clave, new ElementoLista<>(valor, cmp));
    }

    public boolean addToList(K1 claveElemento, K2 claveNueva, V2 valorNuevo) {
        ElementoLista<V1, K2, V2> elemento = mapa.get(claveElemento);
        if (elemento == null) return false;
        if (elemento.getLista().buscar(claveNueva) != null) return false;
        elemento.getLista().insertar(claveNueva, valorNuevo);
        return true;
    }

    public ElementoLista<V1, K2, V2> buscarLista(K1 clave) {
        return mapa.get(clave);
    }
}