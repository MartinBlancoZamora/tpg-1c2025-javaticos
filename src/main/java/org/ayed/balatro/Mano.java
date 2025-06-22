package org.ayed.balatro;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

import org.ayed.sinergia.Sinergia;
import org.ayed.tda.lista.Lista;
import org.ayed.tda.numeroGrande.NumeroGrande;
import org.ayed.tda.vector.Vector;
import org.ayed.trampas.FuerzaBruta;
import org.ayed.trampas.TrampaGreedy;
import org.ayed.trampas.fuerzaBruta;

/**
 * Representa una mano de cartas y jokers. Usa una baraja francesa fija para
 * repartir cartas.
 */
public class Mano {

    private static final int MAX_CARTAS = 5;
    private static final int MAX_JOKERS = 5;
    private static final String RUTA = "resultados.csv";
    private static final String SEPARADOR = ",";

    private final Carta[] cartas;
    private final Joker[] jokers;
    private final Joker[] joker = new Joker[5];
    private boolean jokersGenerados = false;
    private int cantidadCartas;
    private int cantidadJokers;
    private final BarajaFrancesa baraja;
    private NumeroGrande ultimoPuntaje = new NumeroGrande("0");

    /**
     * Constructor que inicializa la mano vacía y asocia una baraja francesa.
     *
     * @param baraja Baraja desde la cual se reparten las cartas.
     */
    public Mano(BarajaFrancesa baraja) {
        this.baraja = baraja;
        this.cartas = new Carta[MAX_CARTAS];
        this.jokers = new Joker[MAX_JOKERS];
        this.cantidadCartas = 0;
        this.cantidadJokers = 0;
    }

    /**
     * Agrega una nueva carta de la baraja a la mano, si no se ha alcanzado el
     * límite.
     */
    public void agregarCarta() {
        if (cantidadCartas < MAX_CARTAS) {
            if (baraja.quedanCartas()) {
                Carta nuevaCarta = baraja.sacarCarta();
                cartas[cantidadCartas] = nuevaCarta;
                cantidadCartas++;
                System.out.println("Se agrego una Carta: " + nuevaCarta.obtenerValor() + " de " + nuevaCarta.obtenerPalo());
            } else {
                System.out.println("No quedan cartas en la baraja.");
            }
        } else {
            System.out.println("No se pueden agregar más de " + MAX_CARTAS + " cartas.");
        }
    }

    /**
     * Agrega la carta que se pasa por parametro a la mano
     *
     * @param carta que se quiere agregar
     */
    public void agregarCarta(Carta carta) {
        if (cantidadCartas < MAX_CARTAS) {
            if (baraja.quedanCartas()) {
                cartas[cantidadCartas] = carta;
                cantidadCartas++;
            } else {
                System.out.println("No quedan cartas en la baraja.");
            }
        } else {
            System.out.println("No se pueden agregar más de " + MAX_CARTAS + " cartas.");
        }
    }

    /**
     * Agrega una nueva carta de la baraja a la mano, si no se ha alcanzado el
     * límite. pero sin los mensajes por consola
     */
    public void agregarCartaSinMensaje() {
        if (cantidadCartas < MAX_CARTAS) {
            if (baraja.quedanCartas()) {
                Carta nuevaCarta = baraja.sacarCarta();
                cartas[cantidadCartas] = nuevaCarta;
                cantidadCartas++;
            } else {
                System.out.println("No quedan cartas en la baraja.");
            }
        } else {
            System.out.println("No se pueden agregar más de " + MAX_CARTAS + " cartas.");
        }
    }

    /*
     * Remplaza una carta de la mano
     * 
     * @param indice indice de la carta a remplazar
     * @param carta la carta que tiene que agregarse al mazo 
     */
    public void remplazarCarta(int indice, Carta carta) {
        if (indice >= MAX_CARTAS) {
            throw new RuntimeException("Indice invalido");
        }
        cartas[indice] = carta;
    }

    /**
     * Agrega un Joker a la colección, si no se ha alcanzado el límite.
     */
    public void agregarJoker() {
        if (cantidadJokers < MAX_JOKERS) {
            Joker nuevaJoker = new Joker();
            jokers[cantidadJokers] = nuevaJoker;
            System.out.println("Se agregó un Joker con valor: " + nuevaJoker.obtenerValor());
            cantidadJokers++;
        } else {
            System.out.println("No se pueden agregar más de " + MAX_JOKERS + " Jokers.");
        }
    }

    /**
     * Agrega un Joker a la colección, si no se ha alcanzado el límite. pero sin
     * el mensaje en consola
     */
    public void agregarJokerSinMensaje() {
        if (cantidadJokers < MAX_JOKERS) {
            jokers[cantidadJokers] = new Joker();
            cantidadJokers++;
        } else {
            System.out.println("No se pueden agregar más de " + MAX_JOKERS + " Jokers.");
        }
    }

    /*
     * Completa los jokers de la mano actual
     */
    public void completarJokers() {
        for (int i = 0; i < MAX_JOKERS; i++) {
            agregarJokerSinMensaje();
        }
    }

    /**
     * Elimina un Joker si hay al menos uno en la colección.
     */
    public void quitarJoker() {
        if (cantidadJokers > 0) {
            cantidadJokers--;
            jokers[cantidadJokers] = null;
            System.out.println("Joker eliminado.");
        } else {
            System.out.println("No hay Jokers para quitar.");
        }
    }

    /**
     * Simula la mano y calcula el puntaje usando NumeroGrande.
     */
    public void simularMano(String jugador, int ronda) {
        if (cantidadCartas == 0) {
            System.out.println("No hay cartas en la mano.");
            return;
        }

        // Convertir cartas[] a Lista<Carta>
        Lista<Carta> listaCartas = new Lista<>();
        for (int i = 0; i < cantidadCartas; i++) {
            listaCartas.agregar(cartas[i]);
        }

        // Convertir Lista<Carta> a Carta[] usando método directo (no necesitas aArreglo)
        Carta[] arregloCartas = new Carta[listaCartas.tamanio()];
        for (int i = 0; i < listaCartas.tamanio(); i++) {
            arregloCartas[i] = listaCartas.dato(i);
        }

        // Calcular sinergia total
        Sinergia sinergia = new Sinergia(arregloCartas);
        int puntajeBase = sinergia.puntajeMano(listaCartas);
        NumeroGrande sumaCartas = new NumeroGrande(String.valueOf(puntajeBase));

        // Sumar jokers como antes
        NumeroGrande sumaJokers = new NumeroGrande("0");
        for (int i = 0; i < cantidadJokers; i++) {
            sumaJokers = sumaJokers.sumar(new NumeroGrande(String.valueOf(jokers[i].obtenerValor())));
        }

        if (sumaJokers.toString().equals("0")) {
            sumaJokers = new NumeroGrande("1");
        }

        System.out.println("---------------------");
        System.out.println("Cartas en la mano:");
        for (int i = 0; i < cantidadCartas; i++) {
            System.out.println("- " + cartas[i].obtenerValor() + " de " + cartas[i].obtenerPalo());
        }

        NumeroGrande puntaje = sumaCartas.multiplicar(sumaJokers);
        this.ultimoPuntaje = puntaje;

        System.out.println("Puntaje base: " + sumaCartas);
        System.out.println("Suma de jokers: " + sumaJokers);
        System.out.println("---------------------");
        System.out.println("Puntaje total de la mano: " + puntaje);

        guardarPuntaje(jugador, ronda, sumaCartas, sumaJokers, puntaje);
    }

    /**
     * Calcula el puntaje de las cartas acutales
     *
     * @return puntaje final al simular la mano
     */
    public NumeroGrande calcularPuntaje() {
        if (cantidadCartas == 0) {
            System.out.println("No hay cartas en la mano.");
            return new NumeroGrande();
        }

        // Convertir cartas[] a Lista<Carta>
        Lista<Carta> listaCartas = new Lista<>();
        for (int i = 0; i < cantidadCartas; i++) {
            listaCartas.agregar(cartas[i]);
        }

        // Convertir Lista<Carta> a Carta[] usando método directo (no necesitas aArreglo)
        Carta[] arregloCartas = new Carta[listaCartas.tamanio()];
        for (int i = 0; i < listaCartas.tamanio(); i++) {
            arregloCartas[i] = listaCartas.dato(i);
        }

        // Calcular sinergia total
        Sinergia sinergia = new Sinergia(arregloCartas);
        int puntajeBase = sinergia.puntajeManoGenerativo(listaCartas);
        NumeroGrande sumaCartas = new NumeroGrande(String.valueOf(puntajeBase));

        // Sumar jokers como antes
        NumeroGrande sumaJokers = new NumeroGrande("0");
        for (int i = 0; i < cantidadJokers; i++) {
            sumaJokers = sumaJokers.sumar(new NumeroGrande(String.valueOf(jokers[i].obtenerValor())));
        }

        if (sumaJokers.toString().equals("0")) {
            sumaJokers = new NumeroGrande("1");
        }

        NumeroGrande puntaje = sumaCartas.multiplicar(sumaJokers);
        this.ultimoPuntaje = puntaje;
        return puntaje;

    }

    /**
     * Devuelve el último puntaje calculado tras simular la mano.
     */
    public int obtenerUltimoPuntaje() {
        return Integer.parseInt(ultimoPuntaje.toString());
    }

    /**
     * Guarda el puntaje de la mano en un archivo CSV llamado "resultados.csv".
     * Formato de guardado: FECHA_Y_HORA, VALOR_CARTAS, VALOR_JOKERS, PUNTAJE.
     *
     * @param sumaCartas La suma total de los valores de las cartas.
     * @param sumaJokers La suma total de los valores de los jokers.
     * @param puntaje El resultado final del cálculo.
     */
    public void guardarPuntaje(String jugador, int ronda, NumeroGrande sumaCartas, NumeroGrande sumaJokers, NumeroGrande puntaje) {
        String fechaHora = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        String linea = fechaHora + SEPARADOR + jugador + SEPARADOR + ronda + SEPARADOR + sumaCartas + SEPARADOR + sumaJokers + SEPARADOR + puntaje + "\n";

        try (FileWriter writer = new FileWriter(RUTA, true)) {
            writer.write(linea);
        } catch (IOException e) {
            System.out.println("Error al guardar el puntaje: " + e.getMessage());
        }
    }

    /**
     * Muestra por consola las cartas y jokers actualmente presentes en la mano.
     *
     * Imprime primero la lista de cartas con su valor y palo, seguido de la
     * lista de jokers con su valor. Si no hay cartas o jokers, simplemente no
     * imprimirá elementos en esas secciones.
     */
    public void verMano() {
        if (cantidadCartas == 0 && cantidadJokers == 0) {
            System.out.println("\n------------");
            System.out.println("\nActualmente no tiene un maso para visualizar.");
            System.out.println("\n------------");
        }
        verCarta();
        verJoker();
    }

    /**
     * Muestra las cartas actualmente en la mano.
     */
    public void verCarta() {
        if (cantidadCartas == 0) {
            return;
        }
        System.out.println("\nCartas en la mano:");
        for (int i = 0; i < cantidadCartas; i++) {
            System.out.println(i + 1 + ") " + cartas[i].obtenerValor() + " de " + cartas[i].obtenerPalo());
        }
    }

    /**
     * Muestra los jokers actualmente en la mano.
     */
    public void verJoker() {
        if (cantidadJokers == 0) {
            return;
        }
        System.out.println("\nJokers en la mano:");
        for (int i = 0; i < cantidadJokers; i++) {
            System.out.println(i + 1 + ") Joker con valor " + jokers[i].obtenerValor());
        }

    }

    /**
     * Pide al usuario por consola el índice de la carta a quitar (del 1 al 5),
     * valida el índice y llama a quitarCarta para eliminarla.
     *
     * @param scanner Scanner para leer la entrada del usuario.
     */
    public void eliminarCartaPorConsola(Scanner scanner) {
        if (cantidadCartas == 0) {
            System.out.println("\n------------");
            System.out.println("\nNo tiene cartas para eliminar");
            System.out.println("\n------------");
            return;
        }

        System.out.print("Ingresa el índice de la carta a quitar: ");
        int indice = scanner.nextInt();
        if (indice >= 1 && indice <= cantidadCartas) {
            eliminarCarta(indice - 1);
        } else {
            System.out.println("Índice fuera de rango. Debe estar entre 1 y " + cantidadCartas + ".");
        }
    }

    /**
     * Elimina la carta en la posición especificada y desplaza las siguientes
     * cartas para mantener el arreglo compacto.
     *
     * @param indice índice basado en cero de la carta a quitar.
     */
    public void eliminarCarta(int indice) {
        if (indice < 0 || indice >= cantidadCartas) {
            System.out.println("Índice inválido para quitar carta.");
            return;
        }
        System.out.println("Se elimino la carta: " + cartas[indice].obtenerValor() + " de " + cartas[indice].obtenerPalo());

        // Desplazar cartas hacia la izquierda para llenar el hueco
        for (int i = indice; i < cantidadCartas - 1; i++) {
            cartas[i] = cartas[i + 1];
        }
        cartas[cantidadCartas - 1] = null; // Limpiar último espacio
        cantidadCartas--;
    }

    /**
     * Solicita al usuario el índice de un joker a eliminar desde consola y lo elimina.
     *
     * @param scanner Scanner para leer la entrada del usuario.
     */
    public void eliminarJokeraPorConsola(Scanner scanner) {
        if (cantidadJokers == 0) {
            System.out.println("\n------------");
            System.out.println("\n No tiene jokers para eliminar");
            System.out.println("\n------------");
            return;
        }
        System.out.print("Ingresa el índice del joker a quitar: ");
        int indice = scanner.nextInt();
        if (indice >= 1 && indice <= cantidadCartas) {
            eliminarJoker(indice - 1);
        } else {
            System.out.println("Índice fuera de rango. Debe estar entre 1 y " + cantidadCartas + ".");
        }
    }

    /**
     * Elimina un joker del arreglo en la posición especificada.
     *
     * @param indice índice del joker a eliminar (basado en cero).
     */
    public void eliminarJoker(int indice) {
        if (cantidadJokers == 0) {
            System.out.println("No tiene cartas para eliminar");
            return;
        }
        if (indice < 0 || indice >= cantidadJokers) {
            System.out.println("Índice inválido para quitar carta.");
            return;
        }
        System.out.println("Se elimino el joker: " + jokers[indice].obtenerValor());

        // Desplazar cartas hacia la izquierda para llenar el hueco
        for (int i = indice; i < cantidadCartas - 1; i++) {
            jokers[i] = jokers[i + 1];
        }
        jokers[cantidadJokers - 1] = null; // Limpiar último espacio
        cantidadJokers--;
    }

    /**
     * Devuelve el Joker en la posición dada si existe.
     *
     * @param indice Posición del Joker (entre 0 y MAX_JOKERS-1).
     * @return El Joker en la posición indicada o null si no hay Joker en esa
     * posición.
     */
    public Joker getJoker(int indice) {
        if (indice >= 0 && indice < cantidadJokers) {
            return jokers[indice];
        }
        return null;
    }

    /**
     * Devuelve la carta en la posición especificada.
     *
     * @param indice Índice de la carta (0 a MAX_CARTAS - 1).
     * @return La carta en esa posición, o null si no hay carta en ese índice.
     */
    public Carta getCarta(int indice) {
        if (indice >= 0 && indice < cantidadCartas) {
            return cartas[indice];
        } else {
            return null;
        }
    }

    /**
     * Devuelve la baraja francesa asociada a la mano.
     *
     * @return la baraja utilizada para robar cartas
     */
    public BarajaFrancesa getBaraja() {
        return baraja;
    }

    /**
     * Ejecuta la estrategia de trampa por fuerza bruta.
     * Calcula el puntaje, muestra resultados, y guarda el registro.
     * Si no se supera el objetivo, termina la partida.
     *
     * @param jugador nombre del jugador
     * @param ronda número de la ronda actual
     * @param OBJETIVOS_RONDA arreglo de puntajes objetivo por ronda
     */
    public int jugarFuerzaBruta(String jugador, int ronda, int[] OBJETIVOS_RONDA) {
        BarajaFrancesa baraja = this.getBaraja();
        Lista<Carta> mejorFB = fuerzaBruta.FuerzaBruta(baraja);

        System.out.println("\n--- Mano Generada con Trampa Fuerza Bruta ---");
        for (int i = 0; i < mejorFB.tamanio(); i++) {
            Carta carta = mejorFB.dato(i);
            System.out.println("- " + carta.obtenerValor() + " de " + carta.obtenerPalo());
        }

        Vector<Carta> vectorCartasFB = baraja.obtenerCartas();
        Carta[] arregloFB = new Carta[vectorCartasFB.tamanio()];
        for (int i = 0; i < vectorCartasFB.tamanio(); i++) {
            arregloFB[i] = vectorCartasFB.dato(i);
        }

        System.out.println("-----------------------------------------");
        Sinergia sinergiaFB = new Sinergia(arregloFB);
        int puntajeFB = sinergiaFB.puntajeMano(mejorFB);

        System.out.println("-----------------------------------------");
        int sumaJokersFB = 0;
        for (int i = 0; i < joker.length; i++) {
            if (!jokersGenerados) {
                joker[i] = new Joker();
            }
            int valor = joker[i].obtenerValor();
            sumaJokersFB += valor;
            System.out.println("- Joker con valor " + valor);
        }
        jokersGenerados = true;

        int multiplicadorFB = (sumaJokersFB == 0) ? 1 : sumaJokersFB;

        System.out.println("-----------------------------------------");
        int puntajeTotalFB = puntajeFB * multiplicadorFB;
        System.out.println("Puntaje total (fuerza bruta): " + puntajeTotalFB);

        this.guardarPuntaje(jugador, ronda + 1,
                new NumeroGrande(String.valueOf(puntajeFB)),
                new NumeroGrande(String.valueOf(sumaJokersFB)),
                new NumeroGrande(String.valueOf(puntajeTotalFB)));

        if (puntajeTotalFB >= OBJETIVOS_RONDA[ronda]) {
            System.out.println("¡Superaste el objetivo con trampa fuerza bruta!");
        } else {
            System.out.println("No alcanzaste el objetivo. Fin de la partida.");
            System.exit(0);
        }
        return puntajeTotalFB;
    }

    /**
     * Ejecuta la estrategia de trampa greedy.
     * Calcula el puntaje, muestra resultados, y guarda el registro.
     * Si no se supera el objetivo, termina la partida.
     *
     * @param jugador nombre del jugador
     * @param ronda número de la ronda actual
     * @param OBJETIVOS_RONDA arreglo de puntajes objetivo por ronda
     */
    public int jugarGreedy(String jugador, int ronda, int[] OBJETIVOS_RONDA) {
        Lista<Carta> mejorMano = TrampaGreedy.trampaGreedy(this.getBaraja(), OBJETIVOS_RONDA[ronda]);

        System.out.println("\n--- Mano Generada con Trampa Greedy ---");
        for (int i = 0; i < mejorMano.tamanio(); i++) {
            Carta carta = mejorMano.dato(i);
            System.out.println("- " + carta.obtenerValor() + " de " + carta.obtenerPalo());
        }

        Vector<Carta> vectorCartas = this.getBaraja().obtenerCartas();
        Carta[] arregloCartas = new Carta[vectorCartas.tamanio()];
        for (int i = 0; i < vectorCartas.tamanio(); i++) {
            arregloCartas[i] = vectorCartas.dato(i);
        }

        System.out.println("-----------------------------------------");
        Sinergia sinergia = new Sinergia(arregloCartas);
        int puntajeRonda = sinergia.puntajeMano(mejorMano);

        System.out.println("-----------------------------------------");
        int sumaJokers = 0;
        for (int i = 0; i < joker.length; i++) {
            if (!jokersGenerados) {
                joker[i] = new Joker();
            }
            int valor = joker[i].obtenerValor();
            sumaJokers += valor;
            System.out.println("- Joker con valor " + valor);
        }
        jokersGenerados = true;

        int multiplicador = (sumaJokers == 0) ? 1 : sumaJokers;
        

        System.out.println("-----------------------------------------");
        int puntajeTotalRonda = puntajeRonda * multiplicador;
        System.out.println("Puntaje total (greedy): " + puntajeTotalRonda);

        this.guardarPuntaje(
                jugador,
                ronda + 1,
                new NumeroGrande(String.valueOf(puntajeRonda)),
                new NumeroGrande(String.valueOf(sumaJokers)),
                new NumeroGrande(String.valueOf(puntajeTotalRonda))
        );

        if (puntajeTotalRonda >= OBJETIVOS_RONDA[ronda]) {
            System.out.println("¡Superaste el objetivo con trampa!");
        } else {
            System.out.println("No alcanzaste el objetivo. Fin de la partida.");
            System.exit(0);
        }
        return puntajeTotalRonda;
    }

}
