package logica;

import modelo.Registro;
import java.util.ArrayList;

public class Recursividad {

    /**
     * Suma recursiva de lo recaudado en el día.
     * Caso base: i >= tamaño → 0
     * Caso recursivo: monto[i] + suma(i+1)
     */
    public static double sumaRecaudado(ArrayList<Registro> registros, int i) {
        if (i >= registros.size()) return 0;                       // caso base
        return registros.get(i).getMonto()
             + sumaRecaudado(registros, i + 1);                   // caso recursivo
    }

    /**
     * Conteo recursivo de autos de una marca en el registro histórico.
     * Caso base: i >= tamaño → 0
     * Caso recursivo: (1 si coincide, 0 si no) + conteo(i+1)
     */
    public static int contarPorMarca(ArrayList<Registro> registros, String marca, int i) {
        if (i >= registros.size()) return 0;                       // caso base
        int coincide = registros.get(i).getMarca().equalsIgnoreCase(marca) ? 1 : 0;
        return coincide + contarPorMarca(registros, marca, i + 1); // caso recursivo
    }

    /**
     * Conteo recursivo de autos de un color en el registro histórico.
     * Mismo esquema: base cuando i >= tamaño, recursivo sumando 1 o 0.
     */
    public static int contarPorColor(ArrayList<Registro> registros, String color, int i) {
        if (i >= registros.size()) return 0;                       // caso base
        int coincide = registros.get(i).getColor().equalsIgnoreCase(color) ? 1 : 0;
        return coincide + contarPorColor(registros, color, i + 1); // caso recursivo
    }
}