package estructuras;

public class Cola<T> {
    private static class Nodo<T> {
        T dato;
        Nodo<T> siguiente;
        Nodo(T dato) { this.dato = dato; }
    }

    private Nodo<T> frente, fin;
    private int tamanio;

    public void encolar(T dato) {
        Nodo<T> n = new Nodo<>(dato);
        if (fin == null) { frente = fin = n; }
        else { fin.siguiente = n; fin = n; }
        tamanio++;
    }

    public T desencolar() {
        if (frente == null) return null;
        T d = frente.dato;
        frente = frente.siguiente;
        if (frente == null) fin = null;
        tamanio--;
        return d;
    }

    public T frente() { return frente == null ? null : frente.dato; }
    public boolean estaVacia() { return frente == null; }
    public int getTamanio() { return tamanio; }
}