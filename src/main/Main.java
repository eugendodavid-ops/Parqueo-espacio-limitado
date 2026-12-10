package main;

import estructuras.*;
import java.util.Scanner;
import logica.*;
import modelo.*;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static Parqueo parqueo = new Parqueo();

    public static void main(String[] args) {
        int op;
        do {
            System.out.println("\n=== PARQUEO (capacidad " + parqueo.getCapacidad() + ") ===");
            System.out.println("1. Registrar entrada de auto");
            System.out.println("2. Registrar salida de auto (por chapa)");
            System.out.println("3. Ver estado del parqueo");
            System.out.println("4. Ver cola de espera");
            System.out.println("5. Ver historial de entradas/salidas");
            System.out.println("6. Total recaudado (recursivo)");
            System.out.println("7. Contar autos por marca en el historial de salidas (recursivo)");
            System.out.println("8. Contar autos por color en el historial de salidas (recursivo)");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            op = leerInt();
            switch (op) {
                case 1 -> registrarEntrada();
                case 2 -> registrarSalida();
                case 3 -> verEstado();
                case 4 -> verEspera();
                case 5 -> verHistorial();
                case 6 -> System.out.printf("Total recaudado: $%.2f%n", parqueo.totalRecaudado());
                case 7 -> contarMarca();
                case 8 -> contarColor();
                case 0 -> System.out.println("Adiós");
                default -> System.out.println("Opción inválida");
            }
        } while (op != 0);
    }

    static int leerInt() {
        try { return Integer.parseInt(sc.nextLine().trim()); }
        catch (Exception e) { return -1; }
    }

    static void registrarEntrada() {
        System.out.print("Chapa: ");
        String ch = sc.nextLine().trim();
        System.out.print("Marca: ");
        String ma = sc.nextLine().trim();
        System.out.print("Color: ");
        String co = sc.nextLine().trim();
        if (ch.isEmpty() || ma.isEmpty() || co.isEmpty()) {
            System.out.println("Datos inválidos");
            return;
        }
        Auto a = new Auto(ch, ma, co, System.currentTimeMillis());
        if (parqueo.entrarAuto(a)) System.out.println("Auto entró al parqueo.");
        else System.out.println("Parqueo lleno. Auto en cola de espera.");
    }

    static void registrarSalida() {
        if (parqueo.getParqueo().estaVacia()) {
            System.out.println("Parqueo vacío.");
            return;
        }
        System.out.print("Chapa a sacar: ");
        String ch = sc.nextLine().trim();
        Auto a = parqueo.sacarAuto(ch);
        if (a == null) {
            System.out.println("No se encontró ese auto.");
        } else {
            double monto = parqueo.getRegistros()
                    .get(parqueo.getRegistros().size() - 1).getMonto();
            System.out.println("Salió " + a + " — cobrado: $" + monto);
        }
    }

    static void verEstado() {
        if (parqueo.getParqueo().estaVacia()) {
            System.out.println("Parqueo vacío.");
            return;
        }
        System.out.println("--- Parqueo (tope = último en entrar) ---");
        Pila<Auto> aux = new Pila<>();
        while (!parqueo.getParqueo().estaVacia()) {
            Auto a = parqueo.getParqueo().pop();
            System.out.println(a);
            aux.push(a);
        }
        while (!aux.estaVacia()) parqueo.getParqueo().push(aux.pop());
    }

    static void verEspera() {
        if (parqueo.getEspera().estaVacia()) {
            System.out.println("Sin autos en espera.");
            return;
        }
        System.out.println("--- Cola de espera ---");
        Cola<Auto> aux = new Cola<>();
        while (!parqueo.getEspera().estaVacia()) {
            Auto a = parqueo.getEspera().desencolar();
            System.out.println(a);
            aux.encolar(a);
        }
        while (!aux.estaVacia()) parqueo.getEspera().encolar(aux.desencolar());
    }

    static void verHistorial() {
        if (parqueo.getHistorial().estaVacia()) {
            System.out.println("Historial vacío.");
            return;
        }
        parqueo.getHistorial().recorrer(System.out::println);
    }

    static void contarMarca() {
        if (parqueo.getRegistros().isEmpty()) {
            System.out.println("Historial vacío.");
            return;
        }
        System.out.print("Marca a contar: ");
        String m = sc.nextLine().trim();
        int c = Recursividad.contarPorMarca(parqueo.getRegistros(), m, 0);
        System.out.println("Autos marca " + m + ": " + c);
    }

    static void contarColor() {
        if (parqueo.getRegistros().isEmpty()) {
            System.out.println("Historial vacío.");
            return;
        }
        System.out.print("Color a contar: ");
        String c = sc.nextLine().trim();
        int n = Recursividad.contarPorColor(parqueo.getRegistros(), c, 0);
        System.out.println("Autos color " + c + ": " + n);
    }
}