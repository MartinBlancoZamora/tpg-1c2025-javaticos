package org.ayed.balatro;

import java.util.Random;

public class Carta {
    private int valor;
    private static final Random RANDOM = new Random();

    /**
     * Constructor que asigna un valor aleatorio entre 1 y 13 a la carta.
     */
    public Carta() {
        this.valor = RANDOM.nextInt(13) + 1;
        System.out.println("Se agregó una carta con valor: " + this.valor);
    }

    /**
     * Obtiene el valor de la carta.
     * @return El valor de la carta.
     */
    public int obtenerValor() {
        return valor;
    }
}
