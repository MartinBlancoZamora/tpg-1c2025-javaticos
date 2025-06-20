package org.ayed.tda.sinergia;

import java.util.Random;

import org.ayed.balatro.Carta;
import org.ayed.tda.grafo.Grafo;
import org.ayed.tda.lista.Lista;

/**
 * Clase que modela la sinergia entre cartas de una baraja francesa.
 *
 * Esta clase genera un grafo donde cada nodo es una carta y las aristas
 * representan la sinergia entre pares de cartas, calculada según reglas
 * específicas: - + 5 si las cartas son del mismo palo - + 15 si las cartas
 * tienen el mismo número/figura - + 12 - diferencia absoluta de puntajes base,
 * con mínimo 0 - Un factor aleatorio entre 0 y 5
 *
 * La sinergia se calcula para x cantidad de cartas del mazo y se mantiene
 * constante durante la ejecución del programa.
 */
public class Sinergia {

    private final Carta[] cartas;
    private final int[][] sinergias;
    private final Random random;
    private final Grafo<Carta> grafoSinergia;

    /**
     * Constructor que recibe un arreglo arbitrario de cartas y calcula la
     * sinergia.
     *
     * @param cartas conjunto de cartas para analizar.
     */
    public Sinergia(Carta[] cartas) {
        this.cartas = cartas;
        this.sinergias = new int[cartas.length][cartas.length];
        this.random = new Random();
        this.grafoSinergia = new Grafo<>();

        calcularSinergias();
        construirGrafo();
    }

    /**
     * Constructor por defecto que calcula sinergia para las 52 cartas estándar.
     */
    public Sinergia() {
        this(crearCartasEstandar());
    }

    private static Carta[] crearCartasEstandar() {
        Carta[] cartas = new Carta[52];
        int idx = 0;
        for (Carta.Palo palo : Carta.Palo.values()) {
            for (int valor = 1; valor <= 13; valor++) {
                cartas[idx++] = new Carta(valor, palo);
            }
        }
        return cartas;
    }

    private void calcularSinergias() {
        int n = cartas.length;
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                int s = calcularSinergiaEntre(cartas[i], cartas[j]);
                sinergias[i][j] = s;
                sinergias[j][i] = s;
            }
        }
    }

    /**
     * Calcula la sinergia entre dos cartas específicas según las siguientes
     * reglas: - +5 si las cartas tienen el mismo palo. - +15 si tienen el mismo
     * valor. - +(12 - diferencia absoluta entre puntajes base), mínimo 0. -
     * +[0,5] valor aleatorio.
     *
     * @param carta1 La primera carta.
     * @param carta2 La segunda carta.
     * @return La sinergia calculada entre ambas cartas.
     */
    public int calcularSinergiaEntre(Carta carta1, Carta carta2) {
        int sinergia = 0;
        int puntaje1 = puntajeBase(carta1);
        int puntaje2 = puntajeBase(carta2);

        if (carta1.obtenerPalo() == carta2.obtenerPalo()) {
            sinergia += 5;
        }
        if (carta1.obtenerValor() == carta2.obtenerValor()) {
            sinergia += 15;
        }
        sinergia += 12 - Math.abs(puntaje1 - puntaje2);
        sinergia += random.nextInt(6);
        return sinergia;
    }

    /**
     * Devuelve el puntaje base de una carta. Si la carta es un As (valor 1), su
     * puntaje base es 14. En caso contrario, el puntaje base es igual al valor
     * de la carta.
     *
     * @param carta La carta a evaluar.
     * @return El puntaje base de la carta.
     */
    private int puntajeBase(Carta carta) { // SI ES A CAMBIAR ---------------------------------------------------------IMPORTANTE---------------
        if (carta.obtenerValor() == 1) {
            return 14;
        } else {
            return carta.obtenerValor();
        }
    }

    /**
     * Construye el grafo de sinergias entre cartas. Cada carta es un vértice y
     * cada arista representa la sinergia entre dos cartas, con el peso
     * correspondiente.
     */
    private void construirGrafo() {
        int n = cartas.length;
        for (Carta carta : cartas) {
            grafoSinergia.agregarVertice(carta);
        }
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                grafoSinergia.agregarArista(cartas[i], cartas[j], sinergias[i][j]);
            }
        }
    }

    /**
     * Devuelve el grafo que representa la sinergia entre las cartas.
     *
     * @return Grafo de sinergia con vértices como cartas y aristas ponderadas
     * según la sinergia.
     */
    public Grafo<Carta> obtenerGrafoSinergia() {
        return grafoSinergia;
    }

    /**
     * Devuelve la sinergia previamente calculada entre dos cartas.
     *
     * @param carta1 La primera carta.
     * @param carata2 La segunda carta.
     * @return El valor entero de sinergia entre ambas cartas.
     * @throws IllegalArgumentException si alguna carta no pertenece al conjunto
     * original.
     */
    public int obtenerSinergia(Carta carta1, Carta carata2) {
        int i = indiceDeCarta(carta1);
        int j = indiceDeCarta(carata2);
        return sinergias[i][j];
    }

    /**
     * Busca el índice de una carta en el arreglo original de cartas.
     *
     * @param carta La carta a buscar.
     * @return El índice correspondiente a la carta.
     * @throws IllegalArgumentException si la carta no se encuentra en el
     * conjunto.
     */
    private int indiceDeCarta(Carta carta) {
        for (int i = 0; i < cartas.length; i++) {
            if (cartas[i].equals(carta)) {
                return i;
            }
        }
        throw new IllegalArgumentException("Carta no encontrada en el conjunto.");
    }

    /**
     * Calcula el puntaje total de una mano (lista ordenada) de cartas, sumando
     * puntajes base y las sinergias entre cartas consecutivas.
     *
     * @param mano Lista ordenada de cartas.
     * @return Puntaje total de la mano considerando sinergias.
     */
    public int puntajeMano(Lista<Carta> mano) {
        int total = 0;

        for (int i = 0; i < mano.tamanio(); i++) {
            total += puntajeBase(mano.dato(i));
        }

        for (int k = 0; k < mano.tamanio() - 1; k++) {
            Carta c1 = mano.dato(k);
            Carta c2 = mano.dato(k + 1);
            int sinergia = obtenerSinergia(c1, c2);
            // Acá imprimimos solo las sinergias usadas
            System.out.println(c1.obtenerValor() + " de " + c1.obtenerPalo()
                    + " <-> " + c2.obtenerValor() + " de " + c2.obtenerPalo()
                    + " => Sinergia usada: " + sinergia);
            total += sinergia;
        }

        return total;
    }

        /**
     * Calcula el puntaje total de una mano (lista ordenada) de cartas, sumando
     * puntajes base y las sinergias entre cartas consecutivas.
     *
     * @param mano Lista ordenada de cartas.
     * @return Puntaje total de la mano considerando sinergias.
     */
    public int puntajeManoGenerativo(Lista<Carta> mano) {
        int total = 0;

        for (int i = 0; i < mano.tamanio(); i++) {
            total += puntajeBase(mano.dato(i));
        }

        for (int k = 0; k < mano.tamanio() - 1; k++) {
            Carta c1 = mano.dato(k);
            Carta c2 = mano.dato(k + 1);
            int sinergia = obtenerSinergia(c1, c2);
            total += sinergia;
        }

        return total;
    }

    /**
     * Imprime, para cada carta, la sinergia más alta que tiene con otra carta
     * del conjunto.
     */
    public void imprimirSinergia(Lista<Carta> mano) {
        for (int i = 0; i < mano.tamanio(); i++) {
            for (int j = i + 1; j < mano.tamanio(); j++) {
                Carta carta1 = mano.dato(i);
                Carta carta2 = mano.dato(j);
                int sinergia = obtenerSinergia(carta1, carta2);
                System.out.println(carta1.obtenerValor() + " de " + carta1.obtenerPalo()
                        + " <-> " + carta2.obtenerValor() + " de " + carta2.obtenerPalo()
                        + " => Sinergia: " + sinergia);
            }
        }
    }

}
