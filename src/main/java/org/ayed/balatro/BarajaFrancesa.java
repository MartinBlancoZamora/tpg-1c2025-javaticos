package org.ayed.balatro;

import org.ayed.tda.vector.Vector;
import org.ayed.tda.vector.ExcepcionVector;

public class BarajaFrancesa {
    private final Vector<Carta> cartas;
    private int posicionActual;

    /**
     * Constructor que genera las 52 cartas y las mezcla aleatoriamente.
     */
    public BarajaFrancesa() {
        cartas = new Vector<>();


        for (Carta.Palo palo : Carta.Palo.values()) {
            for (int valor = 1; valor <= 13; valor++) {
                cartas.agregar(new Carta(valor, palo));
            }
        }

        mezclarCartas();
        posicionActual = 0;
    }

    /**
     * Mezcla las cartas usando el algoritmo de Fisher-Yates.
     */
    private void mezclarCartas() {
        int n = cartas.tamanio();
        for (int i = n - 1; i > 0; i--) {
            int j = (int) (Math.random() * (i + 1));
            try {
                Carta tmp = cartas.dato(i);
                cartas.modificarDato(cartas.dato(j), i);
                cartas.modificarDato(tmp, j);
            } catch (ExcepcionVector e) {
                throw new RuntimeException("Error al mezclar cartas: " + e.getMessage());
            }
        }
    }

    /**
     * Verifica si quedan cartas por repartir en la baraja.
     *
     * @return true si hay cartas disponibles, false si no.
     */
    public boolean quedanCartas() {
        return posicionActual < cartas.tamanio();
    }

    /**
     * Devuelve la siguiente carta del mazo.
     *
     * @return Carta no repetida del mazo.
     * @throws IllegalStateException si no quedan cartas.
     */
    public Carta sacarCarta() {
        if (!quedanCartas()) {
            throw new IllegalStateException("No quedan cartas en la baraja.");
        }
        try {
            return cartas.dato(posicionActual++);
        } catch (ExcepcionVector e) {
            throw new RuntimeException("Error al sacar carta: " + e.getMessage());
        }
    }

    /**
     * Devuelve una copia del vector que contiene todas las cartas de la baraja.
     *
     * Esta copia puede utilizarse para acceder al conjunto completo de cartas
     * (por ejemplo, para analizar sinergias o construir combinaciones) sin
     * modificar el contenido interno de la baraja original.
     *
     * @return un nuevo {@code Vector<Carta>} con las cartas actuales de la baraja.
     */
    public Vector<Carta> obtenerCartas() {
        return new Vector<>(cartas);
    }

}
