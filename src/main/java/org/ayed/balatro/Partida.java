package org.ayed.balatro;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

import org.ayed.tda.lista.Lista;
import org.ayed.tda.numeroGrande.NumeroGrande;
import org.ayed.tda.sinergia.Sinergia;
import org.ayed.tda.trampas.fuerzaBruta;
import org.ayed.tda.vector.Vector;

public class Partida {

    private static final int[] OBJETIVOS_RONDA = {100, 200, 300};
    private final Scanner scanner;
    private int puntajeTotal;
    private int rondaAlcanzada;
    private String jugador;
    private final Joker[] jokers = new Joker[5];
    private boolean jokersInicializados = false;

    public Partida(Scanner scanner) {
        this.scanner = scanner;
    }

    public void jugar() {
        System.out.print("Ingrese el nombre del jugador: ");
        jugador = scanner.nextLine();

        puntajeTotal = 0;
        rondaAlcanzada = 0;
        Mano mano = new Mano(new BarajaFrancesa());

        for (int ronda = 0; ronda < OBJETIVOS_RONDA.length; ronda++) {
            System.out.println("\n--- RONDA " + (ronda + 1) + " ---");
            System.out.println("Objetivo a superar: " + OBJETIVOS_RONDA[ronda] + " puntos");
            boolean jugando = true;

            while (jugando) {
                System.out.println("\n--- MENÚ RONDA ---");
                System.out.println("1. Agregar Carta");
                System.out.println("2. Ver Mano");
                System.out.println("3. Descartar Carta");
                System.out.println("4. Agregar Joker");
                System.out.println("5. Quitar Joker");
                System.out.println("6. Jugar Mano");
                System.out.println("7. Hacer Trampa (fuerza bruta)");
                System.out.println("8. Hacer Trampa (greedy)");
                System.out.println("9. Hacer Trampa (generativo)");
                System.out.print("Selecciona una opción: ");

                int opcion = scanner.nextInt();
                scanner.nextLine();

                switch (opcion) {
                    case 1:
                        mano.agregarCarta();
                        break;
                    case 2:
                        mano.verMano();
                        break;
                    case 3:
                        mano.eliminarCartaPorConsola(scanner);
                        break;
                    case 4:
                        mano.agregarJoker();
                        break;
                    case 5:
                        mano.eliminarJokeraPorConsola(scanner);
                        break;
                    case 6:
                        mano.simularMano(jugador, ronda + 1);
                        int puntaje = mano.obtenerUltimoPuntaje();
                        puntajeTotal += puntaje;
                        rondaAlcanzada = ronda + 1;
                        if (puntaje >= OBJETIVOS_RONDA[ronda]) {
                            System.out.println("¡Superaste el objetivo de esta ronda!");
                            jugando = false;
                        } else {
                            System.out.println("No alcanzaste el objetivo. Fin de la partida.");
                            return;
                        }
                        break;
                    case 7:
                        BarajaFrancesa baraja = mano.getBaraja(); // Usamos la baraja ya en uso
                        Lista<Carta> mejorFB = fuerzaBruta.FuerzaBruta(baraja);

                        System.out.println("\n--- Mano Generada con Trampa Fuerza Bruta ---");
                        for (int i = 0; i < mejorFB.tamanio(); i++) {
                            Carta c = mejorFB.dato(i);
                            System.out.println("- " + c.obtenerValor() + " de " + c.obtenerPalo());
                        }

                        // Crear arreglo de cartas para construir Sinergia
                        Vector<Carta> vectorCartasFB = mano.getBaraja().obtenerCartas();
                        Carta[] arregloFB = new Carta[vectorCartasFB.tamanio()];
                        for (int i = 0; i < vectorCartasFB.tamanio(); i++) {
                            arregloFB[i] = vectorCartasFB.dato(i);
                        }
                        System.out.println("-----------------------------------------");
                        Sinergia sinergiaFB = new Sinergia(arregloFB);
                        int puntajeFB = sinergiaFB.puntajeMano(mejorFB);

                        // Generar 5 jokers como en el caso 8
                        System.out.println("-----------------------------------------");
                        int sumaJokersFB = 0;
                        for (int i = 0; i < jokers.length; i++) {
                            if (!jokersInicializados) {
                                jokers[i] = new Joker();
                            }
                            int valor = jokers[i].obtenerValor();
                            sumaJokersFB += valor;
                            System.out.println("- Joker con valor " + valor);
                        }
                        jokersInicializados = true;
                        System.out.println("-----------------------------------------");
                        int multiplicadorFB;
                        if (sumaJokersFB == 0) {
                            multiplicadorFB = 1;
                        } else {
                            multiplicadorFB = sumaJokersFB;
                        }
                        int puntajeTotalFB = puntajeFB * multiplicadorFB;
                        System.out.println("Puntaje total (fuerza bruta): " + puntajeTotalFB);

                        puntajeTotal += puntajeTotalFB;
                        rondaAlcanzada = ronda + 1;

                        mano.guardarPuntaje(jugador, ronda + 1, new NumeroGrande(String.valueOf(puntajeFB)), new NumeroGrande(String.valueOf(sumaJokersFB)), new NumeroGrande(String.valueOf(puntajeTotalFB)));

                        if (puntajeTotalFB >= OBJETIVOS_RONDA[ronda]) {
                            System.out.println("¡Superaste el objetivo con trampa fuerza bruta!");
                            jugando = false;
                        } else {
                            System.out.println("No alcanzaste el objetivo. Fin de la partida.");
                            return;
                        }
                        break;
                    case 8:
                        Lista<Carta> mejorMano = TrampaGreedy.trampaGreedy(mano.getBaraja(), OBJETIVOS_RONDA[ronda]);

                        System.out.println("\n--- Mano Generada con Trampa Greedy ---");
                        for (int i = 0; i < mejorMano.tamanio(); i++) {
                            Carta c = mejorMano.dato(i);
                            System.out.println("- " + c.obtenerValor() + " de " + c.obtenerPalo());
                        }

                        Vector<Carta> vectorCartas = mano.getBaraja().obtenerCartas();
                        Carta[] arregloCartas = new Carta[vectorCartas.tamanio()];
                        for (int i = 0; i < vectorCartas.tamanio(); i++) {
                            arregloCartas[i] = vectorCartas.dato(i);
                        }
                        System.out.println("-----------------------------------------");
                        Sinergia sinergia = new Sinergia(arregloCartas);
                        int puntajeRonda = sinergia.puntajeMano(mejorMano);
                        System.out.println("-----------------------------------------");
                        int sumaJokers = 0;
                        for (int i = 0; i < jokers.length; i++) {
                            if (!jokersInicializados) {
                                jokers[i] = new Joker();
                            }
                            int valor = jokers[i].obtenerValor();
                            sumaJokers += valor;
                            System.out.println("- Joker con valor " + valor);
                        }
                        jokersInicializados = true;
                        System.out.println("-----------------------------------------");
                        int puntajeTotalRonda = puntajeRonda * (sumaJokers == 0 ? 1 : sumaJokers);
                        System.out.println("Puntaje total (greedy): " + puntajeTotalRonda);

                        puntajeTotal += puntajeTotalRonda;
                        rondaAlcanzada = ronda + 1;
                        mano.guardarPuntaje(jugador, ronda + 1, new NumeroGrande(String.valueOf(puntajeRonda)), new NumeroGrande(String.valueOf(sumaJokers)), new NumeroGrande(String.valueOf(puntajeTotalRonda)));
                        if (puntajeTotalRonda >= OBJETIVOS_RONDA[ronda]) {
                            System.out.println("¡Superaste el objetivo con trampa!");
                            jugando = false;
                        } else {
                            System.out.println("No alcanzaste el objetivo. Fin de la partida.");
                            return;
                        }

                        break;
                    case 9:
                        System.out.println("Trampa aún no implementada.");
                        break;

                    default:
                        System.out.println("Opción inválida.");
                        break;
                }
            }
        }

        System.out.println("\n--- Partida Finalizada ---");
        System.out.println("Jugador: " + jugador);
        System.out.println("Puntaje Total: " + puntajeTotal);
        System.out.println("Ronda alcanzada: " + rondaAlcanzada);
        if (rondaAlcanzada == OBJETIVOS_RONDA.length) {
            System.out.println("¡Felicitaciones! Ganaste la partida.");
        }
    }

    public RegistroClasificacion obtenerRegistro() {
        String fechaHora = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        return new RegistroClasificacion(fechaHora, jugador, puntajeTotal, rondaAlcanzada);
    }
}
