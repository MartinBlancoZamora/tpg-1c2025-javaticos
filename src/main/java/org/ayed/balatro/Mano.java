package org.ayed.balatro;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

import org.ayed.tda.lista.Lista;
import org.ayed.tda.numeroGrande.NumeroGrande;
import org.ayed.balatro.Sinergia;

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
     * @param carta que se quiere agregar
     */
    public void agregarCarta(Carta carta) {
        if (cantidadCartas < MAX_CARTAS) {
            if (baraja.quedanCartas()) {
                cartas[cantidadCartas] = carta;
                cantidadCartas++;
                System.out.println("Se agrego una Carta: " + carta.obtenerValor() + " de " + carta.obtenerPalo());
            } else {
                System.out.println("No quedan cartas en la baraja.");
            }
        } else {
            System.out.println("No se pueden agregar más de " + MAX_CARTAS + " cartas.");
        }
    }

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
            jokers[cantidadJokers] = new Joker();
            cantidadJokers++;
        } else {
            System.out.println("No se pueden agregar más de " + MAX_JOKERS + " Jokers.");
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
    private void guardarPuntaje(String jugador, int ronda, NumeroGrande sumaCartas, NumeroGrande sumaJokers, NumeroGrande puntaje) {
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
        System.out.println("\nCartas en la mano:");
        for (int i = 0; i < cantidadCartas; i++) {
            System.out.println(i + 1 + ") " + cartas[i].obtenerValor() + " de " + cartas[i].obtenerPalo());
        }

        System.out.println("\nJokers en la mano:");
        for (int i = 0; i < cantidadJokers; i++) {
            System.out.println("- Joker con valor " + jokers[i].obtenerValor());
        }
    }

    /**
     * Pide al usuario por consola el índice de la carta a quitar (del 1 al 5),
     * valida el índice y llama a quitarCarta para eliminarla.
     *
     * @param scanner Scanner para leer la entrada del usuario.
     */
    public void eliminarCartaPorConsola(Scanner scanner) {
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

    public void eliminarJokeraPorConsola(Scanner scanner) {
        System.out.print("Ingresa el índice del joker a quitar: ");
        int indice = scanner.nextInt();
        if (indice >= 1 && indice <= cantidadCartas) {
            eliminarJoker(indice - 1);
        } else {
            System.out.println("Índice fuera de rango. Debe estar entre 1 y " + cantidadCartas + ".");
        }
    }

    public void eliminarJoker(int indice) {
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

}
