package tsp;

import java.util.Random;

/**
 * Heurística de Recocido Simulado (Simulated Annealing).
 *
 * Control de temperatura:
 *   - Temperatura inicial: T0
 *   - Temperatura mínima:  Tmin
 *   - Factor de enfriamiento: alpha (multiplicativo por iteración)
 *
 * Un vecino peor se acepta con probabilidad exp(-Δ / T).
 */
public class RecocidoSimulado implements Optimizador {

    private static final double T0    = 10_000.0;
    private static final double Tmin  = 1e-3;
    private static final double ALPHA = 0.995;

    private final Random random = new Random();

    @Override
    public Ruta resolver(Ruta inicial) {
        Ruta actual  = inicial;
        Ruta mejor   = inicial;
        double distActual = actual.distanciaTotal();
        double distMejor  = distActual;

        double T = T0;

        while (T > Tmin) {
            Ruta vecino = actual.generarVecino();
            double distVecino = vecino.distanciaTotal();
            double delta = distVecino - distActual;

            if (delta < 0) {
                // El vecino mejora: aceptar siempre
                actual    = vecino;
                distActual = distVecino;

                if (distVecino < distMejor) {
                    mejor     = vecino;
                    distMejor = distVecino;
                }
            } else {
                // El vecino es peor: aceptar con probabilidad exp(-delta / T)
                double probabilidad = Math.exp(-delta / T);
                if (random.nextDouble() < probabilidad) {
                    actual     = vecino;
                    distActual = distVecino;
                }
            }

            T *= ALPHA; // enfriamiento geométrico
        }

        return mejor;
    }
}
