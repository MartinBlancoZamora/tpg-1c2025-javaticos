package org.ayed.tda.trampas;

import org.ayed.balatro.BarajaFrancesa;
import org.ayed.balatro.Carta;
import org.ayed.tda.lista.Lista;
import org.ayed.tda.sinergia.Sinergia;
import org.ayed.tda.vector.Vector;

public class fuerzaBruta {

    private static final int CARTAS_ROBADAS = 10;
    
    /**
     * Simula una trampa por fuerza bruta para encontrar la mejor mano posible
     * de 5 cartas entre 10 robadas de una baraja.
     *
     * @param baraja La baraja desde la cual se roban las cartas
     * @return Lista con la mejor combinación de 5 cartas
     */
    public static Lista<Carta> FuerzaBruta(BarajaFrancesa baraja) {
        // Robar 10 cartas
        Vector<Carta> cartasRobadas = new Vector<>();
        for (int i = 0; i < CARTAS_ROBADAS && baraja.quedanCartas(); i++) {
            cartasRobadas.agregar(baraja.sacarCarta());
        }

        int total = cartasRobadas.tamanio();
        Carta[] arregloCartas = new Carta[total];
        for (int i = 0; i < total; i++) {
            arregloCartas[i] = cartasRobadas.dato(i);
        }

        Sinergia sinergia = new Sinergia(arregloCartas);

        Lista<Carta> mejorMano = new Lista<>();
        int mejorPuntaje = -1;

        // Probar todas las combinaciones de 5 cartas
        for (int i = 0; i < total; i++) {
            for (int j = i + 1; j < total; j++) {
                for (int k = j + 1; k < total; k++) {
                    for (int l = k + 1; l < total; l++) {
                        for (int m = l + 1; m < total; m++) {

                            // Crear mano
                            Lista<Carta> mano = new Lista<>();
                            mano.agregar(arregloCartas[i]);
                            mano.agregar(arregloCartas[j]);
                            mano.agregar(arregloCartas[k]);
                            mano.agregar(arregloCartas[l]);
                            mano.agregar(arregloCartas[m]);

                            // Calcular puntaje
                            int puntaje = puntajeTotal(mano, sinergia);

                            if (puntaje > mejorPuntaje) {
                                mejorPuntaje = puntaje;
                                mejorMano = mano;
                            }
                        }
                    }
                }
            }
        }

        return mejorMano;
    }

    private static int puntajeTotal(Lista<Carta> mano, Sinergia sinergia) {
        int total = 0;

        // Suma base (As = 14)
        for (int i = 0; i < mano.tamanio(); i++) {
            int valor = mano.dato(i).obtenerValor();
            total += (valor == 1) ? 14 : valor;
        }

        // Agregar sinergias
        for (int i = 0; i < mano.tamanio(); i++) {
            for (int j = i + 1; j < mano.tamanio(); j++) {
                total += sinergia.calcularSinergiaEntre(mano.dato(i), mano.dato(j));
            }
        }

        return total;
    }
}
