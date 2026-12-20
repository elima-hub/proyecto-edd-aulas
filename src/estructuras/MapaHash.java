package estructuras;

import java.util.function.ToIntFunction;
import java.util.Comparator;
//Primer avance que antes se llamaba MapaDispersión pero se cambió por MapaHash en clase.
// SEMANA 12 el 28 de Noviembre - Entregado a las 8:18 am
public class MapaHash <E, K> {
    private ClaveValor<E,K> A[];
    private ToIntFunction<K> funcionHash;
    private Comparator<K> cmp;
    private int n;
    private int max=100;
    public MapaHash(ToIntFunction<K> funcionHash, Comparator<K> cmp){
        this(funcionHash, cmp, 100);
    }
    public MapaHash(ToIntFunction<K> funcionHash, Comparator<K> cmp, int max){
        A = new ClaveValor[max];
        n=0;
        this.max=max;
        this.funcionHash = funcionHash;
        this.cmp=cmp;
    }
    public boolean add(K clave, E valor){
        if(n==max) return false;
        if(contieneclave(clave)) return false;
        return add(clave, valor, 0);
    }
    private boolean add(K clave, E valor, int i){
        if(i==max) return false;
        int h = funcionHash.applyAsInt(clave);
        int indice = Math.abs((h+i) % max);
        if(A[indice]!=null && A[indice].getEstatus()==1 && cmp.compare(A[indice].getClave(),clave)==0) //A[indice].getClave(),clave)==0)
            return false;
        if(A[indice]==null || (A[indice]!=null && A[indice].getEstatus()!=1)){
            A[indice] = new ClaveValor(clave, valor);
            A[indice].setEstatus(1);
            n++;
            return true;
        } else{
            return add(clave, valor, i+1);
        }

    }

    private int buscarIndice(K clave, int i){
        if(i==max) return -1;
        int h = funcionHash.applyAsInt(clave);
        int indice = Math.abs((h+i) % max);
        if(A[indice]==null) return -1;
        if(A[indice].getEstatus()==1 && cmp.compare(A[indice].getClave(), clave)==0)
            return indice;
        else{
            return buscarIndice(clave, i+1);
        }
    }
    public E buscar(K clave){
        int indice = buscarIndice(clave, 0);
        if(indice==-1) return null;
        return A[indice].getValor();
    }
    public boolean contieneclave(K clave){
        return buscarIndice(clave, 0)!=-1;
    }
    public E remove(K clave){
        int indice = buscarIndice(clave, 0);
        if(indice==-1) return null;
        E valor = A[indice].getValor();
        A[indice].setEstatus(2);
        n--;
        return valor;
    }
    public int size(){
        return n;
    }
    public void imprimir(){
        for(int i=0; i<max; i++)
            if (A[i]!=null && A[i].getEstatus()==1)
                System.out.println(A[i].getClave() + " " + A[i].getValor());
    }
    public String toString(){
        String s = "";
        for(int i=0; i<max; i++){
            if(A[i]!=null && A[i].getEstatus()==1) s += i + ": " + A[i].getClave() + " -> " + A[i].getValor() + "\n";
            else if(A[i]!=null && A[i].getEstatus()==2) s += i + ": eliminada\n";
            else s += i + ": vacia\n";
        }
        return s;
    }

    public String listarValores(){
        String texto = "";
        for(int i=0; i<max; i++)
            if(A[i]!=null && A[i].getEstatus()==1) texto += A[i].getValor() + "\n";
        return texto;
    }
}
