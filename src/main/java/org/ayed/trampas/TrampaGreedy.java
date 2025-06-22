package org.ayed.trampas;

import org.ayed.balatro.BarajaFrancesa;
import org.ayed.balatro.Carta;
import org.ayed.sinergia.Sinergia;
import org.ayed.tda.colaPrioridad.ColaPrioridad;
import org.ayed.tda.comparador.Comparador;
import org.ayed.tda.lista.Lista;
import org.ayed.tda.vector.Vector;

public class TrampaGreedy {

    private static final int MANO_MAXIMA = 5;
    private static final int CARTAS_ROBADAS = 10;


    private static class Camino {
        Lista<Carta> cartas;
        int puntajeBase;
        int sinergiaTotal;

        Camino() {
            cartas = new Lista<>();
            puntajeBase = 0;
            sinergiaTotal = 0;
        }

        Camino(Camino otro) {
            cartas = new Lista<>();
            for (int i = 0; i < otro.cartas.tamanio(); i++) {
                cartas.agregar(otro.cartas.dato(i));
            }
            puntajeBase = otro.puntajeBase;
            sinergiaTotal = otro.sinergiaTotal;
        }

        int puntajeTotal() {
            return puntajeBase + sinergiaTotal;
        }
    }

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

    private static int obtenerPuntajeBase(Carta carta) {
        return carta.obtenerValor() == 1 ? 14 : carta.obtenerValor();
    }
}
