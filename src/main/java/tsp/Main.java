package tsp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * Punto de entrada principal.
 *
 * Genera 50 ciudades aleatorias, construye una única ruta inicial y la resuelve
 * con las tres heurísticas, imprimiendo la distancia y el tiempo de cada una.
 */
public class Main {

    private static final int NUM_CIUDADES = 50;
    private static final long SEMILLA     = 42L;

    public static void main(String[] args) {
        Random rng = new Random(SEMILLA);

        // --- 1. Generar ciudades ---
        List<Ciudad> ciudades = new ArrayList<>(NUM_CIUDADES);
        for (int i = 0; i < NUM_CIUDADES; i++) {
            ciudades.add(new Ciudad(rng.nextDouble() * 100, rng.nextDouble() * 100));
        }

        // --- 2. Crear ruta inicial aleatoria (mezcla) ---
        List<Ciudad> ordenAleatorio = new ArrayList<>(ciudades);
        Collections.shuffle(ordenAleatorio, rng);
        Ruta rutaInicial = new Ruta(ordenAleatorio);

        System.out.println("=================================================");
        System.out.println("   Problema del Agente Viajero (TSP) — Comparativa");
        System.out.println("=================================================");
        System.out.printf("  Ciudades       : %d%n", NUM_CIUDADES);
        System.out.printf("  Distancia inicial: %.4f%n%n", rutaInicial.distanciaTotal());

        // --- 3. Definir heurísticas ---
        record Entrada(String nombre, Optimizador opt) {}
        List<Entrada> heuristicas = List.of(
            new Entrada("Escalada de Colinas", new EscaladaColinas()),
            new Entrada("Recocido Simulado",   new RecocidoSimulado()),
            new Entrada("Búsqueda Tabú",       new BusquedaTabu())
        );

        // --- 4. Ejecutar y medir ---
        System.out.printf("  %-22s  %-18s  %s%n", "Heurística", "Mejor Distancia", "Tiempo (ms)");
        System.out.println("  " + "-".repeat(55));

        for (Entrada e : heuristicas) {
            long inicio = System.currentTimeMillis();
            Ruta resultado = e.opt().resolver(rutaInicial);
            long fin = System.currentTimeMillis();

            System.out.printf("  %-22s  %-18.4f  %d ms%n",
                    e.nombre(), resultado.distanciaTotal(), (fin - inicio));
        }

        System.out.println("=================================================");
    }
}
