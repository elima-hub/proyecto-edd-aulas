package estructuras;

import java.util.Comparator;
//Primer Avance
public class BSTree <E, K>{
    private BSTNode<E, K> root;
    private Comparator<K> cmp;

    public BSTree(Comparator<K> cmp){
        root=null;
        this.cmp = cmp;
    }

    public boolean estaVacio(){
        return root==null;
    }

    private boolean vacio(BSTree<E, K> t){
        return t == null || t.estaVacio();
    }

    public BSTNode<E, K> buscar(K clave) {
        if (estaVacio()) return null;
        int r = cmp.compare(clave, root.getKey());
        if (r == 0) return root;
        if (r > 0) {
            return root.getRight() == null ? null : root.getRight().buscar(clave);
        }
        return root.getLeft() == null ? null : root.getLeft().buscar(clave);
    }

    public BSTNode<E, K> getRoot() { return root; }

    public void insertar(K clave, E contenido) {
        if (estaVacio()) {
            root = new BSTNode<>(clave, contenido);
            return;
        }
        int r = cmp.compare(clave, root.getKey());
        if (r == 0) {
            root.setContent(contenido);
        } else if (r < 0) {
            if (root.getLeft() == null) root.setLeft(new BSTree<>(cmp));
            root.getLeft().insertar(clave, contenido);
        } else {
            if (root.getRight() == null) root.setRight(new BSTree<>(cmp));
            root.getRight().insertar(clave, contenido);
        }
    }

    public void inorden() {
        if (estaVacio()) return;
        if (root.getLeft() != null) root.getLeft().inorden();
        System.out.println(root.getKey() + " -> " + root.getContent());
        if (root.getRight() != null) root.getRight().inorden();
    }

    public void recorrer() {
        if (estaVacio()) return;
        System.out.println(root.getContent());
        if (root.getLeft() != null) root.getLeft().recorrer();
        if (root.getRight() != null) root.getRight().recorrer();
    }

    public void eliminar(K clave) {
        if (estaVacio()) return;
        int r = cmp.compare(clave, root.getKey());
        if (r == 0) {

            if (vacio(root.getLeft()) && vacio(root.getRight())) {
                root = null;
                return;
            }

            if (!vacio(root.getLeft())) {
                BSTree<E, K> reemplazo = getMayorMenores();
                root.setKey(reemplazo.root.getKey());
                root.setContent(reemplazo.root.getContent());

                reemplazo.root = vacio(reemplazo.root.getLeft()) ? null : reemplazo.root.getLeft().root;
            }

            else {
                BSTree<E, K> reemplazo = getMenorMayores();
                root.setKey(reemplazo.root.getKey());
                root.setContent(reemplazo.root.getContent());

                reemplazo.root = vacio(reemplazo.root.getRight()) ? null : reemplazo.root.getRight().root;
            }
            return;
        }
        if (r > 0 && root.getRight() != null)
            root.getRight().eliminar(clave);
        else if (r < 0 && root.getLeft() != null)
            root.getLeft().eliminar(clave);
    }

    BSTree<E, K> getMayorMenores() {
        BSTree<E, K> menores = this.root.getLeft();
        while (!vacio(menores.root.getRight())) {
            menores = menores.root.getRight();
        }
        return menores;
    }

    BSTree<E, K> getMenorMayores() {
        BSTree<E, K> mayores = this.root.getRight();
        while (!vacio(mayores.root.getLeft())) {
            mayores = mayores.root.getLeft();
        }
        return mayores;
    }

    public K minimo() {
        if (estaVacio()) return null;
        if (root.getLeft() == null) return root.getKey();
        return root.getLeft().minimo();
    }

    public int contarMayores(K x) {
        if (estaVacio()) return 0;
        int cuenta = 0;
        if (cmp.compare(root.getKey(), x) > 0) {
            cuenta = 1;
            if (root.getLeft() != null) cuenta += root.getLeft().contarMayores(x);
        }
        if (root.getRight() != null) cuenta += root.getRight().contarMayores(x);
        return cuenta;
    }

    public int contarEnRango(K min, K max) {
        if (estaVacio()) return 0;
        int cuenta = 0;
        if (cmp.compare(root.getKey(), min) >= 0 && root.getLeft() != null) {
            cuenta += root.getLeft().contarEnRango(min, max);
        }
        if (cmp.compare(root.getKey(), min) >= 0 && cmp.compare(root.getKey(), max) <= 0) {
            cuenta++;
        }
        if (cmp.compare(root.getKey(), max) <= 0 && root.getRight() != null) {
            cuenta += root.getRight().contarEnRango(min, max);
        }
        return cuenta;
    }


    public BSTNode<E, K> mayorMenorQue(K clave) {
        if (estaVacio()) return null;
        if (cmp.compare(root.getKey(), clave) >= 0)
            return root.getLeft() == null ? null : root.getLeft().mayorMenorQue(clave);
        BSTNode<E, K> mejor = root.getRight() == null ? null : root.getRight().mayorMenorQue(clave);
        return mejor != null ? mejor : root;
    }

    public String listarinorden() {
        if (estaVacio()) return "";
        String texto = "";
        if (root.getLeft() != null) texto += root.getLeft().listarinorden();
        texto += root.getContent() + "\n";
        if (root.getRight() != null) texto += root.getRight().listarinorden();
        return texto;
    }

    public String listarEnRango(K min, K max) {
        if (estaVacio()) return "";
        String texto = "";
        if (cmp.compare(root.getKey(), min) > 0 && root.getLeft() != null)
            texto += root.getLeft().listarEnRango(min, max);
        if (cmp.compare(root.getKey(), min) >= 0 && cmp.compare(root.getKey(), max) <= 0)
            texto += root.getContent() + "\n";
        if (cmp.compare(root.getKey(), max) < 0 && root.getRight() != null)
            texto += root.getRight().listarEnRango(min, max);
        return texto;
    }
}