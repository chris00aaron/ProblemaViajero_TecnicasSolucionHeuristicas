package tsp;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Heurística de Búsqueda Tabú (Tabu Search).
 *
 * Memoria de movimientos:
 *   - Se representa como un par de índices (i, j) del intercambio 2-opt aplicado.
 *   - La lista tabú es una cola de tamaño fijo (TABU_SIZE). Cuando se llena,
 *     el movimiento más antiguo es eliminado (FIFO).
 *   - En cada iteración se evalúan CANDIDATOS vecinos; se elige el mejor que
 *     no esté en la lista tabú (o que iguale el criterio de aspiración).
 */
public class BusquedaTabu implements Optimizador {

    private static final int MAX_ITERACIONES = 5_000;
    private static final int CANDIDATOS      = 30;
    private static final int TABU_SIZE       = 20;

    // Representa un movimiento 2-opt por sus dos índices
    private record Movimiento(int i, int j) {}

    @Override
    public Ruta resolver(Ruta inicial) {
        Ruta actual  = inicial;
        Ruta mejor   = inicial;
        double distMejor = mejor.distanciaTotal();

        Deque<Movimiento> listaTabu = new ArrayDeque<>(TABU_SIZE);

        for (int iter = 0; iter < MAX_ITERACIONES; iter++) {
            Ruta mejorVecino   = null;
            double distMejorVecino = Double.MAX_VALUE;
            Movimiento movMejor = null;

            for (int c = 0; c < CANDIDATOS; c++) {
                // Generamos el vecino y registramos el movimiento usado
                int n = actual.getCiudades().size();
                int i = (int) (Math.random() * n);
                int j;
                do { j = (int) (Math.random() * n); } while (j == i);
                if (i > j) { int tmp = i; i = j; j = tmp; }

                Movimiento mov = new Movimiento(i, j);
                Ruta vecino = actual.generarVecino();
                double distVecino = vecino.distanciaTotal();

                boolean esTabu = listaTabu.contains(mov);

                // Criterio de aspiración: aceptar si supera al mejor global, aunque sea tabú
                if (!esTabu || distVecino < distMejor) {
                    if (distVecino < distMejorVecino) {
                        mejorVecino    = vecino;
                        distMejorVecino = distVecino;
                        movMejor       = mov;
                    }
                }
            }

            if (mejorVecino == null) {
                break; // todos los candidatos eran tabú
            }

            actual = mejorVecino;

            // Actualizar lista tabú
            if (listaTabu.size() >= TABU_SIZE) {
                listaTabu.pollFirst(); // eliminar movimiento más antiguo
            }
            listaTabu.addLast(movMejor);

            // Actualizar mejor global
            if (distMejorVecino < distMejor) {
                mejor     = mejorVecino;
                distMejor = distMejorVecino;
            }
        }

        return mejor;
    }
}
