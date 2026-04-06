package pilha;

public class Pilha<T> {
    private static class No<E> { E v; No<E> nx; No(E v, No<E> nx){ this.v=v; this.nx=nx; } }
    private No<T> topo; private int tam;
    public void push(T v){ topo = new No<>(v, topo); tam++; }
    public T pop(){ if(isEmpty()) throw new IllegalStateException("Pilha vazia"); T v=topo.v; topo=topo.nx; tam--; return v; }
    public T top(){ if(isEmpty()) throw new IllegalStateException("Pilha vazia"); return topo.v; }
    public boolean isEmpty(){ return tam==0; }
    public int size(){ return tam; }
    public void clear(){ topo=null; tam=0; }
    @Override public String toString(){ StringBuilder sb=new StringBuilder("[topo -> "); for(No<T> n=topo;n!=null;n=n.nx){ sb.append(n.v); if(n.nx!=null) sb.append(", "); } return sb.append("]").toString(); }
}