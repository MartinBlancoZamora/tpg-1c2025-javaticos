package org.ayed.balatro;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

import org.ayed.trampas.AlgoritmoGenerativo;

public class Partida {

    private static final int[] OBJETIVOS_RONDA = {100, 200, 300};
    private final Scanner scanner;
    private int puntajeTotal;
    private int rondaAlcanzada;
    private String jugador;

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
                        mano.verCarta();
                        mano.eliminarCartaPorConsola(scanner);
                        break;
                    case 4:
                        mano.agregarJoker();
                        break;
                    case 5:
                        mano.verJoker();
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
                        puntaje = mano.jugarFuerzaBruta(jugador, ronda, OBJETIVOS_RONDA);
                        puntajeTotal += puntaje;
                        System.out.println(puntaje);
                        System.out.println(puntajeTotal);
                        rondaAlcanzada = ronda + 1;
                        jugando = false;
                        break;

                    case 8:
                        puntaje = mano.jugarGreedy(jugador, ronda, OBJETIVOS_RONDA);
                        puntajeTotal += puntaje;
                        rondaAlcanzada = ronda + 1;
                        jugando = false;
                        break;

                    case 9:
                        AlgoritmoGenerativo algo = new AlgoritmoGenerativo(5, 5, new BarajaFrancesa());
                        mano = algo.generarMejorMano();
                        System.out.println("\n--- Mano Generada con Trampa generativa ---");
                        mano.completarJokers();
                        mano.verMano();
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
