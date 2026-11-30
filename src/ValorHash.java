public class ValorHash<V, KL, VL> {
    private V valor;
    private BSTree<VL, KL> arbol;

    public ValorHash(V valor, BSTree<VL, KL> arbol) {
        this.valor = valor;
        this.arbol = arbol;
    }

    public V getValor() { return valor; }
    public BSTree<VL, KL> getArbol() { return arbol; }
}