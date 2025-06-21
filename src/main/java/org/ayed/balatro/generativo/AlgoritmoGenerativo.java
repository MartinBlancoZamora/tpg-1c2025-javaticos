package org.ayed.balatro.generativo;

import org.ayed.balatro.BarajaFrancesa;
import org.ayed.balatro.Mano;
import org.ayed.tda.comparador.Comparador;
import org.ayed.tda.conjunto.ConjuntoOrdenado;
import org.ayed.tda.lista.Lista;
import org.ayed.tda.numeroGrande.NumeroGrande;

public class AlgoritmoGenerativo {
    private static double PROBABILIDAD_MUTACION = 0.2; // Tiene que estar entre 0 y 1; 0.2 es un 20% de chances
    private int cantidadManos;
    private int generaciones;
    private BarajaFrancesa baraja;

     /**
     * Constructor del algoritmo generativo.
     *
     * @param cantidadManos cantidad de manos que se generan
     * @param generaciones  número total de generaciones que se ejecutarán.
     * @param baraja        baraja de cartas que se utilizará para generar las manos.
     */
    public AlgoritmoGenerativo(int cantidadManos, int generaciones, BarajaFrancesa baraja) {
        this.cantidadManos = cantidadManos;
        this.generaciones = generaciones;
        this.baraja = baraja;
    }

     /**
     * Ejecuta el algoritmo generativo y devuelve la mejor mano encontrada
     *
     * @return la mejor Mano generada tras de ejecutar el algoritmo
     */
    public Mano generarMejorMano() {
        ConjuntoOrdenado<NumeroGrande> manos_iniciales = new ConjuntoOrdenado<>(new Comparador<NumeroGrande>() {
            // Comparador para numeroGrande
            @Override
            public int comparar(NumeroGrande a, NumeroGrande b) {
                if (a.esMayorOIgual(b)) {
                    if (b.esMayorOIgual(a)) return 0; // si entra aca a y b son iguales
                    return 1;
                } else {
                    return -1; // a < b
                }
            }
        });

        Lista<Mano> manos = new Lista<>();

        for (int i = 0; i < cantidadManos; i++) {
            Mano m = generarManoAleatoria();
            NumeroGrande puntaje = m.calcularPuntaje();
            manos_iniciales.agregar(puntaje);
            manos.agregar(m);
        }

        for (int gen = 0; gen < generaciones; gen++) {
            Mano mejor1 = null;
            Mano mejor2 = null;
            NumeroGrande p1 = new NumeroGrande("0");
            NumeroGrande p2 = new NumeroGrande("0");

            for (int i = 0; i < manos.tamanio(); i++) {
                Mano m = manos.dato(i);
                NumeroGrande puntaje = m.calcularPuntaje();
                if (puntaje.esMayorOIgual(p1)) {
                    p2 = p1;
                    mejor2 = mejor1;
                    p1 = puntaje;
                    mejor1 = m;
                } else if (puntaje.esMayorOIgual(p2)) {
                    p2 = puntaje;
                    mejor2 = m;
                }
            }

            Mano hijo = cruzarManos(mejor1, mejor2);
            mutar(hijo, PROBABILIDAD_MUTACION);

            int peorIndice = 0;
            NumeroGrande peorPuntaje = manos.dato(0).calcularPuntaje();
            for (int i = 1; i < manos.tamanio(); i++) {
                NumeroGrande puntaje = manos.dato(i).calcularPuntaje();
                if (puntaje.menorQue(peorPuntaje)) {
                    peorPuntaje = puntaje;
                    peorIndice = i;
                }
            }
            manos.modificarDato(hijo, peorIndice);
        }

        Mano mejor = manos.dato(0);
        NumeroGrande mejorPuntaje = mejor.calcularPuntaje();

        for (int i = 1; i < manos.tamanio(); i++) {
            NumeroGrande p = manos.dato(i).calcularPuntaje();
            if (p.esMayorOIgual(mejorPuntaje)) {
                mejor = manos.dato(i);
                mejorPuntaje = p;
            }
        }

        return mejor;
    }

     /**
     * Genera una mano aleatoria de 5 cartas
     *
     * @return una nueva mano con 5 cartas random
     */
    private Mano generarManoAleatoria() {
        Mano m = new Mano(baraja);
        for (int i = 0; i < 5; i++) {
            m.agregarCartaSinMensaje();
        }
        return m;
    }

     /**
     * Mezcla dos manos (a y b) para generar una nueva
     * Se agarran ciertas cartas de cada mano
     *
     * @param a primera mano
     * @param b segunda mano
     * @return mano proveniente de la mezcla.
     */
    private Mano cruzarManos(Mano a, Mano b) {
        Mano nueva = new Mano(baraja);
        for (int i = 0; i < 5; i++) {
            if (i % 2 == 0) {
                nueva.agregarCarta(a.getCarta(i));
            } else {
                nueva.agregarCarta(b.getCarta(i));
            }
        }
        return nueva;
    }

     /**
     * Aplica una mutación aleatoria a una mano con una probabilidad determinada.
     * Reemplaza cartas aleatoriamente en algunas posiciones.
     *
     * @param m mano a mutar.
      * @param probabilidad, las chances de que sucesa una mutacion
     */
    private void mutar(Mano m, double probabilidad) {
        for (int i = 0; i < 5; i++) {
            if (Math.random() < probabilidad) {
                m.remplazarCarta(i, baraja.sacarCarta());
            }
        }
    }
}
