package logica;

import estructuras.*;
import modelo.Auto;
import modelo.Registro;

import java.time.Duration;
import java.util.ArrayList;

public class Parqueo {
    private final int CAPACIDAD = 5;
    private final double TARIFA_POR_HORA = 50.0;

    private Pila<Auto> parqueo = new Pila<>(); // pila principal
    private Cola<Auto> espera = new Cola<>(); // autos esperando
    private ListaEnlazada<Registro> historial = new ListaEnlazada<>();
    private ArrayList<Registro> registros = new ArrayList<>(); // para recursividad

    public boolean entrarAuto(Auto a) {
        if (parqueo.tamanio() < CAPACIDAD) {
            parqueo.push(a);
            return true;
        }
        espera.encolar(a);
        return false;
    }

    /** Saca un auto concreto moviendo temporalmente los de adelante. */
    public Auto sacarAuto(String chapa) {
        Pila<Auto> aux = new Pila<>();
        Auto encontrado = null;
        while (!parqueo.estaVacia()) {
            Auto a = parqueo.pop();
            if (a.getChapa().equalsIgnoreCase(chapa)) {
                encontrado = a;
                break;
            }
            aux.push(a);
        }
        // devolver los movidos
        while (!aux.estaVacia())
            parqueo.push(aux.pop());
        // cobrar
        if (encontrado != null) {
            long horaSalida = System.currentTimeMillis();
            encontrado.setHoraSalida(horaSalida);
            double monto = calcularMonto(encontrado.getHoraEntrada(), horaSalida);
            Registro r = new Registro(
                    encontrado.getChapa(),
                    encontrado.getMarca(),
                    encontrado.getColor(),
                    encontrado.getHoraEntrada(),
                    horaSalida,
                    monto);
            historial.insertar(r);
            registros.add(r);
            // si hay espera, entra el siguiente
            if (!espera.estaVacia())
                parqueo.push(espera.desencolar());
        }
        return encontrado;
    }

    public double calcularMonto(long entrada, long salida) {
        double horas = Math.max(1, (salida - entrada) / 3_600_000.0);
        return horas * TARIFA_POR_HORA;
    }

    public Pila<Auto> getParqueo() {
        return parqueo;
    }

    public Cola<Auto> getEspera() {
        return espera;
    }

    public ListaEnlazada<Registro> getHistorial() {
        return historial;
    }

    public ArrayList<Registro> getRegistros() {
        return registros;
    }

    public int getCapacidad() {
        return CAPACIDAD;
    }

    public double totalRecaudado() {
        return Recursividad.sumaRecaudado(registros, 0);
    }
}