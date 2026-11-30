import java.util.function.ToIntFunction;
import java.util.Comparator;

class MapaHash <E, K> {
    private ClaveValor<E,K> A[];
    private ToIntFunction<K> funcionHash;
    private Comparator<K> cmp;
    private int n;
    private int i;
    private int max=100;

    public MapaHash(ToIntFunction<K> funcionHash, Comparator<K> cmp){
        A = new ClaveValor[100];
        n=0; i=0;
        this.funcionHash = funcionHash;
        this.cmp=cmp;
    }

    public void add(K clave, E valor){
        if(n==max) return;
        if(i==max) return;
        int h = funcionHash.applyAsInt(clave);
        int indice = Math.abs((h+i) % max);
        if(A[indice]!=null && A[indice].getEstatus()==1 && cmp.compare(A[indice].getClave(),clave)==0){
            i=0;
            return;
        }
        if(A[indice]==null || (A[indice]!=null && A[indice].getEstatus()!=1)){
            A[indice] = new ClaveValor(clave, valor);
            A[indice].setEstatus(1);
            i=0;
            n++;
            return;
        } else{
            i++;
            add(clave, valor);
        }
    }

    public E buscar(K clave){
        if(i==n){
            i=0;
            return null;
        }
        int h = funcionHash.applyAsInt(clave);
        int indice = Math.abs((h+i) % max);
        if(A[indice]!=null && cmp.compare(A[indice].getClave(), clave)==0 && A[indice].getEstatus()==1){
            i=0;
            return A[indice].getValor();
        }
        else{
            i++;
            return buscar(clave);
        }
    }

    public void imprimir(){
        for(int i=0; i<max; i++)
            if (A[i]!=null && A[i].getEstatus()==1)
                System.out.println(A[i].getClave() + " " + A[i].getValor());
    }
}