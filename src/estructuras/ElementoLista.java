package estructuras;

import java.util.Comparator;
//Primer Avance Semana 12 - 28 Noviembre - Entregado 8:18 pm
public class ElementoLista<V, K2, V2> {
    private V valor;
    private BSTree<V2, K2> lista;

    public ElementoLista(V valor, Comparator<K2> cmp) {
        this.valor = valor;
        this.lista = new BSTree<>(cmp);
    }

    public V getValor() { return valor; }
    public BSTree<V2, K2> getLista() { return lista; }
    public String toString() { return valor.toString(); }
}