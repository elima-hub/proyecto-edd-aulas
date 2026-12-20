package estructuras;

import java.util.Comparator;
//Primer avance Semana 12 - 28 Noviembre - Entregado a las 8:18 am
public class ListaDeListas<K1 extends Comparable<K1>, V1, K2 extends Comparable<K2>, V2> {
    private MapaHash<ElementoLista<V1, K2, V2>, K1> mapa;
    private Comparator<K2> cmp;

    public ListaDeListas() {
        this(11);
    }

    public ListaDeListas(int B) {
        mapa = new MapaHash<>(clave -> clave.hashCode(), (a, b) -> a.compareTo(b), B);
        cmp = (a, b) -> a.compareTo(b);
    }

    // Punto 1 - Avance 1 Semana 12
    public boolean add(K1 clave, V1 valor) {
        if (mapa.contieneclave(clave)) return false;
        return mapa.add(clave, new ElementoLista<>(valor, cmp));
    }

    // Punto 2 - Avance 2 Semana 12
    public boolean addToList(K1 claveElemento, K2 claveNueva, V2 valorNuevo) {
        ElementoLista<V1, K2, V2> elemento = mapa.buscar(claveElemento);
        if (elemento == null) return false;
        elemento.getLista().insertar(claveNueva, valorNuevo);
        return true;
    }

    // Punto 3 - Avance 2 Semana 12
    public ElementoLista<V1, K2, V2> buscarLista(K1 clave) {
        return mapa.buscar(clave);
    }

    // Req. Estructura: buscar en el listado de datos de un contenido por clave
    public V2 buscarEnLista(K1 claveElemento, K2 clave) {
        ElementoLista<V1, K2, V2> elemento = mapa.buscar(claveElemento);
        if (elemento == null) return null;
        BSTNode<V2, K2> nodo = elemento.getLista().buscar(clave);
        return nodo == null ? null : nodo.getContent();
    }

    // Req. Estructura: verificar si un elemento del listado existe / cumple (ver también anteriorA)
    public boolean existeEnLista(K1 claveElemento, K2 clave) {
        return buscarEnLista(claveElemento, clave) != null;
    }

    // Req. Estructura: eliminar un elemento del listado de datos de un contenido
    public boolean eliminarDeLista(K1 claveElemento, K2 clave) {
        ElementoLista<V1, K2, V2> elemento = mapa.buscar(claveElemento);
        if (elemento == null || elemento.getLista().buscar(clave) == null) return false;
        elemento.getLista().eliminar(clave);
        return true;
    }

    // Req. Estructura: imprimir en orden el listado de datos de un contenido
    public String listaEnOrden(K1 claveElemento) {
        ElementoLista<V1, K2, V2> elemento = mapa.buscar(claveElemento);
        if (elemento == null) return "";
        return elemento.getLista().listarinorden();
    }

    // Req. Estructura: buscar elementos del listado dentro de un rango de claves [min, max]
    public String listaEnRango(K1 claveElemento, K2 min, K2 max) {
        ElementoLista<V1, K2, V2> elemento = mapa.buscar(claveElemento);
        if (elemento == null) return "";
        return elemento.getLista().listarEnRango(min, max);
    }

    // Req. Estructura: dato con la mayor clave estrictamente menor que 'limite' (manejo de conflictos)
    public V2 anteriorA(K1 claveElemento, K2 limite) {
        ElementoLista<V1, K2, V2> elemento = mapa.buscar(claveElemento);
        if (elemento == null) return null;
        BSTNode<V2, K2> nodo = elemento.getLista().mayorMenorQue(limite);
        return nodo == null ? null : nodo.getContent();
    }

    public String listarElementos() {
        return mapa.listarValores();
    }
}