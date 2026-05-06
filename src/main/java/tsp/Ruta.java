package tsp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Ruta {
    private final List<Ciudad> ciudades;
    private static final Random random = new Random();

    public Ruta(List<Ciudad> ciudades) {
        this.ciudades = new ArrayList<>(ciudades);
    }

    public double distanciaTotal() {
        double total = 0.0;
        int n = ciudades.size();
        for (int i = 0; i < n; i++) {
            total += ciudades.get(i).distanciaA(ciudades.get((i + 1) % n));
        }
        return total;
    }

    /**
     * Genera un vecino aplicando el movimiento 2-opt:
     * invierte el segmento entre dos índices aleatorios distintos.
     */
    public Ruta generarVecino() {
        List<Ciudad> nueva = new ArrayList<>(ciudades);
        int n = nueva.size();
        int i = random.nextInt(n);
        int j;
        do {
            j = random.nextInt(n);
        } while (j == i);

        if (i > j) {
            int tmp = i; i = j; j = tmp;
        }

        // Invertir el segmento [i, j]
        while (i < j) {
            Collections.swap(nueva, i, j);
            i++;
            j--;
        }
        return new Ruta(nueva);
    }

    public List<Ciudad> getCiudades() {
        return Collections.unmodifiableList(ciudades);
    }

    @Override
    public String toString() {
        return String.format("Distancia=%.4f, Ciudades=%d", distanciaTotal(), ciudades.size());
    }
}
