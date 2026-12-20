package estructuras;
//Semana 13 
public class ClaveValor<E,K>{
    private E valor;
    private K clave;
    int estatus;
    public ClaveValor(K clave, E valor){
        this.valor=valor;
        this.clave=clave;
        estatus=0;
    }
    public E getValor(){ return valor;}
    public K getClave(){return clave;}
    public void setEstatus(int e){
        estatus=e;
    }
    public int getEstatus(){ return estatus;}
}
