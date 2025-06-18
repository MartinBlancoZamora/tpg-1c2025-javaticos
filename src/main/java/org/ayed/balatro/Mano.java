package org.ayed.balatro;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.ayed.tda.lista.Lista;
import org.ayed.tda.numeroGrande.NumeroGrande;
import org.ayed.tda.sinergia.Sinergia;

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

        System.out.println("Puntaje cartas: " + sumaCartas);
        System.out.println("Suma de jokers: " + sumaJokers);
        System.out.println("---------------------");
        System.out.println("Puntaje total de la mano: " + puntaje);

        guardarPuntaje(jugador, ronda, sumaCartas, sumaJokers, puntaje);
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
}
