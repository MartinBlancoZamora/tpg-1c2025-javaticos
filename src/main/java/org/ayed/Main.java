package org.ayed;

import org.ayed.balatro.BarajaFrancesa;
import org.ayed.balatro.Mano;
import org.ayed.tda.vector.Vector;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {
    private static final String CLASIFICACION_ARCHIVO = "clasificacion.csv";
    private static final int[] OBJETIVOS_RONDA = {100, 200, 300};

    private static class RegistroClasificacion {
        String fechaHora;
        String jugador;
        int puntaje;
        int ronda;

        RegistroClasificacion(String fechaHora, String jugador, int puntaje, int ronda) {
            this.fechaHora = fechaHora;
            this.jugador = jugador;
            this.puntaje = puntaje;
            this.ronda = ronda;
        }

        @Override
        public String toString() {
            return fechaHora + "," + jugador + "," + puntaje + "," + ronda;
        }
    }

    private static final Vector<RegistroClasificacion> clasificacion = new Vector<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        cargarClasificacion();

        while (true) {
            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("1. Jugar Partida");
            System.out.println("2. Mostrar Clasificación");
            System.out.println("3. Salir");
            System.out.print("Elige una opción: ");

            int opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    jugarPartida(scanner);
                    break;
                case 2:
                    mostrarClasificacion();
                    break;
                case 3:
                    guardarClasificacion();
                    System.out.println("Saliendo...");
                    return;
                default:
                    System.out.println("Opción no válida, intenta nuevamente.");
            }
        }
    }

    private static void jugarPartida(Scanner scanner) {
        System.out.print("Ingrese el nombre del jugador: ");
        String jugador = scanner.nextLine();

        int puntajeTotal = 0;
        int rondaAlcanzada = 0;
        Mano mano = new Mano(new BarajaFrancesa());

        for (int ronda = 0; ronda < 3; ronda++) {
            System.out.println("\n--- RONDA " + (ronda + 1) + " ---");
            System.out.println("Objetivo a superar: " + OBJETIVOS_RONDA[ronda] + " puntos");
            boolean jugando = true;

            while (jugando) {
                System.out.println("\n--- MENÚ RONDA ---");
                System.out.println("1. Agregar Carta");
                System.out.println("2. Agregar Joker");
                System.out.println("3. Quitar Joker");
                System.out.println("4. Jugar Mano");
                System.out.println("5. Hacer Trampa (fuerza bruta)");
                System.out.println("6. Hacer Trampa (greedy)");
                System.out.println("7. Hacer Trampa (generativo)");
                System.out.print("Selecciona una opción: ");

                int opcion = scanner.nextInt();
                scanner.nextLine();

                switch (opcion) {
                    case 1:
                        mano.agregarCarta();
                        break;
                    case 2:
                        mano.agregarJoker();
                        break;
                    case 3:
                        mano.quitarJoker();
                        break;
                    case 4:
                        mano.simularMano(jugador, ronda + 1);
                        int puntaje = mano.obtenerUltimoPuntaje();
                        puntajeTotal += puntaje;
                        rondaAlcanzada = ronda + 1;
                        if (puntaje >= OBJETIVOS_RONDA[ronda]) {
                            System.out.println("¡Superaste el objetivo de esta ronda!");
                            jugando = false;
                        } else {
                            System.out.println("No alcanzaste el objetivo. Fin de la partida.");
                            ronda = 3;
                            jugando = false;
                        }
                        break;
                    case 5:
                    case 6:
                    case 7:
                        System.out.println("Trampa aún no implementada.");
                        break;
                    default:
                        System.out.println("Opción inválida.");
                }
            }
        }

        String fechaHora = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        RegistroClasificacion registro = new RegistroClasificacion(fechaHora, jugador, puntajeTotal, rondaAlcanzada);
        clasificacion.agregar(registro);

        System.out.println("\n--- Partida Finalizada ---");
        System.out.println("Jugador: " + jugador);
        System.out.println("Puntaje Total: " + puntajeTotal);
        System.out.println("Ronda alcanzada: " + rondaAlcanzada);
        if (rondaAlcanzada == 3) {
            System.out.println("¡Felicitaciones! Ganaste la partida.");
        }
    }

    private static void mostrarClasificacion() {
        for (int i = 0; i < clasificacion.tamanio() - 1; i++) {
            for (int j = 0; j < clasificacion.tamanio() - i - 1; j++) {
                RegistroClasificacion a = clasificacion.dato(j);
                RegistroClasificacion b = clasificacion.dato(j + 1);
                if (a.puntaje < b.puntaje) {
                    clasificacion.modificarDato(a, j + 1);
                    clasificacion.modificarDato(b, j);
                }
            }
        }

        System.out.println("\n--- Tabla de Clasificación ---");
        for (int i = 0; i < clasificacion.tamanio(); i++) {
            RegistroClasificacion registro = clasificacion.dato(i);
            String estado = registro.ronda == 3 ? "GANÓ" : "NO GANÓ";
            System.out.println("Jugador: " + registro.jugador + " | Puntaje: " + registro.puntaje + " | Fecha: " + registro.fechaHora + " | Ronda: " + registro.ronda + " | Estado: " + estado);
        }
    }

    private static void cargarClasificacion() {
        File archivo = new File(CLASIFICACION_ARCHIVO);
        if (!archivo.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split(",");
                if (partes.length == 4) {
                    RegistroClasificacion registro = new RegistroClasificacion(
                            partes[0], partes[1], Integer.parseInt(partes[2]), Integer.parseInt(partes[3])
                    );
                    clasificacion.agregar(registro);
                }
            }
        } catch (IOException e) {
            System.out.println("Error al cargar la clasificación: " + e.getMessage());
        }
    }

    private static void guardarClasificacion() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(CLASIFICACION_ARCHIVO))) {
            for (int i = 0; i < clasificacion.tamanio(); i++) {
                bw.write(clasificacion.dato(i).toString());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error al guardar la clasificación: " + e.getMessage());
        }
    }
}
