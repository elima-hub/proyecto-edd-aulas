import java.util.Comparator;

public class ListaDeListas<K extends Comparable<K>, V, KL extends Comparable<KL>, VL> {
    private MapaHash<ValorHash<V, KL, VL>, K> tabla;
    private Comparator<KL> cmpArbol;

    public ListaDeListas() {
        Comparator<K> cmpTabla = Comparator.naturalOrder();
        tabla = new MapaHash<>(Object::hashCode, cmpTabla);
        cmpArbol = Comparator.naturalOrder();
    }

    public boolean add(K clave, V valor) {
        if (tabla.buscar(clave) != null) return false;
        tabla.add(clave, new ValorHash<>(valor, new BSTree<>(cmpArbol)));
        return true;
    }

    public boolean addToList(K clave, KL claveArbol, VL contenidoArbol) {
        ValorHash<V, KL, VL> valorTabla = tabla.buscar(clave);
        if (valorTabla == null) return false;
        BSTree<VL, KL> arbol = valorTabla.getArbol();
        if (arbol.buscar(claveArbol) != null) return false;
        arbol.insertar(claveArbol, contenidoArbol);
        return true;
    }

    public ValorHash<V, KL, VL> buscarLista(K clave) {
        return tabla.buscar(clave);
    }
}