package tsp;

/**
 * Heurística de Escalada de Colinas (Hill Climbing).
 * Acepta un vecino únicamente si mejora (reduce) la distancia total.
 * Se detiene cuando ningún vecino generado en la iteración mejora la solución actual.
 */
public class EscaladaColinas implements Optimizador {

    private static final int MAX_ITERACIONES  = 10_000;
    private static final int VECINOS_POR_ITER = 20;

    @Override
    public Ruta resolver(Ruta inicial) {
        Ruta actual = inicial;
        double distActual = actual.distanciaTotal();

        for (int iter = 0; iter < MAX_ITERACIONES; iter++) {
            boolean mejoro = false;

            for (int v = 0; v < VECINOS_POR_ITER; v++) {
                Ruta vecino = actual.generarVecino();
                double distVecino = vecino.distanciaTotal();

                if (distVecino < distActual) {
                    actual = vecino;
                    distActual = distVecino;
                    mejoro = true;
                    break; // primer vecino que mejora (first-improvement)
                }
            }

            if (!mejoro) {
                break; // óptimo local alcanzado
            }
        }

        return actual;
    }
}
