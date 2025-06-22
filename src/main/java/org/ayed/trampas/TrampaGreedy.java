package org.ayed.trampas;

import org.ayed.balatro.BarajaFrancesa;
import org.ayed.balatro.Carta;
import org.ayed.sinergia.Sinergia;
import org.ayed.tda.colaPrioridad.ColaPrioridad;
import org.ayed.tda.comparador.Comparador;
import org.ayed.tda.lista.Lista;
import org.ayed.tda.vector.Vector;

/**
 * La clase {@code TrampaGreedy} implementa una estrategia para seleccionar la mejor mano posible
 * de cartas utilizando un algoritmo greedy con cola de prioridad.
 *
 * <p>
 * Se roban 10 cartas de una baraja y se busca generar la mejor mano de 5 cartas (MANO_MAXIMA) evaluando
 * tanto el puntaje base de cada carta como la sinergia entre cartas.
 * </p>
 */
public class TrampaGreedy {

    private static final int MANO_MAXIMA = 5;
    private static final int CARTAS_ROBADAS = 10;

    /**
     * Representa un camino parcial de construcción de mano de cartas,
     * acumulando el puntaje base y sinergias.
     */
    private static class Camino {
        Lista<Carta> cartas;
        int puntajeBase;
        int sinergiaTotal;

        /**
         * Constructor por defecto: crea un camino vacío.
         */
        Camino() {
            cartas = new Lista<>();
            puntajeBase = 0;
            sinergiaTotal = 0;
        }

        /**
         * Constructor por copia.
         *
         * @param otro el camino a copiar
         */
        Camino(Camino otro) {
            cartas = new Lista<>();
            for (int i = 0; i < otro.cartas.tamanio(); i++) {
                cartas.agregar(otro.cartas.dato(i));
            }
            puntajeBase = otro.puntajeBase;
            sinergiaTotal = otro.sinergiaTotal;
        }

        /**
         * Calcula el puntaje total de este camino.
         *
         * @return la suma del puntaje base y la sinergia total
         */
        int puntajeTotal() {
            return puntajeBase + sinergiaTotal;
        }
    }

    /**
     * Genera una mano de cartas de tamaño máximo utilizando una estrategia greedy
     * sobre un conjunto de cartas robadas de la baraja.
     *
     * @param baraja   la baraja desde la que se roban las cartas
     * @param objetivo el puntaje objetivo a alcanzar
     * @return una lista con las cartas seleccionadas que maximizan el puntaje (o alcanzan el objetivo)
     */
    public static Lista<Carta> trampaGreedy(BarajaFrancesa baraja, int objetivo) {
        Vector<Carta> cartasRobadas = new Vector<>();
        for (int i = 0; i < CARTAS_ROBADAS && baraja.quedanCartas(); i++) {
            cartasRobadas.agregar(baraja.sacarCarta());
        }

        int totalCartas = cartasRobadas.tamanio();
        Carta[] arregloCartas = new Carta[totalCartas];
        for (int i = 0; i < totalCartas; i++) {
            arregloCartas[i] = cartasRobadas.dato(i);
        }
        Sinergia sinergia = new Sinergia(arregloCartas);

        Comparador<Camino> comparador = new Comparador<Camino>() {
            public int comparar(Camino a, Camino b) {
                return Integer.compare(a.puntajeTotal(), b.puntajeTotal());
            }
        };

        ColaPrioridad<Camino> cola = new ColaPrioridad<>(comparador);
        Camino mejor = new Camino();

        for (int i = 0; i < totalCartas; i++) {
            Carta c = cartasRobadas.dato(i);
            Camino inicial = new Camino();
            inicial.cartas.agregar(c);
            inicial.puntajeBase = obtenerPuntajeBase(c);
            cola.agregar(inicial);
        }

        while (!cola.vacio()) {
            Camino actual = cola.eliminar();
            int tamanioActual = actual.cartas.tamanio();
            if (tamanioActual == MANO_MAXIMA) {
                if (actual.puntajeTotal() > mejor.puntajeTotal()) {
                    mejor = new Camino(actual);
                }
                if (actual.puntajeTotal() >= objetivo) {
                    return actual.cartas;
                }
            } else {
                for (int i = 0; i < totalCartas; i++) {
                    Carta c = cartasRobadas.dato(i);
                    boolean yaUsada = false;
                    for (int j = 0; j < tamanioActual && !yaUsada; j++) {
                        if (actual.cartas.dato(j).equals(c)) {
                            yaUsada = true;
                        }
                    }
                    if (!yaUsada) {
                        Camino nuevo = new Camino(actual);
                        nuevo.cartas.agregar(c);
                        nuevo.puntajeBase += obtenerPuntajeBase(c);
                        for (int k = 0; k < tamanioActual; k++) {
                            nuevo.sinergiaTotal += sinergia.calcularSinergiaEntre(c, actual.cartas.dato(k));
                        }
                        cola.agregar(nuevo);
                    }
                }
            }
        }

        return mejor.cartas;
    }

    /**
     * Devuelve el puntaje base de una carta.
     * Si la carta es un As el valor es 14
     *
     * @param carta la carta a evaluar
     * @return el puntaje base de la carta
     */
    private static int obtenerPuntajeBase(Carta carta) {
        return carta.obtenerValor() == 1 ? 14 : carta.obtenerValor();
    }
}
