package org.ayed.balatro;

import java.util.Random;

public class Joker {
    private int valor;
    private static final Random RANDOM = new Random();

    /**
     * Constructor que asigna un valor aleatorio entre 1 y 5 al Joker.
     */
    public Joker() {
        this.valor = RANDOM.nextInt(5) + 1;
        System.out.println("Se agregó un Joker con valor: " + this.valor);
    }

    /**
     * Obtiene el valor del Joker.
     * @return El valor del Joker.
     */
    public int obtenerValor() {
        return valor;
    }
}
