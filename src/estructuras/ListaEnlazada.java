package estructuras;

import java.util.function.Consumer;
import java.util.function.Predicate;

public class ListaEnlazada<T> {
    private Nodo<T> cabeza;
    private int tamanio;

    public void insertar(T dato) {
        Nodo<T> n = new Nodo<>(dato);
        if (cabeza == null) cabeza = n;
        else {
            Nodo<T> aux = cabeza;
            while (aux.siguiente != null) aux = aux.siguiente;
            aux.siguiente = n;
        }
        tamanio++;
    }

    public boolean eliminar(T dato) {
        if (cabeza == null) return false;
        if (cabeza.dato.equals(dato)) { cabeza = cabeza.siguiente; tamanio--; return true; }
        Nodo<T> aux = cabeza;
        while (aux.siguiente != null) {
            if (aux.siguiente.dato.equals(dato)) {
                aux.siguiente = aux.siguiente.siguiente;
                tamanio--;
                return true;
            }
            aux = aux.siguiente;
        }
        return false;
    }

    public T buscar(Predicate<T> criterio) {
        Nodo<T> aux = cabeza;
        while (aux != null) {
            if (criterio.test(aux.dato)) return aux.dato;
            aux = aux.siguiente;
        }
        return null;
    }

    public void recorrer(Consumer<T> accion) {
        Nodo<T> aux = cabeza;
        while (aux != null) {
            accion.accept(aux.dato);
            aux = aux.siguiente;
        }
    }

    public int getTamanio() { return tamanio; }
    public boolean estaVacia() { return cabeza == null; }
}