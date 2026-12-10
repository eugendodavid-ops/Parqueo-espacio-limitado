package estructuras;

public class Pila<T> {
    private static class Nodo<T> {
        T dato;
        Nodo<T> siguiente;
        Nodo(T dato) { this.dato = dato; }
    }

    private Nodo<T> tope;
    private int tamanio = 0;

    public void push(T dato) {
        Nodo<T> n = new Nodo<>(dato);
        n.siguiente = tope;
        tope = n;
        tamanio++;
    }

    public T pop() {
        if (tope == null) return null;
        T d = tope.dato;
        tope = tope.siguiente;
        tamanio--;
        return d;
    }

    public T peek() { return tope == null ? null : tope.dato; }
    public boolean estaVacia() { return tope == null; }
    public int tamanio() { return tamanio; }
}